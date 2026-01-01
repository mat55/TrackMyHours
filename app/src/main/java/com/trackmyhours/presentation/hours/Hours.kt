package com.trackmyhours.presentation.hours

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.trackmyhours.presentation.theme.TrackMyHoursTheme
import com.trackmyhours.R
import com.trackmyhours.domain.LaunchedHoursDto
import com.trackmyhours.presentation.hours.viewmodel.HoursViewModel
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.HoursCardPlaceholder
import com.trackmyhours.presentation.theme.Red40


@Composable
fun HoursCard(
    cardInfo: LaunchedHoursDto,
    onEdit: (LaunchedHoursDto) -> Unit,
    onDelete: (LaunchedHoursDto) -> Unit
) {
    OutlinedCard(
        modifier = Modifier.size(150.dp, 150.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.calendar),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = cardInfo.day,
                    modifier = Modifier.padding(start = 12.dp),
                    fontSize = 13.sp
                )
                Text(
                    text = cardInfo.date,
                    modifier = Modifier.padding(start = 8.dp),
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = cardInfo.date,
                    fontSize = 13.sp
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 25.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = cardInfo.activity,
                    fontSize = 22.sp
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${cardInfo.startDate} - ${cardInfo.endDate} • ${cardInfo.intervalTime}",
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = { onEdit(cardInfo) },
                    modifier = Modifier.size(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Editar",
                        tint = Blue40,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(0.1f))
                IconButton(
                    onClick = { onDelete(cardInfo) },
                    modifier = Modifier.size(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Excluir",
                        tint = Red40,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun HoursFilterCard() {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .size(0.dp, 150.dp)
            .padding(bottom = 15.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Semana",
                    modifier = Modifier.padding(start = 12.dp),
                    fontSize = 13.sp
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = null,
                    modifier = Modifier.size(25.dp)
                )
                Text(
                    text = "22/12 - 28/12/2025",
                    fontSize = 22.sp
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    modifier = Modifier.size(25.dp)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.schedule),
                    contentDescription = null,
                    tint = Blue40,
                    modifier = Modifier
                        .size(20.dp)
                        .padding(top = 8.dp)
                )
                Text(
                    text = "8.0h na semana",
                    modifier = Modifier.padding(top = 8.dp),
                    fontSize = 13.sp,
                    color = Blue40
                )
            }
        }
    }
}

@Composable
fun HoursScreen(
    viewModel: HoursViewModel = hiltViewModel(),
    onEditRequest: (LaunchedHoursDto) -> Unit = {}
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Horas Lançadas",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
        )

        HoursFilterCard()

        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.isLoading) items(6) { HoursCardPlaceholder() }
            else {
                items(state.hours) { cardInfo ->
                    HoursCard(cardInfo, onEditRequest) { onDeleteRequest(it, viewModel) }
                }
            }
        }
    }
}

private fun onDeleteRequest(cardInfo: LaunchedHoursDto, viewModel: HoursViewModel) {
    viewModel.deleteHour(cardInfo)
}

@PreviewLightDark
@Composable
fun HoursPreview() {
    TrackMyHoursTheme {
        HoursScreen()
    }
}