package org.example.moneyorderadv.Repositories

import org.example.moneyorderadv.Model.BankAccount
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BankAccountRepository : JpaRepository<BankAccount, Long> {
    fun findByAccountNumber(accountNumber: String): BankAccount?
    fun findByUserId(userId: Long): BankAccount?
}