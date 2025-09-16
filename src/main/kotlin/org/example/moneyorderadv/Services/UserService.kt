package org.example.moneyorderadv.Services

import org.example.moneyorderadv.DTO.RegisterRequest
import org.example.moneyorderadv.DTO.UpdateProfileRequest
import org.example.moneyorderadv.DTO.UpdateUserRequest
import org.example.moneyorderadv.Model.User
import org.example.moneyorderadv.Repositories.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {
    fun createUser(request: RegisterRequest): User {
        if (userRepository.findByEmail(request.email) != null) {
            throw RuntimeException("Email already in use")
        }
        val user = User(
            id = 0,
            firstName = request.firstName,
            lastName = request.lastName,
            email = request.email,
            password = passwordEncoder.encode(request.password)
        )
        return userRepository.save(user)
    }

    fun updateUser(id: Long, request: UpdateUserRequest): User {
        val user = userRepository.findById(id).orElseThrow { RuntimeException("User not found") }
        user.firstName = request.firstName ?: user.firstName
        user.lastName = request.lastName ?: user.lastName
        return userRepository.save(user)
    }

    fun deactivateUser(id: Long) {
        val user = userRepository.findById(id).orElseThrow { RuntimeException("User not found") }
        userRepository.delete(user)
    }

    fun updateOwnProfile(email: String, request: UpdateProfileRequest): User {
        val user = userRepository.findByEmail(email)
            ?: throw RuntimeException("User not found")

        user.firstName = request.firstName
        user.lastName = request.lastName

        if (!request.password.isNullOrBlank()) {
            user.password = passwordEncoder.encode(request.password)
        }

        return userRepository.save(user)
    }

    fun findByEmail(email: String): User {
        return userRepository.findByEmail(email) ?: throw RuntimeException("User not found")
    }
}