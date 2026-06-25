package com.example.reviewforandroidapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.MenuItem
import com.example.reviewforandroidapp.ui.components.MenuItemCard
import com.example.reviewforandroidapp.ui.theme.AppEmerald
import com.example.reviewforandroidapp.ui.theme.AppLightGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreMenuScreen(
    storeName: String,
    menuItems: List<MenuItem>,
    cartQuantities: Map<Int, Int>,
    onQuantityChanged: (MenuItem, Int) -> Unit,
    onViewCartClick: () -> Unit
) {
    val totalItemsInCart = cartQuantities.values.sum()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = storeName, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            if (totalItemsInCart > 0) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shadowElevation = 8.dp,
                    color = Color.White
                ) {
                    Button(
                        onClick = onViewCartClick,
                        colors = ButtonDefaults.buttonColors(containerColor = AppEmerald),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .height(50.dp)
                    ) {
                        Text(text = stringResource(R.string.view_cart_btn, totalItemsInCart), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        containerColor = AppLightGray
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(menuItems) { item ->
                val quantity = cartQuantities[item.id] ?: 0
                MenuItemCard(
                    item = item,
                    quantity = quantity,
                    onIncrease = { onQuantityChanged(item, quantity + 1) },
                    onDecrease = { if (quantity > 0) onQuantityChanged(item, quantity - 1) }
                )
            }
        }
    }
}
