package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.LoginScreen
import com.filkom.mycv2.screen.DetailScreen
import com.filkom.mycv2.screen.DaftarScreen
import com.filkom.mycv2.ui.theme.MyCV2Theme
import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavigation(navController)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(
                onLogin = { nim, nama, email ->
                    val encodedNama = URLEncoder.encode(nama, StandardCharsets.UTF_8.toString())
                    val encodedEmail = URLEncoder.encode(email, StandardCharsets.UTF_8.toString())
                    navController.navigate("detail/$nim/$encodedNama/$encodedEmail/none")
                },
                onDaftar = { navController.navigate("daftar") }
            )
        }

        composable("detail/{nim}/{nama}/{email}/{alamat}") { backStackEntry ->
            val nim = backStackEntry.arguments?.getString("nim") ?: ""
            val nama = URLDecoder.decode(backStackEntry.arguments?.getString("nama") ?: "", StandardCharsets.UTF_8.toString())
            val email = URLDecoder.decode(backStackEntry.arguments?.getString("email") ?: "", StandardCharsets.UTF_8.toString())
            val alamat = URLDecoder.decode(backStackEntry.arguments?.getString("alamat") ?: "", StandardCharsets.UTF_8.toString())

            DetailScreen(
                nim = nim,
                nama = nama,
                email = email,
                alamat = if (alamat == "none") "" else alamat,
                onDaftar = { navController.navigate("daftar") }
            )
        }

        composable("daftar") {
            DaftarScreen(
                onSimpan = { nim, nama, email, alamat ->
                    val encodedNama = URLEncoder.encode(nama, StandardCharsets.UTF_8.toString())
                    val encodedEmail = URLEncoder.encode(email, StandardCharsets.UTF_8.toString())
                    val encodedAlamat = URLEncoder.encode(alamat, StandardCharsets.UTF_8.toString())

                    navController.navigate("detail/$nim/$encodedNama/$encodedEmail/$encodedAlamat")
                }
            )
        }
    }
}
