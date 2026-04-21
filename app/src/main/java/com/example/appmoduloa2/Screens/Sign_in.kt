package com.example.appmoduloa2.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lint.kotlin.metadata.Visibility
import com.example.appmoduloa2.navigation.NavigationController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInUpPage(
//    onRegister: (User) -> Unit,
    navCtrl: NavigationController
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                    "Sign in/up",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                ) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )

            )
        },
        bottomBar =
            {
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
    ) { padding ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF3F3F3)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .background(Color.White)
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { newEmail ->
                        email = newEmail
                    },
                    label = { Text("Почта") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        unfocusedLabelColor = Color.LightGray
                    )
                )

                Box(contentAlignment = Alignment.CenterEnd) {
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Пароль") },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            unfocusedLabelColor = Color.LightGray
                        )
                    )


                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        if (passwordVisible) {
                            Icon(imageVector = Icons.Filled.Visibility, contentDescription = null)
                        } else {
                            Icon(
                                imageVector = Icons.Filled.VisibilityOff,
                                contentDescription = null
                            )
                        }
                    }
                }

            }

            Spacer(modifier = Modifier.height(12.dp))
//            Spacer(modifier = Modifier.weight(1f))

            Column(modifier = Modifier.padding(all = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    onClick = {
                        navCtrl.navigateTo(Screens.AccountPage_2)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    contentPadding = PaddingValues(vertical = 16.dp),
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = Color(0xFF6149FF)
//                    )
                ) {
                    Text("Sign in/up")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("READ USER AGREEMENT", color = Color(0xFF03A9F4), textDecoration = TextDecoration.Underline)
            }

        }
    }
}
