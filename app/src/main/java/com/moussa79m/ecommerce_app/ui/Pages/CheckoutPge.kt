package com.moussa79m.ecommerce_app.ui.Pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldPath
import com.google.firebase.firestore.firestore
import com.moussa79m.ecommerce_app.AppUtils
import com.moussa79m.ecommerce_app.Models.ProductModel
import com.moussa79m.ecommerce_app.Models.UserModel
import com.moussa79m.ecommerce_app.ui.GlobalNavigation

@Composable
fun CheckoutPage(modifier: Modifier = Modifier) {
    val userModel = remember { mutableStateOf(UserModel()) }
    val productList = remember { mutableStateListOf<ProductModel>() }

    val subTotal = remember { mutableFloatStateOf(0f) }
    val discount = remember { mutableFloatStateOf(0f) }
    val tax = remember { mutableFloatStateOf(0f) }
    val total = remember { mutableFloatStateOf(0f) }

    // بنجسب هنا كل حاجه من المحموع الكلى قبل الضريبة
// والخصومات وبعدين المجموع بعد الضريبة
// والخصومات ونبين الضريببة والخصومات كمان
    fun calculateAndAssign() {
        subTotal.floatValue = 0f
        productList.forEach { product ->
            if (product.actualPrice.isNotEmpty()) {
                val quantity = userModel.value.cartItems[product.id] ?: 0L
                subTotal.floatValue += product.actualPrice.toFloat() * quantity
            }
        }
        discount.floatValue = subTotal.floatValue * (AppUtils().getDiscountPercentage() / 100f)
        tax.floatValue = subTotal.floatValue * (AppUtils().getTaxPercentage() / 100f)

        val rawTotal = subTotal.floatValue - discount.floatValue + tax.floatValue
        total.floatValue = "%.2f".format(java.util.Locale.US,rawTotal).toFloat()
    }
    LaunchedEffect(Unit) {
        val uId = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect
        Firebase.firestore.collection("users")
            .document(uId)
            .get()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val result = task.result.toObject(UserModel::class.java)
                    if (result != null) {
                        userModel.value = result
                        val cartProductsIds = result.cartItems.keys.toList()
                        if (cartProductsIds.isNotEmpty()) {
                            Firebase.firestore.collection("data")
                                .document("stock")
                                .collection("products").whereIn(
                                    FieldPath.documentId(), cartProductsIds
                                ).get().addOnCompleteListener { productTask ->
                                    if (productTask.isSuccessful) {
                                        val resultProducts =
                                            productTask.result.toObjects(ProductModel::class.java)
                                        productList.clear()
                                        productList.addAll(resultProducts)
                                        calculateAndAssign()
                                    }
                                }
                        }
                    }
                }
            }
    }

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(text = "Checkout", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Deliver to :", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            Text(text = userModel.value.name)
            Text(text = userModel.value.address.ifEmpty { "No address added yet" })

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))

            RowCheckoutItems(title = "Subtotal", value = subTotal.floatValue.toString())
            Spacer(modifier = Modifier.height(8.dp))
            RowCheckoutItems(title = "Discount (-)", value = discount.floatValue.toString())
            Spacer(modifier = Modifier.height(8.dp))
            RowCheckoutItems(title = "Tax (+)", value = tax.floatValue.toString())

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "To Pay",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                text = "$" + total.floatValue.toString(),
                modifier = Modifier.fillMaxWidth(),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier= Modifier.height(12.dp))
            Button(onClick = {
//        GlobalNavigation.navController.navigate("CheckoutPage")
            },modifier= Modifier.fillMaxWidth().height(50.dp)) {
                Text(text = "submit", fontSize = 16.sp)}

    }
    }


@Composable
fun RowCheckoutItems(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text(text = "$$value", fontSize = 18.sp)
    }
}