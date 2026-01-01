package com.trackmyhours.presentation.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi

enum class WorkDay(val label: String) {
    SEG("Segunda"),
    TER("Terça"),
    QUA("Quarta"),
    QUI("Quinta"),
    SEX("Sexta"),
    SAB("Sábado"),
    DOM("Domingo"),
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WorkDaysSelector(
    selected: Set<WorkDay>,
    onToggle: (WorkDay) -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
        maxItemsInEachRow = 4 // deixa 4 em cima e o resto embaixo (como no print)
    ) {
        WorkDay.entries.forEach { day ->
            val isSelected = day in selected

            FilterChip(
                selected = isSelected,
                onClick = { onToggle(day) },
                label = { Text(day.label) },
                shape = MaterialTheme.shapes.medium,
                border = if (isSelected) null else BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outline
                ),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Blue40, // seu azul
                    selectedLabelColor = Color.White,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}