package mk.ukim.finki.zborle.zborlebackend.security

import com.google.firebase.auth.FirebaseAuth
import org.springframework.stereotype.Service

@Service
class FirebaseTokenVerifier(
    private val firebaseAuth: FirebaseAuth,
) {

    fun verify(token: String): String? =
        try {
            val decodedToken = firebaseAuth.verifyIdToken(token)
            decodedToken.uid
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
}