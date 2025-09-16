package org.example.moneyorderadv.Controller


import org.example.moneyorderadv.DTO.RegisterRequest
import org.example.moneyorderadv.DTO.RegisterResponse
import org.example.moneyorderadv.DTO.UpdateUserRequest
import org.example.moneyorderadv.DTO.UpdateUserResponse
import org.example.moneyorderadv.Services.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin/users")
class AdminUserController(
    private val userService: UserService
) {

    @PostMapping("/register")
    fun createUser(@RequestBody request: RegisterRequest): ResponseEntity<RegisterResponse> {
        val user = userService.createUser(request)
        return ResponseEntity.ok(RegisterResponse(user.id, user.email, user.role))
    }

    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id: Long,
        @RequestBody request: UpdateUserRequest
    ): ResponseEntity<UpdateUserResponse> {
        val user = userService.updateUser(id, request)
        return ResponseEntity.ok(UpdateUserResponse(user.id, user.firstName, user.lastName))
    }

    @DeleteMapping("/{id}")
    fun deactivateUser(@PathVariable id: Long): ResponseEntity<String> {
        userService.deactivateUser(id)
        return ResponseEntity.ok("User Deleted Successfully")
    }
}