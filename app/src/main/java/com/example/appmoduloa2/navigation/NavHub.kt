package com.example.appmoduloa2.navigation

import androidx.compose.runtime.Composable
import com.example.appmoduloa2.Screens.HomePage
import com.example.appmoduloa2.Screens.AccountPage1
import com.example.appmoduloa2.Screens.AccountPage2
import com.example.appmoduloa2.Screens.AttractionsPage
import com.example.appmoduloa2.Screens.MessagePage
import com.example.appmoduloa2.Screens.Screens
import com.example.appmoduloa2.Screens.SignInUpPage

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

        Screens.AccountPage_1 -> AccountPage1(
            navCtrl = navCtrl,
        )

        Screens.Sign_InUp_Page -> SignInUpPage(
            navCtrl
        )

        Screens.AccountPage_2 -> AccountPage2(navCtrl)
        Screens.MessagePage -> MessagePage(navCtrl)
    }
}