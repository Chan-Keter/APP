package com.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.navigation.ROUTE_DASHBOARD
import com.navigation.ROUTE_LOGIN
import com.navigation.ROUTE_REGISTER

data class User(
    val fullname: String,
    val email: String,
    val password: String,
    val uid: String
)

class AuthViewModel(
    var navController: NavHostController,
    var context: Context

) {

    private var mAuth = FirebaseAuth.getInstance()

    fun signup(fullname: String, email: String, password: String, confirmation: String) {

        if (email.isBlank() || password.isBlank() || confirmation.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
            return
        }

        if (password != confirmation) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    val uid = mAuth.currentUser?.uid

                    if (uid != null) {

                        val userdata = User(
                            fullname,
                            email,
                            password,
                            uid
                        )

                        val regRef = FirebaseDatabase.getInstance()
                            .getReference("Users/$uid")

                        regRef.setValue(userdata).addOnCompleteListener { task ->

                            if (task.isSuccessful) {
                                Toast.makeText(context, "User registered successfully", Toast.LENGTH_LONG).show()
                                navController.navigate(ROUTE_LOGIN)
                            } else {
                                Toast.makeText(context, "Failed to save user data", Toast.LENGTH_LONG).show()
                            }
                        }
                    }

                } else {
                    Toast.makeText(context, "Registration failed", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun login(email: String, password: String) {

        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {
                    Toast.makeText(context, "Successfully logged in", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)
                } else {
                    Toast.makeText(context, "Error logging in", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0)
        }
    }
}