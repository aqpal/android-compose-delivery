package com.example.reviewforandroidapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.MenuItem
import com.example.reviewforandroidapp.ui.theme.AppDarkText
import com.example.reviewforandroidapp.ui.theme.AppEmerald
import com.example.reviewforandroidapp.ui.theme.AppLightGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartCheckoutScreen(
    cartItems: List<Pair<MenuItem, Int>>,
    deliveryFee: Double,
    onConfirmOrder: (customNotes: String, addressText: String) -> Unit
) {
    var customNotes by remember { mutableStateOf("") }
    var addressText by remember { mutableStateOf("") }

    val itemsTotalPrice = cartItems.sumOf { it.first.price * it.second }
    val finalTotalPrice = itemsTotalPrice + deliveryFee

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.review_order_title), fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = AppLightGray
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "العناصر المختارة:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    cartItems.forEach { (item, qty) ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(text = "$qty x ${item.name}", color = AppDarkText)
                            Text(text = "${item.price * qty} ${stringResource(R.string.currency)}", color = Color.Gray)
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = stringResource(R.string.order_notes), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                OutlinedTextField(
                    value = customNotes,
                    onValueChange = { customNotes = it },
                    placeholder = { Text(stringResource(R.string.order_notes_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppEmerald)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = stringResource(R.string.address_label), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                OutlinedTextField(
                    value = addressText,
                    onValueChange = { addressText = it },
                    placeholder = { Text(stringResource(R.string.address_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppEmerald)
                )
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = stringResource(R.string.items_total))
                        Text(text = "$itemsTotalPrice ${stringResource(R.string.currency)}")
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = stringResource(R.string.delivery_fee))
                        Text(text = "$deliveryFee ${stringResource(R.string.currency)}", color = AppEmerald, fontWeight = FontWeight.Bold)
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = stringResource(R.string.total_price), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(text = "$finalTotalPrice ${stringResource(R.string.currency)}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AppEmerald)
                    }
                }
            }

            Button(
                onClick = { onConfirmOrder(customNotes, addressText) },
                enabled = addressText.isNotBlank() && cartItems.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = AppEmerald),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(text = stringResource(R.string.confirm_order_btn), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
