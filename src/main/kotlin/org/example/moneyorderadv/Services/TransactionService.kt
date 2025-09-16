package org.example.moneyorderadv.Services

import jakarta.transaction.Transactional
import org.example.moneyorderadv.DTO.PendingResponse
import org.example.moneyorderadv.DTO.TransactionResponse
import org.example.moneyorderadv.Model.*
import org.example.moneyorderadv.Repositories.BankAccountRepository
import org.example.moneyorderadv.Repositories.TransactionRepository
import org.springframework.stereotype.Service

@Service
class TransactionService(
    private val accountRepository: BankAccountRepository,
    private val transactionRepository: TransactionRepository
) {
    @Transactional
    fun deposit(accountId: Long, amount: Double): Transaction {
        val account = accountRepository.findById(accountId)
            .orElseThrow { RuntimeException("Account not found") }

        account.balance += amount
        accountRepository.save(account)

        return transactionRepository.save(
            Transaction(
                type = TransactionType.DEPOSIT,
                amount = amount,
                sourceAccount = account,
                status = TransactionStatus.COMPLETED
            )
        )
    }

    @Transactional
    fun withdraw(accountId: Long, amount: Double): Transaction {
        val account = accountRepository.findById(accountId)
            .orElseThrow { RuntimeException("Account not found") }

        if (account.balance < amount) throw RuntimeException("Insufficient funds")

        account.balance -= amount
        accountRepository.save(account)

        return transactionRepository.save(
            Transaction(
                type = TransactionType.WITHDRAW,
                amount = amount,
                sourceAccount = account,
                status = TransactionStatus.COMPLETED
            )
        )
    }

    @Transactional
    fun requestTransfer(sourceId: Long, targetId: Long, amount: Double): Transaction {
        val source = accountRepository.findById(sourceId)
            .orElseThrow { RuntimeException("Source account not found") }
        val target = accountRepository.findById(targetId)
            .orElseThrow { RuntimeException("Target account not found") }

        return transactionRepository.save(
            Transaction(
                type = TransactionType.TRANSFER,
                amount = amount,
                sourceAccount = source,
                targetAccount = target,
                status = TransactionStatus.PENDING
            )
        )
    }

    @Transactional
    fun approveTransfer(transactionId: Long) {
        val txn = transactionRepository.findById(transactionId)
            .orElseThrow { RuntimeException("Transaction not found") }

        if (txn.type != TransactionType.TRANSFER || txn.status != TransactionStatus.PENDING) {
            throw RuntimeException("Invalid transaction")
        }

        val source = txn.sourceAccount ?: throw RuntimeException("Missing source account")
        val target = txn.targetAccount ?: throw RuntimeException("Missing target account")

        if (source.balance < txn.amount) {
            txn.status = TransactionStatus.FAILED
        } else {
            source.balance -= txn.amount
            target.balance += txn.amount
            txn.status = TransactionStatus.COMPLETED

            accountRepository.save(source)
            accountRepository.save(target)
        }

        transactionRepository.save(txn)
    }

    @Transactional
    fun rejectTransfer(transactionId: Long) {
        val txn = transactionRepository.findById(transactionId)
            .orElseThrow { RuntimeException("Transaction not found") }

        if (txn.type == TransactionType.TRANSFER && txn.status == TransactionStatus.PENDING) {
            txn.status = TransactionStatus.REJECTED
            transactionRepository.save(txn)
        }
    }


    @Transactional
    fun getAllPendingTransactions(): List<PendingResponse> {
//        val pendingTransactions = transactionRepository.findByStatusWithAccounts(TransactionStatus.PENDING)
        val pendingTransactions = transactionRepository.findTransactionByStatus(TransactionStatus.PENDING)

        return pendingTransactions.map { transaction ->
            PendingResponse(
                id = transaction.id,
                type = transaction.type,
                sourceAccount = transaction.sourceAccount?.user?.email
                    ?: "N/A",
                targetAccount = transaction.targetAccount?.user?.email
                    ?: "N/A",
                amount = transaction.amount,
                status = transaction.status
            )
        }
    }

    @Transactional
    fun getAllTransactions(): List<PendingResponse> {
        val transactions = transactionRepository.findAll()

        return transactions.map { txn ->
            PendingResponse(
                id = txn.id,
                type = txn.type,
                sourceAccount = txn.sourceAccount?.user?.email ?: "N/A",
                targetAccount = txn.targetAccount?.user?.email ?: "N/A",
                amount = txn.amount,
                status = txn.status
            )
        }
    }

}