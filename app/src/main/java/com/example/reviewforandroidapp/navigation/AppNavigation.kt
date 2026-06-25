package com.example.reviewforandroidapp.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.reviewforandroidapp.data.model.MenuItem
import com.example.reviewforandroidapp.data.model.OrderStatus
import com.example.reviewforandroidapp.data.model.Store
import com.example.reviewforandroidapp.ui.SharedDeliveryViewModel
import com.example.reviewforandroidapp.ui.screens.*

@Composable
fun AppNavigation(navController: NavHostController) {
    val sharedViewModel: SharedDeliveryViewModel = viewModel()

    // Mock data (should ideally come from a repository/API)
    val mockMenuItems = remember {
        listOf(
            MenuItem(1, "وجبة برغر دبل", "لحم مشوي مع الإضافات", 3.0),
            MenuItem(2, "بيتزا خضار وسط", "عجينة إيطالية طازجة", 4.5),
            MenuItem(3, "مشروب غازي", "بارد 330 مل", 1.0)
        )
    }

    NavHost(navController = navController, startDestination = Routes.AUTH) {
        composable(Routes.AUTH) {
            AuthenticationMainScreen(
                onAuthSuccess = { _, _ ->
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            CustomerHomeScreen(
                addressText = "خانيونس، شارع البحر",
                sponsoredStores = listOf(
                    Store(1, "سوبر ماركت التوفير", 1.0),
                    Store(2, "مطعم الشيف الماهر", 1.5)
                ),
                onStoreClick = { store ->
                    navController.navigate("menu/${store.name}/${store.deliveryFee}")
                },
                onCategoryClick = { categoryName ->
                    navController.navigate("category/$categoryName")
                }
            )
        }

        composable(
            route = Routes.CATEGORY,
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            CategoryStoresScreen(
                categoryTitle = categoryName,
                storesList = listOf(Store(3, "بقالة الأمانة", 1.0)),
                onBackClick = { navController.popBackStack() },
                onStoreClick = { store ->
                    navController.navigate("menu/${store.name}/${store.deliveryFee}")
                },
                onCustomOrderClick = {
                    navController.navigate("cart/1.5")
                }
            )
        }

        composable(
            route = Routes.MENU,
            arguments = listOf(
                navArgument("storeName") { type = NavType.StringType },
                navArgument("deliveryFee") { type = NavType.FloatType }
            )
        ) { backStackEntry ->
            val storeName = backStackEntry.arguments?.getString("storeName") ?: ""
            val deliveryFee = backStackEntry.arguments?.getFloat("deliveryFee")?.toDouble() ?: 0.0
            val cartState by sharedViewModel.cartQuantities.collectAsState()

            StoreMenuScreen(
                storeName = storeName,
                menuItems = mockMenuItems,
                cartQuantities = cartState,
                onQuantityChanged = { item, qty -> sharedViewModel.updateQuantity(item, qty) },
                onViewCartClick = { navController.navigate("cart/$deliveryFee") }
            )
        }

        composable(
            route = Routes.CART,
            arguments = listOf(navArgument("deliveryFee") { type = NavType.FloatType })
        ) { backStackEntry ->
            val deliveryFee = backStackEntry.arguments?.getFloat("deliveryFee")?.toDouble() ?: 0.0
            val selectedItems = sharedViewModel.getSelectedCartItems(mockMenuItems)

            CartCheckoutScreen(
                cartItems = selectedItems,
                deliveryFee = deliveryFee,
                onConfirmOrder = { _, _ ->
                    sharedViewModel.clearCart()
                    navController.navigate(Routes.TRACKING) {
                        popUpTo(Routes.HOME)
                    }
                }
            )
        }

        composable(Routes.TRACKING) {
            OrderTrackingScreen(
                currentStatus = OrderStatus.ACCEPTED,
                driverName = "جاري التكليف...",
                driverPhone = "",
                driverVehicle = ""
            )
        }
    }
}
