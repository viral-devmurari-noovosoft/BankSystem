package org.example.moneyorderadv.DTO

import org.example.moneyorderadv.Model.TransactionStatus
import org.example.moneyorderadv.Model.TransactionType

data class PendingResponse(
    var id:Long,
    var type: TransactionType,
    var sourceAccount: String,
    var targetAccount: String,
    var amount: Double,
    var status: TransactionStatus,
)