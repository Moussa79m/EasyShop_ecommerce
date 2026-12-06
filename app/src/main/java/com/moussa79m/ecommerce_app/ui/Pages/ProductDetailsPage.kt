package com.moussa79m.ecommerce_app.ui.Pages

import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.moussa79m.ecommerce_app.AppUtils
import com.moussa79m.ecommerce_app.Models.ProductModel
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType

@Composable
fun ProductDetailsPage(modifier: Modifier = Modifier, productId: String) {
    val context = LocalContext.current
    var product by remember { mutableStateOf(ProductModel()) }
    LaunchedEffect(productId) {
        Firebase.firestore.collection("data")
            .document("stock")
            .collection("products")
            .document(productId)
            .get()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val result = task.result.toObject(ProductModel::class.java)
                    if (result != null) {
                        product = result
                    }
                }
            }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = product.title,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(8.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val pagerState = rememberPagerState(pageCount = { product.images.size })

            if (product.images.isNotEmpty()){
               HorizontalPager(
                   state = pagerState,
                   pageSpacing = 24.dp,

               )
               {
                   AsyncImage(
                       model = product.images[it],
                       contentDescription = "product images",
                       modifier = modifier
                           .fillMaxWidth()
                           .height(220.dp)
                           .clip(RoundedCornerShape(16.dp))
                   )
               }

               Spacer(modifier = Modifier.height(12.dp))
               DotsIndicator(
                   dotCount = product.images.size, pagerState = pagerState, type = ShiftIndicatorType(
                       DotGraphic(color = MaterialTheme.colorScheme.primary, size = 6.dp)
                   )
               )
           }
        }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$" + product.price,
                    fontSize = 16.sp,
                    style = TextStyle(textDecoration = TextDecoration.LineThrough)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "$" + product.actualPrice,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { /* منطق المفضلة لاحقاً */ }) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "Add to Favorite"
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    AppUtils().addProductToCart(context = context, productId = productId)
                }, modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Add to Cart ", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Product Description :", fontWeight = FontWeight.Bold, fontSize = 18.sp, textAlign = TextAlign.Start)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = product.description, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))
            if (product.otherDetails.isNotEmpty()) {
                Text(
                    text = "Other Product Details :",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                product.otherDetails.forEach { (key, value) ->

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)) {

                        Text(text = "$key : ",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold)

                        Text(text = "$value ",
                            fontSize = 16.sp,)
                    }
                }

            }


        }
    }

