package com.example.appmoduloa2.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmoduloa2.Attraction
import com.example.appmoduloa2.baseAttractions
import com.example.appmoduloa2.navigation.NavigationController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomePage(navCtrl: NavigationController) {
    var text by remember { mutableStateOf("") }

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        state = rememberTopAppBarState()
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            // 2. Обязательно связываем скролл экрана с панелью
            .nestedScroll(scrollBehavior.nestedScrollConnection),

        topBar = {
            // 3. Используем именно LargeTopAppBar (или MediumTopAppBar)
            LargeTopAppBar(
                title = {
                    Column() {
                        Text("Welcome to ", fontSize = 50.sp, )
                        Row() {
                            Text("France", color = Color(0xFFFFA726), fontSize = 50.sp)
                            Text("!", fontSize = 50.sp)
                        }
                    }

                },
                scrollBehavior = scrollBehavior,
                expandedHeight = 220.dp
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                contentColor = Color.Black
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { navCtrl.navigateTo(Screens.AttractionsPage) },
                    label = { Text("Attractions") },
                    icon = { Icon(Icons.Default.LocationOn, contentDescription = "Account") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .background(Color(0xFFF3F3F3))

        ) {


//            Column() {
//                Text("Welcome to ", fontSize = 50.sp)
//                Row() {
//                    Text("France", color = Color(0xFFFFA726), fontSize = 50.sp)
//                    Text("!", fontSize = 50.sp)
//                }
//            }

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = text,
                onValueChange = { text = it },
                label = { Text("Поиск") },
                placeholder = { Text("Поиск") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalItemSpacing = 12.dp
            ) {
                items(
                    items = baseAttractions,
                    key = { it.id }
                ) { attraction ->
                    AttractionsCard(
                        attraction = attraction
                    )
                }
            }

        }


    }
}

@Composable
fun AttractionsCard(attraction: Attraction) {
    var isLiked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Image(
                painter = painterResource(id = attraction.imageRes),
                contentDescription = attraction.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .heightIn(
                        min = 100.dp,
                        max = 200.dp
                    )
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                attraction.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row() {
                Text(
                    attraction.publishUsername,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = if (isLiked) Color.Red else Color.Gray,
                        modifier = Modifier.clickable {
                            isLiked = !isLiked
                        }
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        attraction.likes,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            //
        }
    }
}