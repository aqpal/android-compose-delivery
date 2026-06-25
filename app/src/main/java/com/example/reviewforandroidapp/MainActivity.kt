package com.example.reviewforandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.reviewforandroidapp.navigation.AppNavigation
import com.example.reviewforandroidapp.navigation.Routes
import com.example.reviewforandroidapp.ui.theme.ReviewForAndroidAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReviewForAndroidAppTheme {
                MainDeliveryApplication()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDeliveryApplication() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val appBarTitle = when {
        currentRoute == Routes.AUTH -> stringResource(R.string.login_title)
        currentRoute == Routes.HOME -> stringResource(R.string.home_title)
        currentRoute?.startsWith("category") == true -> {
            navBackStackEntry?.arguments?.getString("categoryName") ?: stringResource(R.string.categories_title)
        }
        currentRoute?.startsWith("menu") == true -> {
            navBackStackEntry?.arguments?.getString("storeName") ?: stringResource(R.string.menu_title)
        }
        currentRoute?.startsWith("cart") == true -> stringResource(R.string.review_order_title)
        currentRoute == Routes.TRACKING -> stringResource(R.string.tracking_title)
        else -> stringResource(R.string.welcome)
    }

    val showBackButton = currentRoute != Routes.AUTH && currentRoute != Routes.HOME

    Scaffold(
        topBar = {
            if (currentRoute != Routes.AUTH) {
                TopAppBar(
                    title = { Text(text = appBarTitle, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        if (showBackButton) {
                            IconButton(onClick = {
                                if (currentRoute == Routes.TRACKING) {
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.HOME) { inclusive = true }
                                    }
                                } else {
                                    navController.popBackStack()
                                }
                            }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = stringResource(R.string.back)
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            AppNavigation(navController = navController)
        }
    }
}
