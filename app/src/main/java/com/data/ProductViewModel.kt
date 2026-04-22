package com.data

import android.content.Context
import android.net.Uri
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class ProductViewModel(
    private val navController: NavHostController,
    private val context: Context
) {

    private val databaseReference =
        FirebaseDatabase.getInstance().getReference("Products")

    fun uploadProduct(
        imageUri: Uri?,
        name: String,
        price: String,
        description: String
    ) {
        val ref = databaseReference.push()
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

        val productData = mapOf(
            "id" to ref.key,
            "name" to name,
            "price" to price,
            "description" to description,
            "userId" to userId,
            "imageUrl" to imageUri.toString()
        )

        ref.setValue(productData)
            .addOnSuccessListener {
                navController.popBackStack()
            }
            .addOnFailureListener {
                it.printStackTrace()
            }
    }
}