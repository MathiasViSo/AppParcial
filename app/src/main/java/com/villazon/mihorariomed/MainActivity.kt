package com.villazon.mihorariomed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.villazon.mihorariomed.model.Schedule
import com.villazon.mihorariomed.viewmodel.ScheduleViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ScheduleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ScheduleScreen(viewModel)
            }
        }
    }
}

@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel) {
    val schedules by viewModel.schedules.observeAsState(listOf())
    var nombre by remember { mutableStateOf("") }
    var dosis by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var frecuencia by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }
    var activo by remember { mutableStateOf(true) }
    var editId by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) { viewModel.loadSchedules() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Horarios", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TextField(nombre, { nombre = it }, label = { Text("Nombre") })
            TextField(dosis, { dosis = it }, label = { Text("Dosis") })
            TextField(hora, { hora = it }, label = { Text("Hora (HH:mm)") })
            TextField(frecuencia, { frecuencia = it }, label = { Text("Frecuencia") })
            TextField(notas, { notas = it }, label = { Text("Notas") })
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Activo")
                Switch(checked = activo, onCheckedChange = { activo = it })
            }
            Button(onClick = {
                val schedule = Schedule(
                    id = editId ?: 0,
                    nombre = nombre,
                    dosis = dosis,
                    hora = hora,
                    frecuencia = frecuencia,
                    notas = notas,
                    activo = activo
                )
                if (editId == null) viewModel.createSchedule(schedule)
                else viewModel.updateSchedule(editId!!, schedule)
                // limpiar
                nombre = ""; dosis = ""; hora = ""; frecuencia = ""; notas = ""; activo = true; editId = null
            }) { Text(if (editId == null) "Agregar" else "Actualizar") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(schedules) { schedule ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("${schedule.nombre} (${schedule.hora})")
                            Text("${schedule.dosis}, ${schedule.frecuencia}")
                            Text("Notas: ${schedule.notas ?: "-"}")
                            Text("Activo: ${if (schedule.activo) "Sí" else "No"}")
                        }
                        Column {
                            Button(onClick = {
                                nombre = schedule.nombre
                                dosis = schedule.dosis
                                hora = schedule.hora
                                frecuencia = schedule.frecuencia
                                notas = schedule.notas ?: ""
                                activo = schedule.activo
                                editId = schedule.id
                            }) { Text("Editar") }
                            Spacer(modifier = Modifier.height(4.dp))
                            Button(onClick = { viewModel.deleteSchedule(schedule.id) }) { Text("Eliminar") }
                        }
                    }
                }
            }
        }
    }
}
