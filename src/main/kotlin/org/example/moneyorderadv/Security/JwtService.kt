package org.example.moneyorderadv.Security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Component
import java.util.*

@Component
class JwtService {
    private val secretKey = Keys.hmacShaKeyFor(
        "mysupersecretkey12345678901234567890".toByteArray()
    )

    fun extractUsername(token: String): String =
        Jwts.parserBuilder().setSigningKey(secretKey).build()
            .parseClaimsJws(token).body.subject

    fun generateToken(userDetails: UserDetails): String {
        val claims = mapOf("role" to userDetails.authorities.first().authority)
        val now = Date()
        val expiry = Date(now.time + 1000 * 60 * 60)
        return Jwts.builder()
            .setClaims(claims)
            .setSubject(userDetails.username)
            .setIssuedAt(now)
            .setExpiration(expiry)
            .signWith(secretKey)
            .compact()
    }

    fun validateToken(token: String, userDetails: UserDetails): Boolean {
        val username = extractUsername(token)
        return username == userDetails.username && !isExpired(token)
    }

    private fun isExpired(token: String): Boolean {
        val expiration = Jwts.parserBuilder().setSigningKey(secretKey).build()
            .parseClaimsJws(token).body.expiration
        return expiration.before(Date())
    }
}
