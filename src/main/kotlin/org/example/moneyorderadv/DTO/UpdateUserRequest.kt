package org.example.moneyorderadv.DTO


data class UpdateUserRequest(
    val firstName: String? = null,
    val lastName: String? = null,
)

data class UpdateUserResponse(
    var id: Long? = null,
    val firstName: String? = null,
    val lastName: String? = null,
)
