package com.example.appmoduloa2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.appmoduloa2.models.MainViewModel
import com.example.appmoduloa2.navigation.NavHub
import com.example.appmoduloa2.navigation.NavigationController
import com.example.appmoduloa2.ui.theme.AppModuloA2Theme

class MainActivity : ComponentActivity() {

//    private val viewModel: MainViewModel by viewModels()
    private val navigationContoller = NavigationController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppModuloA2Theme {
                NavHub(navigationContoller)
            }
        }
    }
}
