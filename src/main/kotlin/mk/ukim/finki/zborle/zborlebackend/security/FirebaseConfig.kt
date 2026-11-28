package mk.ukim.finki.zborle.zborlebackend.security

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.auth.FirebaseAuth
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class FirebaseConfig {

    @Bean
    fun firebaseApp(): FirebaseApp {
        val existingApp = FirebaseApp.getApps()
            .firstOrNull { it.name == FirebaseApp.DEFAULT_APP_NAME }

        if (existingApp != null) {
            return existingApp
        }

        val options = FirebaseOptions.builder()
            .setCredentials(GoogleCredentials.getApplicationDefault())
            .setProjectId("zborle-game")
            .build()

        val app = FirebaseApp.initializeApp(options)
        println("Firebase project ID: ${app.options.projectId}")

        return app
    }

    @Bean
    fun firebaseAuth(firebaseApp: FirebaseApp): FirebaseAuth = FirebaseAuth.getInstance(firebaseApp)
}