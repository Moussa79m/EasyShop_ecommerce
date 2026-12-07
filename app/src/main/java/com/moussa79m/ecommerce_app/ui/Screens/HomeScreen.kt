package com.moussa79m.ecommerce_app.ui.Screens

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Person2
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.moussa79m.ecommerce_app.ui.Pages.CartPage
import com.moussa79m.ecommerce_app.ui.Pages.FavoritePage
import com.moussa79m.ecommerce_app.ui.Pages.HomePage
import com.moussa79m.ecommerce_app.ui.Pages.ProfilePage


@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavController) {
    val navItemList = listOf<NavItem>(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("Cart", Icons.Default.ShoppingCart),
        NavItem("Profile", Icons.Default.Person)
    )
    var selectedItem by rememberSaveable() { mutableStateOf(0) }
    Scaffold(
        bottomBar = {
            NavigationBar {
navItemList.forEachIndexed { index, navItem ->
    NavigationBarItem(
        selected = index==selectedItem,
        onClick = { selectedItem = index },
        label = { Text(text = navItem.label) },
        icon  ={Icon(imageVector = navItem.icon, contentDescription = navItem.label)})
}
            }
        }
    )
    {
        ContentScreen(modifier.padding(it),selectedItem)
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier,selectedIndex:Int) {
    when(selectedIndex){
        0->HomePage()
        1->FavoritePage()
        2->CartPage()
        3->ProfilePage()

    }
}

data class NavItem(val label: String, val icon: ImageVector)