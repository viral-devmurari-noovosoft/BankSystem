package org.example.moneyorderadv.DTO

data class UpdateProfileRequest (
    val firstName:String,
    val lastName:String,
    var password:String?=null
)

data class UpdateProfileResponse(
    val id:Long,
    val firstName:String,
    val lastName:String,
    val email:String,
)