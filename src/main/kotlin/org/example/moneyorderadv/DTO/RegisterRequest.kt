package org.example.moneyorderadv.DTO

import org.example.moneyorderadv.Model.Role

data class RegisterRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String
)

data class RegisterResponse(
    val id: Long,
    val email: String,
    val role: Role
)