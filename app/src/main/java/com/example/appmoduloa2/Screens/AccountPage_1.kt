package com.example.appmoduloa2.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.appmoduloa2.navigation.NavigationController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountPage1(navCtrl: NavigationController) {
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
                .background(Color(0xFFF3F3F3))
            ,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Account", style = MaterialTheme.typography.headlineLarge)

//            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(80.dp)
                )
            }

            Button(onClick = {navCtrl.navigateTo(Screens.Sign_InUp_Page)}) {
                Text("Join us now", style = MaterialTheme.typography.bodyLarge)
            }

            Text("to discover more sights of France")
        }
    }
}
