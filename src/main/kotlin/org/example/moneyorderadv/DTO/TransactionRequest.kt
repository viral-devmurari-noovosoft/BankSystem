package org.example.moneyorderadv.DTO

import org.example.moneyorderadv.Model.TransactionStatus
import org.example.moneyorderadv.Model.TransactionType

data class TransactionRequest(
    val type: TransactionType,
    val accountId: Long,
    val targetAccountId: Long? = null,
    val amount: Double
)

data class TransactionResponse(
    val id: Long,
    val type: TransactionType,
    val amount: Double,
    val status: TransactionStatus,
)
