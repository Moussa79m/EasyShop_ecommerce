package com.moussa79m.ecommerce_app.ui.Pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moussa79m.ecommerce_app.ui.Components.BannerView
import com.moussa79m.ecommerce_app.ui.Components.CategoryView
import com.moussa79m.ecommerce_app.ui.Components.HeaderView

@Composable
fun HomePage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        ) {
        HeaderView()
        Spacer(modifier = Modifier.height(12.dp))
        BannerView()
        Spacer(modifier = Modifier.height(12.dp))
        CategoryView()
    }
}