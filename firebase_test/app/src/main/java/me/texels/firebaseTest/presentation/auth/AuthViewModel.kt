package me.texels.firebaseTest.presentation.auth


import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        if (email.isBlank() || password.isBlank()) {
            onError("Preencha todos os campos.")
            return
        }

        auth.signInWithEmailAndPassword(
            email.trim(),
            password
        )
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onError(
                    it.message ?: "Erro ao realizar login."
                )
            }
    }

    fun register(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        if (
            name.isBlank() ||
            email.isBlank() ||
            password.isBlank()
        ) {
            onError("Preencha todos os campos.")
            return
        }

        if (password.length < 6) {
            onError(
                "A senha precisa ter pelo menos 6 caracteres."
            )
            return
        }

        auth.createUserWithEmailAndPassword(
            email.trim(),
            password
        )
            .addOnSuccessListener { result ->

                val user = result.user

                if (user == null) {
                    onError("Não foi possível criar o usuário.")
                    return@addOnSuccessListener
                }

                val profileUpdates =
                    com.google.firebase.auth.userProfileChangeRequest {
                        displayName = name.trim()
                    }

                user.updateProfile(profileUpdates)
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener {
                        onSuccess()
                    }
            }
            .addOnFailureListener {
                onError(
                    it.message ?: "Erro ao criar conta."
                )
            }
    }
}