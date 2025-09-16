package org.example.moneyorderadv.Model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "transactions")
data class Transaction(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Enumerated(EnumType.STRING)
    val type: TransactionType,

    val amount: Double,

    @ManyToOne
    @JoinColumn(name = "source_account_id", nullable = true)
    @JsonIgnore
    val sourceAccount: BankAccount? = null,

    @ManyToOne
    @JoinColumn(name = "target_account_id", nullable = true)
    @JsonIgnore
    val targetAccount: BankAccount? = null,

    @Enumerated(EnumType.STRING)
    var status: TransactionStatus = TransactionStatus.PENDING,

    val createdAt: LocalDateTime = LocalDateTime.now()
)

enum class TransactionType {
    DEPOSIT, WITHDRAW, TRANSFER
}

enum class TransactionStatus {
    PENDING, COMPLETED, FAILED,REJECTED
}
