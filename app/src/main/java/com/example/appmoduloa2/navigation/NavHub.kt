package com.example.appmoduloa2.navigation

import androidx.compose.runtime.Composable
import com.example.appmoduloa2.Screens.HomePage
import com.example.appmoduloa2.Screens.AccountPage
import com.example.appmoduloa2.Screens.AttractionsPage
import com.example.appmoduloa2.Screens.Screens

@Composable
fun NavHub(
    navCtrl: NavigationController
) {
    val screen: Screens = navCtrl.currentScreen

    when (screen) {

        Screens.HomePage -> HomePage(
            navCtrl = navCtrl,
        )


        Screens.AttractionsPage -> AttractionsPage(
            navCtrl = navCtrl,
        )

        Screens.AccountPage -> AccountPage(
            navCtrl = navCtrl,
        )


    }
}