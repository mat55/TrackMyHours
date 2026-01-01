package com.trackmyhours.presentation.absence

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.trackmyhours.R
import com.trackmyhours.domain.AbsenceDto
import com.trackmyhours.presentation.absence.viewModel.AbsenceViewModel
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.Blue80
import com.trackmyhours.presentation.theme.TrackMyHoursTheme

@Composable
fun AbsenceForm(
    absenceId: Int? = null,
    viewModel: AbsenceViewModel = hiltViewModel()
) {
    val loaded by viewModel.getAbsence(absenceId).collectAsState(initial = null)

    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var selectedAbsenceType by remember { mutableStateOf<AbsenceType?>(null) }
    var reason by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current

    LaunchedEffect(loaded?.id) {
        loaded?.let {
            startDate = it.startDate
            endDate = it.endDate
            selectedAbsenceType = AbsenceType.toAbsenceType(it.type)
            reason = it.reason
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
            .imePadding()
    ) {
        Text(
            text = "Ausências",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
        )
        OutlinedCard(Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = "Tipos de Ausência",
                    style = MaterialTheme.typography.labelMedium,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(bottom = 10.dp)
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    userScrollEnabled = false
                ) {
                    items(AbsenceType.entries) { absenceType ->
                        TypeAbsenceButton(
                            type = absenceType,
                            isSelected = selectedAbsenceType == absenceType,
                            onClick = { selectedAbsenceType = absenceType }
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "Data Início",
                    style = MaterialTheme.typography.labelMedium,
                    fontSize = 15.sp
                )

                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("dd/mm/aaaa") },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.calendar),
                            contentDescription = "Abrir calendário",
                            modifier = Modifier.clickable {
                                Toast
                                    .makeText(context, "Abrir calendário!", Toast.LENGTH_SHORT)
                                    .show()
                                // TODO: Substituir o Toast pela lógica de abrir um DatePickerDialog
                            }
                        )
                    },
                    singleLine = true
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "Data Fim",
                    style = MaterialTheme.typography.labelMedium,
                    fontSize = 15.sp
                )

                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("dd/mm/aaaa") },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.calendar),
                            contentDescription = "Abrir calendário",
                            modifier = Modifier.clickable {
                                Toast
                                    .makeText(context, "Abrir calendário!", Toast.LENGTH_SHORT)
                                    .show()
                                // TODO: Substituir o Toast pela lógica de abrir um DatePickerDialog
                            }
                        )
                    },
                    singleLine = true
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "Motivo",
                    style = MaterialTheme.typography.labelMedium,
                    fontSize = 15.sp
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    placeholder = { Text("Descreva o motivo...") }
                )

                if (showError != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = showError!!,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if(startDate.isBlank() || endDate.isBlank() || selectedAbsenceType == null || reason.isBlank()) {
                            showError = "Preencha os dados corretamente"
                            return@Button
                        }

                        val dto = AbsenceDto(
                            id = absenceId ?: 0,
                            startDate = startDate,
                            endDate = endDate,
                            type = selectedAbsenceType?.label ?: "",
                            reason = reason
                        )
                        viewModel.upsertAbsence(dto)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue40,
                        contentColor = Color.White
                    )
                ) {
                    Text("SALVAR")
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

enum class AbsenceType(val label: String, val icon: Int) {
    VACATION("Férias", R.drawable.umbrella),
    SICK_LEAVE("Atestado", R.drawable.calendar),
    DAY_OFF("Folga", R.drawable.coffee),
    JUSTIFIED("Justificativa", R.drawable.description);

    companion object {
        fun toAbsenceType(type: String): AbsenceType? {
            return entries.firstOrNull { it.label == type }
        }
    }
}

@Composable
fun TypeAbsenceButton(
    type: AbsenceType,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val containerColor =
        if (isSelected) Blue80 else MaterialTheme.colorScheme.surface

    val borderColor =
        if (isSelected) Blue40 else MaterialTheme.colorScheme.onSurfaceVariant

    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .width(0.dp)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = containerColor,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = type.icon),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = type.label,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
@PreviewLightDark
fun AbsenceFormPreview() {
    TrackMyHoursTheme {
        AbsenceForm()
    }
}