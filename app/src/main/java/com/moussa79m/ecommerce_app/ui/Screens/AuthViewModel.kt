package com.moussa79m.ecommerce_app.ui.Screens;

import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.moussa79m.ecommerce_app.Models.UserModel

public class AuthViewModel : ViewModel() {
    private val auth = Firebase.auth
    private val firestore = Firebase.firestore


    fun signup(
        userName: String,
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) {
                val userId = it.result.user?.uid
                val userModel = UserModel(userName, email, userId!!)
                firestore.collection("users").document(userId).set(userModel)
                    .addOnCompleteListener { dbTask ->
                        if (dbTask.isSuccessful) {
                    onResult(true,null)
                        } else {
                            onResult(false, "something went wrong")
                        }
                    }
            } else {
                onResult(false, it.exception?.localizedMessage.toString())
            }
        }
    }

    fun login(email: String, password: String,onResult:(Boolean, String?)-> Unit) {
        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener  {
            if(it.isSuccessful){
                onResult(true,null)
            }else{
                onResult(false,it.exception?.localizedMessage.toString())
            }
        }
    }
}
