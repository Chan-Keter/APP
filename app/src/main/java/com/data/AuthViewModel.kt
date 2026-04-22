package com.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.navigation.ROUTE_DASHBOARD
import com.navigation.ROUTE_LOGIN

data class User(
    val fullname: String = "",
    val email: String = "",
    val password: String = "",
    val uid: String = ""
)

class AuthViewModel(
    private val navController: NavHostController,
    private val context: Context
) {

    private val mAuth = FirebaseAuth.getInstance()

    fun signup(
        fullname: String,
        email: String,
        password: String,
        confirmation: String
    ) {

        if (email.isBlank() || password.isBlank() || confirmation.isBlank() || fullname.isBlank()) {
            Toast.makeText(context, "All fields are required", Toast.LENGTH_LONG).show()
            return
        }

        if (password != confirmation) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val uid = mAuth.currentUser?.uid

                    if (uid != null) {

                        val user = User(
                            fullname = fullname,
                            email = email,
                            password = password,
                            uid = uid
                        )

                        val ref = FirebaseDatabase.getInstance()
                            .getReference("Users/$uid")

                        ref.setValue(user)
                            .addOnCompleteListener { dbTask ->

                                if (dbTask.isSuccessful) {
                                    Toast.makeText(
                                        context,
                                        "Registration successful",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    navController.navigate(ROUTE_LOGIN)
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Failed to save user data",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                    }

                } else {
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Registration failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    fun login(email: String, password: String) {

        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    Toast.makeText(context, "Login successful", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)
                } else {
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Login failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0)
        }
    }

    fun signapp(fullname: String, email: String, password: String, confirmpass: String) {}
}