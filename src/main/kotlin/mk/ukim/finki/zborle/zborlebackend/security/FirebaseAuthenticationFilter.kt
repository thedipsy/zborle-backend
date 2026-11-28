package mk.ukim.finki.zborle.zborlebackend.security

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class FirebaseAuthenticationFilter(
    private val tokenVerifier: FirebaseTokenVerifier
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val authorizationHeader = request.getHeader(AUTHORIZATION_HEADER)
        if (authorizationHeader != null && authorizationHeader.startsWith(AUTHORIZATION_HEADER_PREFIX)) {
            val startIndex = AUTHORIZATION_HEADER_PREFIX.length
            val token = authorizationHeader.substring(startIndex = startIndex).trim()

            val uid = if (token.isNotEmpty()) {
                tokenVerifier.verify(token)
            } else {
                null
            }

            if (uid != null) {
                val authentication = UsernamePasswordAuthenticationToken(uid, null, emptyList())
                SecurityContextHolder.getContext().authentication = authentication
            }
        }
        filterChain.doFilter(request, response)
    }


    companion object {
        private const val AUTHORIZATION_HEADER = "Authorization"
        private const val AUTHORIZATION_HEADER_PREFIX = "Bearer "
    }
}