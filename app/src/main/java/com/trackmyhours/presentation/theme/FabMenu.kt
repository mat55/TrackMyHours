package com.trackmyhours.presentation.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.trackmyhours.R

@Composable
fun FabMenu(
    onAddHours: () -> Unit,
    onAddAbsence: () -> Unit,
    onAddNote: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        FloatingActionButton(
            onClick = { expanded = true }
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Adicionar")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Lançar horas") },
                leadingIcon = {
                    Icon(
                        ImageVector.vectorResource(R.drawable.schedule),
                        contentDescription = null
                    )
                },
                onClick = {
                    expanded = false
                    onAddHours()
                }
            )

            DropdownMenuItem(
                text = { Text("Registrar ausência") },
                leadingIcon = { Icon(Icons.Filled.AccountBox, contentDescription = null) },
                onClick = {
                    expanded = false
                    onAddAbsence()
                }
            )

            DropdownMenuItem(
                text = { Text("Nova nota") },
                leadingIcon = {
                    Icon(
                        ImageVector.vectorResource(R.drawable.description),
                        contentDescription = null
                    )
                },
                onClick = {
                    expanded = false
                    onAddNote()
                }
            )
        }
    }
}
