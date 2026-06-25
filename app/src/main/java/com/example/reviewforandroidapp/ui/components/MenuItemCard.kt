package com.example.reviewforandroidapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.MenuItem
import com.example.reviewforandroidapp.ui.theme.AppDarkText
import com.example.reviewforandroidapp.ui.theme.AppEmerald

@Composable
fun MenuItemCard(
    item: MenuItem,
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color(0xFFF1F3F5), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📸",
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppDarkText
                )
                if (item.description.isNotEmpty()) {
                    Text(
                        text = item.description,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        maxLines = 2
                    )
                }
                Text(
                    text = "${item.price} ${stringResource(R.string.currency_jo)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppEmerald,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (quantity == 0) {
                Button(
                    onClick = onIncrease,
                    colors = ButtonDefaults.buttonColors(containerColor = AppEmerald),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(text = stringResource(R.string.add), fontWeight = FontWeight.Bold)
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .background(Color(0xFFF1F3F5), RoundedCornerShape(8.dp))
                        .padding(horizontal = 4.dp, vertical = 8.dp)
                ) {
                    IconButton(onClick = onIncrease, modifier = Modifier.size(32.dp)) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "إضافة", tint = AppDarkText)
                    }
                    Text(
                        text = quantity.toString(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppDarkText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.width(32.dp)
                    )
                    IconButton(onClick = onDecrease, modifier = Modifier.size(32.dp)) {
                        Icon(imageVector = Icons.Default.Remove, contentDescription = "حذف", tint = AppDarkText)
                    }
                }
            }
        }
    }
}
