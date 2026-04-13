package com.example.appmoduloa2.navigation

import androidx.compose.runtime.mutableStateListOf
import com.example.appmoduloa2.Screens.Screens

class NavigationController {

    private val navStack = mutableStateListOf<Screens>(Screens.HomePage)


    val currentScreen: Screens
        get() = navStack.last()

    fun navigateTo(screen: Screens) {
        navStack.add(screen)
    }

}