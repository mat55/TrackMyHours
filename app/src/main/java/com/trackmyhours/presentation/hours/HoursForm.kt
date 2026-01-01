package com.trackmyhours.presentation.hours

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.trackmyhours.R
import com.trackmyhours.domain.LaunchedHoursDto
import com.trackmyhours.presentation.hours.viewmodel.HoursViewModel
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.TrackMyHoursTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoursForm(
    hourId: Int? = null,
    viewModel: HoursViewModel = hiltViewModel(),
    onClose: () -> Unit
) {
    val loaded by viewModel.getHour(hourId).collectAsState(initial = null)

    var date by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var interval by remember { mutableStateOf("") }
    var activity by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current

    LaunchedEffect(loaded?.id) {
        loaded?.let {
            date = it.date
            startTime = it.startDate
            endTime = it.endDate
            interval = it.intervalTime
            activity = it.activity
            notes = it.comments
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lançar Horas") },
                navigationIcon = {
                    IconButton(onClick = onClose) {
                        Icon(Icons.Filled.Close, contentDescription = "Fechar formulário")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(16.dp))

            Text(
                text = "Data",
                style = MaterialTheme.typography.labelMedium,
                fontSize = 15.sp
            )

            OutlinedTextField(
                value = date,
                onValueChange = { date = it },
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

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Entrada",
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 15.sp
                    )
                    OutlinedTextField(
                        value = startTime,
                        onValueChange = { startTime = it },
                        placeholder = { Text("09:00") },
                        trailingIcon = {
                            Icon(
                                painter = painterResource(id = R.drawable.schedule),
                                contentDescription = null
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                }
                Spacer(Modifier.width(10.dp))

                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = "Saída",
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 15.sp
                    )
                    OutlinedTextField(
                        value = endTime,
                        onValueChange = { endTime = it },
                        placeholder = { Text("18:00") },
                        trailingIcon = {
                            Icon(
                                painter = painterResource(id = R.drawable.schedule),
                                contentDescription = null
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Almoço (horas)",
                style = MaterialTheme.typography.labelMedium,
                fontSize = 15.sp
            )

            OutlinedTextField(
                value = interval,
                onValueChange = { interval = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Atividade",
                style = MaterialTheme.typography.labelMedium,
                fontSize = 15.sp
            )

            OutlinedTextField(
                value = activity,
                onValueChange = { activity = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Nome da Atividade") },
                singleLine = true
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Observações",
                style = MaterialTheme.typography.labelMedium,
                fontSize = 15.sp
            )

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                placeholder = { Text("Opcional") }
            )

            if (showError != null) {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = showError!!,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    if (date.isBlank() || startTime.isBlank() || endTime.isBlank() || activity.isBlank()) {
                        showError = "Preencha os dados corretamente"
                        return@Button
                    }

                    val dto = LaunchedHoursDto(
                        id = hourId ?: 0,
                        day = loaded?.day ?: "segunda-feira",
                        date = date,
                        startDate = startTime,
                        endDate = endTime,
                        intervalTime = interval,
                        activity = activity,
                        comments = notes
                    )

                    viewModel.upsertHour(dto)
                    onClose()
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
        }
    }
}

@Composable
@PreviewLightDark
fun HoursFormPreview() {
    TrackMyHoursTheme {
        HoursForm(1, onClose = {})
    }
}