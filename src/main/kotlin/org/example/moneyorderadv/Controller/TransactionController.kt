package org.example.moneyorderadv.Controller

import org.example.moneyorderadv.DTO.PendingResponse
import org.example.moneyorderadv.Model.*
import org.example.moneyorderadv.Services.TransactionService
import org.example.moneyorderadv.Services.UserService
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(value = ["/api/transactions"])
class TransactionController(
    val transactionService: TransactionService,
    val userService: UserService,
) {

    @PostMapping("/deposit")
    @PreAuthorize("hasRole('USER')")
    fun deposit(@RequestParam amount: Double): Transaction {
        val email = SecurityContextHolder.getContext().authentication.name
        val user = userService.findByEmail(email) ?: throw RuntimeException("User not found")

        val accountId = user.account?.id ?: throw RuntimeException("User has no bank account")
        return transactionService.deposit(accountId, amount)
    }

    @PostMapping("/withdraw")
    @PreAuthorize("hasRole('USER')")
    fun withdraw(@RequestParam amount: Double): Transaction {
        val email = SecurityContextHolder.getContext().authentication.name
        val user = userService.findByEmail(email) ?: throw RuntimeException("User not found")

        val accountId = user.account?.id ?: throw RuntimeException("User has no bank account")
        return transactionService.withdraw(accountId, amount)
    }

    @PostMapping("/transfer")
    @PreAuthorize("hasRole('USER')")
    fun requestTransfer(
        @RequestParam targetAccountId: Long,
        @RequestParam amount: Double
    ): Transaction {
        val email = SecurityContextHolder.getContext().authentication.name
        val user = userService.findByEmail(email) ?: throw RuntimeException("User not found")

        val sourceId = user.account?.id ?: throw RuntimeException("User has no bank account")
        return transactionService.requestTransfer(sourceId, targetAccountId, amount)
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    fun approveTransfer(@PathVariable id: Long): String {
        transactionService.approveTransfer(id)
        return "Transfer approved"
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    fun rejectTransfer(@PathVariable id: Long): String {
        transactionService.rejectTransfer(id)
        return "Transfer rejected"
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    fun getPendingTransactions(): List<PendingResponse> {
        return transactionService.getAllPendingTransactions()
    }

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    fun getAllTransactions(): List<PendingResponse> {
        return transactionService.getAllTransactions()
    }

}