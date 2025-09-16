package org.example.moneyorderadv.Model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "bank_accounts")
data class BankAccount(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    val accountNumber: String,

    var balance: Double = 0.0,

    val createdAt: LocalDateTime = LocalDateTime.now(),

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    val user: User
)
