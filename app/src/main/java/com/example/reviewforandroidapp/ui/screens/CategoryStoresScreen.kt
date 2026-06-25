package com.example.reviewforandroidapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.Store
import com.example.reviewforandroidapp.ui.components.CategoryStoreCard
import com.example.reviewforandroidapp.ui.components.CustomOrderPlaceholder
import com.example.reviewforandroidapp.ui.theme.AppLightGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryStoresScreen(
    categoryTitle: String,
    storesList: List<Store>,
    onBackClick: () -> Unit,
    onStoreClick: (Store) -> Unit,
    onCustomOrderClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = categoryTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = AppLightGray
    ) { paddingValues ->
        if (categoryTitle == "طلبات أخرى" || categoryTitle == stringResource(R.string.other_orders)) {
            CustomOrderPlaceholder(
                modifier = Modifier.padding(paddingValues),
                onCustomOrderClick = onCustomOrderClick
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(storesList) { store ->
                    CategoryStoreCard(store = store, onClick = { onStoreClick(store) })
                }
            }
        }
    }
}
