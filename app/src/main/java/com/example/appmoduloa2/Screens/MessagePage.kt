package com.example.appmoduloa2.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.R
import com.example.appmoduloa2.navigation.NavigationController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagePage(navCtrl: NavigationController) {
    Scaffold(


        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Messages",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                navigationIcon = {
                    IconButton(onClick = { navCtrl.navigateTo(Screens.AccountPage_2) }) {
                        Icon(Icons.Filled.ArrowBackIosNew, contentDescription = null)
                    }
                }

            )
        },
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize()
            .background(Color(0xFFF3F3F3))
                .padding(padding)


            ) {

            Box(
                modifier = Modifier
                    .padding(all = 20.dp)
                    .clip(shape = MaterialTheme.shapes.medium)
                    .background(Color.White)



            ) {
                Row(modifier = Modifier) {
                    Image(
                        painter = painterResource(
                            com.example.appmoduloa2.R.drawable.moscow
                        ),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(100.dp)
//                            .heightIn(max = 100.dp)
                            .clip(shape = MaterialTheme.shapes.medium)
                    )

                    Column(modifier = Modifier.padding(10.dp)) {
                        Row() {
                            Text("Likes", style = MaterialTheme.typography.bodyLarge)
                            Spacer(modifier = Modifier.weight(1f))

                            Text("14:08", style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(modifier = Modifier.height(20.dp))


                        Text(
                            "Username likes the post...",
                            style = MaterialTheme.typography.bodyMedium
                        )

                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))


            Box(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .clip(shape = MaterialTheme.shapes.medium)
                    .background(Color.White)


            ) {
                Row(modifier = Modifier) {
                    Image(
                        painter = painterResource(
                            com.example.appmoduloa2.R.drawable.moscow
                        ),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(100.dp)
//                            .heightIn(max = 100.dp)
                            .clip(shape = MaterialTheme.shapes.medium)
                    )

                    Column(modifier = Modifier.padding(10.dp)) {
                        Row() {
                            Text("Comments", style = MaterialTheme.typography.bodyLarge)
                            Spacer(modifier = Modifier.weight(1f))

                            Text("14:08", style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(modifier = Modifier.height(20.dp))


                        Text(
                            "Username likes the post...",
                            style = MaterialTheme.typography.bodyMedium
                        )

                    }
                }
            }

        }
    }
}