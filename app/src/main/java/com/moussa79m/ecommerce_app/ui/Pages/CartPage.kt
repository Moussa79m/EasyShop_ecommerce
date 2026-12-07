package com.moussa79m.ecommerce_app.ui.Pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.auth.User
import com.google.firebase.firestore.firestore
import com.moussa79m.ecommerce_app.Models.ProductModel
import com.moussa79m.ecommerce_app.Models.UserModel
import com.moussa79m.ecommerce_app.ui.Components.CartItemView
import com.moussa79m.ecommerce_app.ui.GlobalNavigation

@Composable
fun CartPage(modifier: Modifier = Modifier) {

    val userModel = remember { mutableStateOf(UserModel()) }
    // استخدام DisposableEffect بدلاً من LaunchedEffect لإغلاق المستمع عند مغادرة الشاشة
    DisposableEffect (Unit) {
       val uId= FirebaseAuth.getInstance().currentUser?.uid
        val listener=uId?.let {
            Firebase.firestore.collection("users")
                .document(uId)
                .addSnapshotListener { snapshot, _ ->
                if (snapshot!=null){
                    val result =snapshot.toObject(UserModel::class.java)
                    if(result!=null){
                        userModel.value=result
                    }
                }
            }
        }

        onDispose {
            listener?.remove()
        }
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(14.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Your cart",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier= Modifier.height(12.dp))
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            // تمرير key = { it.first } ضروري جداً لربط كل عنصر بالـ productId الخاص به
            items(userModel.value.cartItems.toList(),
                key = {it.first}){
                (productId, quantity) ->
                CartItemView(productId = productId, quantity = quantity)

            }
        }
        Spacer(modifier= Modifier.height(12.dp))
        Button(onClick = {
            GlobalNavigation.navController.navigate("CheckoutPage")
        },modifier= Modifier.fillMaxWidth().height(50.dp)) {
            Text(text = "Checkout", fontSize = 16.sp)
        }

    }

}