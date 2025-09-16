package org.example.moneyorderadv.Controller


import org.apache.coyote.Response
import org.example.moneyorderadv.DTO.*
import org.example.moneyorderadv.Services.AuthService
import org.example.moneyorderadv.Services.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService,
    private val userService: UserService,
) {
    @PostMapping("/login")
    fun login(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        return ResponseEntity.ok(authService.login(request))
    }
}