package com.trackmyhours.presentation.config

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.trackmyhours.R
import com.trackmyhours.presentation.theme.Blue40
import com.trackmyhours.presentation.theme.Blue80
import com.trackmyhours.presentation.theme.TrackMyHoursTheme
import com.trackmyhours.presentation.theme.WorkDay
import com.trackmyhours.presentation.theme.WorkDaysSelector

@Composable
fun Configuration() {
    var date by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var interval by remember { mutableStateOf("") }
    var activity by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current
    var dailyHoursText by rememberSaveable { mutableStateOf("8") } // campo "Horas diárias"
    var selectedDays by rememberSaveable {
        mutableStateOf(
            setOf(WorkDay.SEG, WorkDay.TER, WorkDay.QUA, WorkDay.QUI, WorkDay.SEX)
        )
    }

    val dailyHours = dailyHoursText.toFloatOrNull() ?: 0f
    val weeklyHours = dailyHours * selectedDays.size
    val monthlyHoursApprox = weeklyHours * (52f / 12f) // ~4.33 semanas/mês
    var monthlyBalanceText by rememberSaveable { mutableStateOf("8000") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
            .imePadding()
    ) {
        Text(
            text = "Configurações",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = "Ajuste sua jornada de trabalho",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )
        OutlinedCard(Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(35.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Blue80),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.schedule),
                            contentDescription = null,
                            tint = Blue40,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = "Jornada de Trabalho",
                        modifier = Modifier.padding(start = 12.dp),
                        fontSize = 18.sp
                    )
                }
                Column {
                    Text(
                        text = "Horas Diárias",
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 15.sp
                    )

                    OutlinedTextField(
                        value = dailyHoursText,
                        onValueChange = { dailyHoursText = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "Quantidade de horas normais por dia",
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Saldo Mensal (R$)",
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 15.sp
                    )

                    OutlinedTextField(
                        value = monthlyBalanceText,
                        onValueChange = { monthlyBalanceText = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "Usado para cálculo de hora extra",
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Dias de Trabalho",
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 15.sp
                    )

                    WorkDaysSelector(
                        selected = selectedDays,
                        onToggle = { day ->
                            selectedDays =
                                if (day in selectedDays) selectedDays - day
                                else selectedDays + day
                        }
                    )

                    Spacer(Modifier.height(16.dp))

                    Surface(
                        shape = MaterialTheme.shapes.large,
                        tonalElevation = 2.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Horas Semanais", style = MaterialTheme.typography.labelMedium)
                            Text("${weeklyHours}h", style = MaterialTheme.typography.headlineSmall)

                            Spacer(Modifier.height(15.dp))

                            Text(
                                "Horas Mensais (aprox.)",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Text(
                                "${(monthlyHoursApprox * 10).toInt() / 10f}h",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }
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
                    Text("SALVAR")
                }
            }
        }
    }
}

@Composable
@PreviewLightDark
fun ConfigurationPreview() {
    TrackMyHoursTheme {
        Configuration()
    }
}