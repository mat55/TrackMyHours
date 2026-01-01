package com.trackmyhours.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.trackmyhours.presentation.config.Configuration
import com.trackmyhours.presentation.dashboards.DashboardScreen
import com.trackmyhours.presentation.hours.HoursScreen
import com.trackmyhours.presentation.hours.HoursForm
import com.trackmyhours.presentation.notes.NotesScreen
import com.trackmyhours.presentation.theme.DraggableFab
import com.trackmyhours.presentation.theme.FabMenu
import com.trackmyhours.presentation.theme.TrackMyHoursTheme
import com.trackmyhours.utils.enums.AppDestinations
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrackMyHoursTheme {
                TrackMyHoursApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun TrackMyHoursApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.DASHBOARD) }
    var isHoursFormVisible by rememberSaveable { mutableStateOf(false) }
    var editingHourId by rememberSaveable { mutableStateOf<Int?>(null) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = {
                        Text(
                            text = it.label,
                            fontSize = 10.sp
                        )
                    },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        },
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 5.dp)
                .padding(top = 35.dp)
        ) {
            when (currentDestination) {
                AppDestinations.DASHBOARD -> DashboardScreen()
                AppDestinations.HORAS -> HoursScreen {
                    editingHourId = it.id
                    isHoursFormVisible = true
                }

                AppDestinations.NOTAS -> NotesScreen()
                AppDestinations.CONFIG -> Configuration()
                else -> Unit
            }
            DraggableFab(modifier = Modifier.matchParentSize()) {
                FabMenu(
                    onAddHours = { editingHourId = null; isHoursFormVisible = true },
                    onAddAbsence = { currentDestination = AppDestinations.AUSENCIAS },
                    onAddNote = { currentDestination = AppDestinations.NOTAS }
                )
            }

            if (isHoursFormVisible) HoursForm(editingHourId) {
                isHoursFormVisible = false
                editingHourId = null
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TrackMyHoursTheme {
        DashboardScreen()
    }
}