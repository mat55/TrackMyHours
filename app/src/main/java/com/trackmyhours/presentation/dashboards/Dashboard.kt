package com.trackmyhours.presentation.dashboards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.trackmyhours.presentation.dashboards.model.DashboardCardInfo
import com.trackmyhours.presentation.theme.TrackMyHoursTheme
import com.trackmyhours.R
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.Blue80
import com.trackmyhours.presentation.theme.Green40
import com.trackmyhours.presentation.theme.Green80
import com.trackmyhours.presentation.theme.Purple40
import com.trackmyhours.presentation.theme.Purple80
import com.trackmyhours.presentation.theme.Red40
import com.trackmyhours.presentation.theme.Red80

@Composable
fun DashboardCard(cardInfo: DashboardCardInfo) {
    OutlinedCard(
        modifier = Modifier.size(150.dp, 150.dp),
        /*colors = CardDefaults.cardColors(
            containerColor = Grey40
        )*/
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(35.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(cardInfo.iconBackgroundColor),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(cardInfo.icon),
                    contentDescription = null,
                    tint = cardInfo.iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = cardInfo.title,
                modifier = Modifier.padding(top = 8.dp),
                fontSize = 13.sp
            )
            Text(
                text = cardInfo.value,
                fontSize = 22.sp
            )
        }
    }
}

@Composable
fun DashboardScreen() {
    val cardItems = listOf(
        DashboardCardInfo(
            icon = R.drawable.schedule,
            iconBackgroundColor = Blue80,
            iconTint = Blue40,
            title = "Total Horas",
            value = "17.5h"
        ),
        DashboardCardInfo(
            icon = R.drawable.moving,
            iconBackgroundColor = Green80,
            iconTint = Green40,
            title = "Horas Extras",
            value = "1.5h"
        ),
        DashboardCardInfo(
            icon = R.drawable.calendar,
            iconBackgroundColor = Purple80,
            iconTint = Purple40,
            title = "Dias Trabalhados",
            value = "16h"
        ),
        DashboardCardInfo(
            icon = R.drawable.target,
            iconBackgroundColor = Red80,
            iconTint = Red40,
            title = "Saldo",
            value = "-110.5h"
        ),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Dashboard",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = "Dezembro de 2025",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(cardItems) { cardInfo ->
                DashboardCard(cardInfo = cardInfo)
            }
        }
    }
}

@PreviewLightDark
@Composable
fun DashboardPreview() {
    TrackMyHoursTheme {
        DashboardScreen()
    }
}