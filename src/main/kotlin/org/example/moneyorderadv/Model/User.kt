package org.example.moneyorderadv.Model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.time.LocalDateTime
import jakarta.validation.constraints.NotBlank

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @field:NotBlank(message = "First name cannot be empty")
    var firstName: String,

    @field:NotBlank(message = "LastName name cannot be empty")
    var lastName: String,

    @field:NotBlank(message = "Email cannot be empty")
    @Column(unique = true, nullable = false)
    val email: String,

    @Enumerated(EnumType.STRING)
    val role: Role = Role.USER,

    var password: String,

    @OneToOne(mappedBy = "user", cascade = [CascadeType.ALL])
    @JsonIgnore
    var account: BankAccount? = null,

    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)

enum class Role {
    ADMIN, USER
}
