package com.moussa79m.ecommerce_app.Models

import com.google.firebase.firestore.DocumentId

data class ProductModel(
    @DocumentId
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val price: String = "",
    val actualPrice: String = "",
    val category: String = "",
    val stock: Int = 0,
    val isActive: Boolean = false ,
    val images: List<String> = emptyList(),
    val otherDetails: Map<String, String> =mapOf()
)
