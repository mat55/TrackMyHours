package com.trackmyhours.presentation.notes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.trackmyhours.R
import com.trackmyhours.presentation.notes.model.NotesData
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.Blue80
import com.trackmyhours.presentation.theme.Green40
import com.trackmyhours.presentation.theme.Green80
import com.trackmyhours.presentation.theme.Orange40
import com.trackmyhours.presentation.theme.Orange80
import com.trackmyhours.presentation.theme.Purple40
import com.trackmyhours.presentation.theme.Purple80
import com.trackmyhours.presentation.theme.TrackMyHoursTheme

@Composable
fun NotesCard(cardInfo: NotesData) {
    OutlinedCard(
        modifier = Modifier.size(150.dp, 130.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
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
            if(cardInfo.title != null) {
                Text(
                    text = cardInfo.title,
                    modifier = Modifier.padding(top = 8.dp),
                    fontSize = 25.sp
                )
            }

            if (cardInfo.description != null) {
                Text(
                    text = cardInfo.description,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}

@Composable
fun NotesScreen() {
    val cardItems = listOf(
        NotesData(
            id = 1,
            title = "0",
            description = "Pendentes",
            date = "12/12/2023",
            icon = R.drawable.description,
            iconBackgroundColor = Blue80,
            iconTint = Blue40
        ),
        NotesData(
            id = 2,
            title = "18h",
            description = "Horas no mês",
            date = "12/12/2023",
            icon = R.drawable.schedule,
            iconBackgroundColor = Green80,
            iconTint = Green40
        ),
        NotesData(
            id = 3,
            title = null,
            description = "Config MÊS",
            date = "12/12/2023",
            icon = R.drawable.settings,
            iconBackgroundColor = Purple80,
            iconTint = Purple40
        ),
        NotesData(
            id = 4,
            title = null,
            description = "Config ME (RF)",
            date = "12/12/2023",
            icon = R.drawable.settings,
            iconBackgroundColor = Orange80,
            iconTint = Orange40
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Notas",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = "Gerencie suas notas fiscais",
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
                NotesCard(cardInfo = cardInfo)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Blue40,
                contentColor = Color.White
            )
        ) {
            Text("Nova Nota Fiscal")
        }
    }
}

@Composable
@PreviewLightDark
fun NotesPreview() {
    TrackMyHoursTheme {
        NotesScreen()
    }
}