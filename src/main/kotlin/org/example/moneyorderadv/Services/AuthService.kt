package org.example.moneyorderadv.Services

import org.example.moneyorderadv.DTO.AuthRequest
import org.example.moneyorderadv.DTO.AuthResponse
import org.example.moneyorderadv.Security.CustomUserDetailsService
import org.example.moneyorderadv.Security.JwtService
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val jwtService: JwtService,
    private val userDetailsService: CustomUserDetailsService
) {
    fun login(request: AuthRequest): AuthResponse {
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        val userDetails = userDetailsService.loadUserByUsername(request.email)
        val jwt = jwtService.generateToken(userDetails)
        return AuthResponse(jwt)
    }
}
