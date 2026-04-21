package com.example.appmoduloa2.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.appmoduloa2.R
import com.example.appmoduloa2.navigation.NavigationController

@Composable
fun AttractionsPage(navCtrl: NavigationController) {
    var selectedPlace by remember { mutableStateOf(0) }


    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                contentColor = Color.Black
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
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
                    selected = false,
                    onClick = { navCtrl.navigateTo(Screens.AccountPage_1) },
                    label = { Text("Account") },
                    icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Профиль") }
                )
            }
        }
    ) { padding ->

        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(R.drawable.mapdef),
                contentDescription = null
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp)
            ) {
                Text("Attractions", style = MaterialTheme.typography.headlineLarge)

                //--------------
                if (selectedPlace == 1) {
                    Box(
                        modifier = Modifier
//                            .fillMaxSize()
                            .padding(horizontal = 30.dp, 130.dp)
                            .clip(shape = MaterialTheme.shapes.medium)
                            .background(Color.White)
                    ){
                        Column(modifier = Modifier.fillMaxWidth()
                            .padding(10.dp)

//                            verticalArrangement = Arrangement.Center
                        ) {
                            IconButton(onClick = { selectedPlace = 0 }) {
                                Icon(Icons.Default.Clear, contentDescription = "Назад")
                            }

                            Text("Eiffel Tower", style = MaterialTheme.typography.headlineSmall)

                            Image(
                                painter = painterResource(
                                    R.drawable.london
                                ),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .heightIn(max = 100.dp)
                                    .clip(shape = MaterialTheme.shapes.medium)

                            )

                            Text(
                                "Lorem ipsum dolor sit amet," +
                                        " consectetur adipiscing elit," +
                                        " sed do eiusmod tempor incididunt ut" +
                                        " labore et dolore magna aliqua. Ut enim ad" +
                                        " minim veniam, quis nostrud exercitation ullamco" +
                                        " laboris nisi ut aliquip ex ea commodo consequat." +
                                        " Duis aute irure dolor in reprehenderit in voluptate "
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Button({}, modifier = Modifier) {
                                    Text("Go now")
                                }
                            }

                        }
                    }
                }
                //---------------------


                IconButton(
                    onClick = { selectedPlace = 1 },
                    modifier = Modifier
                        .offset(x = 50.dp, y = 200.dp)
                        .size(64.dp)
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = "Назад",
                        tint = Color(0xFF2196F3)
                    )
                }

                IconButton(
                    onClick = { selectedPlace = 1 },
                    modifier = Modifier
                        .offset(x = 20.dp, y = 580.dp)
                        .size(64.dp)
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = "Назад",
                        tint = Color(0xFF673AB7)
                    )
                }

                IconButton(
                    onClick = { selectedPlace = 1 },
                    modifier = Modifier
                        .offset(x = 220.dp, y = 50.dp)
                        .size(64.dp)
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = "Назад",
                        tint = Color(0xFFFF9800)
                    )
                }






            }
        }
    }
}

@Composable
fun AttractionsDetailPage(navCtrl: NavigationController) {

}