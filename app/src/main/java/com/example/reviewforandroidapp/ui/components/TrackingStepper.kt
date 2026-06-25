package com.example.reviewforandroidapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reviewforandroidapp.R
import com.example.reviewforandroidapp.data.model.OrderStatus
import com.example.reviewforandroidapp.ui.theme.AppDarkText
import com.example.reviewforandroidapp.ui.theme.AppEmerald
import com.example.reviewforandroidapp.ui.theme.AppInactiveGray

@Composable
fun TrackingStepper(currentStatus: OrderStatus) {
    val statuses = listOf(
        OrderStatus.ACCEPTED to stringResource(R.string.status_accepted),
        OrderStatus.PURCHASING to stringResource(R.string.status_purchasing),
        OrderStatus.IN_TRANSIT to stringResource(R.string.status_in_transit),
        OrderStatus.DELIVERED to stringResource(R.string.status_delivered)
    )

    Column {
        statuses.forEachIndexed { index, pair ->
            val isCompleted = currentStatus.ordinal >= pair.first.ordinal

            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.width(32.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(
                                color = if (isCompleted) AppEmerald else AppInactiveGray,
                                shape = CircleShape
                            )
                    )
                    if (index < statuses.lastIndex) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .height(50.dp)
                                .background(color = if (currentStatus.ordinal > pair.first.ordinal) AppEmerald else AppInactiveGray)
                        )
                    }
                }

                Text(
                    text = pair.second,
                    fontSize = 16.sp,
                    fontWeight = if (currentStatus == pair.first) FontWeight.Bold else FontWeight.Normal,
                    color = if (isCompleted) AppDarkText else Color.Gray,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .align(Alignment.Top)
                )
            }
        }
    }
}
