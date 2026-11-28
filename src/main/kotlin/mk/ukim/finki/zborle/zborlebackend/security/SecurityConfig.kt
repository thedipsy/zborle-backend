package mk.ukim.finki.zborle.zborlebackend.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpStatus
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
class SecurityConfig(
    private val tokenVerifier: FirebaseTokenVerifier,
) {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain =
        http
            .csrf { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .authorizeHttpRequests { it.anyRequest().authenticated() }
            .exceptionHandling {
                it.authenticationEntryPoint { _, response, _ ->
                    response.sendError(HttpStatus.UNAUTHORIZED.value(), UNAUTHORIZED_MESSAGE)
                }
            }
            .addFilterBefore(
                FirebaseAuthenticationFilter(tokenVerifier),
                UsernamePasswordAuthenticationFilter::class.java,
            )
            .build()

    companion object {
        private const val UNAUTHORIZED_MESSAGE = "Unauthorized"
    }
}