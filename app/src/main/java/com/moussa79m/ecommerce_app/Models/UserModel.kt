package com.moussa79m.ecommerce_app.Models

data class UserModel(
    val name: String="",
    val email: String="",
    val userId: String="",
    val cartItems: Map<String, Long> = emptyMap(),
    val address: String="",
//ليه Long مش Int؟ لأن Firebase Firestore بيخزن أي أرقام صحيحة تلقائياً بصيغة Long (64-bit)،
// فلو عرفتها Int في Kotlin ممكن يعمل خطأ أثناء التحويل (ClassCastException).
)
