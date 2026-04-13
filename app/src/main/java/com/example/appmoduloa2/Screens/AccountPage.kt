package com.example.appmoduloa2.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.appmoduloa2.navigation.NavigationController

@Composable
fun AccountPage(navCtrl: NavigationController) {
    Scaffold(
        bottomBar =
            {
                NavigationBar(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ) {
                    NavigationBarItem(
                        selected = false,
                        onClick = { navCtrl.navigateTo(Screens.AttractionsPage)},
                        label = { Text("Attractions") },
                        icon = { Icon(Icons.Default.LocationOn, contentDescription = "Account") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { navCtrl.navigateTo(Screens.HomePage) },
                        label = { Text("LOGO") },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") }
                    )
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        label = { Text("Account") },
                        icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Профиль") }
                    )
                }
            }
    )
    { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
        ) {
            Text("Account", style = MaterialTheme.typography.headlineLarge)

        }
    }
}
