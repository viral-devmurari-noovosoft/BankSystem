package org.example.moneyorderadv.Controller

import org.example.moneyorderadv.DTO.*
import org.example.moneyorderadv.Services.UserService
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*
import org.springframework.web.bind.annotation.RequestBody

@RestController
@RequestMapping("/api/user")
class UserController(
    private val userService: UserService,
) {
    @PutMapping("/profile")
    fun updateOwnProfile(
        @RequestBody request: UpdateProfileRequest,
    ): UpdateProfileResponse {
        val email = SecurityContextHolder.getContext().authentication.name
        val updatedUser = userService.updateOwnProfile(email, request)
        return UpdateProfileResponse(
            id = updatedUser.id,
            firstName = updatedUser.firstName,
            lastName = updatedUser.lastName,
            email = updatedUser.email,
        )
    }
}