package com.moussa79m.ecommerce_app

import android.content.Context
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore

class AppUtils {
    fun showToast(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    fun addProductToCart(context: Context,productId: String) {
        val uId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val userDoc = Firebase.firestore.collection("users").document(uId)

        userDoc.update("cartItems.$productId", FieldValue.increment(1))
            .addOnSuccessListener {
                showToast(context, "Product added to cart")
            }.addOnFailureListener {
                showToast(context, "Failed to add product to cart")
            }

    }

    fun removeFromCart(
        context: Context,
        productId: String,
        currentQuantity: Long=1L,
        removeAll: Boolean=false
    ) {
        val uId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val userDoc = Firebase.firestore
            .collection("users")
            .document(uId)

        val updateValue: Any = if (removeAll || currentQuantity <= 1L) {
            FieldValue.delete()

        } else {
            FieldValue.increment(-1)
        }
        userDoc.update("cartItems.$productId", updateValue)
            .addOnSuccessListener {
                showToast(context, "Product removed from cart")
            }
            .addOnFailureListener {
                showToast(context, "Failed to remove product from cart")
            }


    }
    fun getDiscountPercentage(): Float{
        return 10.0f
    }
    fun getTaxPercentage(): Float{
        return 13.0f
    }

}