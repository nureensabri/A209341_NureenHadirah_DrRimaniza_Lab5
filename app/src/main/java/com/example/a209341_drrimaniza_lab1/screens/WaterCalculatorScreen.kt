package com.example.a209341_drrimaniza_lab1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a209341_drrimaniza_lab1.PlantViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaterCalculatorScreen(
    navController: NavController,
    viewModel: PlantViewModel
) {

    var placement by remember { mutableStateOf("") }
    var sunlight by remember { mutableStateOf("") }
    var diameter by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var state by remember { mutableStateOf("Selangor") }
    var expanded by remember { mutableStateOf(false) }

    val malaysiaStates = listOf(
        "Johor","Kedah","Kelantan","Melaka",
        "Negeri Sembilan","Pahang","Penang",
        "Perak","Perlis","Sabah","Sarawak",
        "Selangor","Terengganu","Kuala Lumpur",
        "Putrajaya","Labuan"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            "Water Calculator",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        // ================= SECTION CARD =================
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(Modifier.padding(16.dp)) {

                Text("Plant Placement", fontWeight = FontWeight.Bold)

                listOf(
                    "Indoors, near window",
                    "Indoors, far from window",
                    "Outdoors, potted",
                    "Outdoors, in ground"
                ).forEach {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = placement == it,
                            onClick = { placement = it }
                        )
                        Text(it)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {

                Text("Sunlight Level", fontWeight = FontWeight.Bold)

                listOf("Dark", "Full Shade", "Partial Sun", "Grow Lights").forEach {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = sunlight == it,
                            onClick = { sunlight = it }
                        )
                        Text(it)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {

            Column(Modifier.padding(16.dp)) {

                Text("Container Size", fontWeight = FontWeight.Bold)

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = diameter,
                    onValueChange = { diameter = it },
                    label = { Text("Diameter (cm)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (cm)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {

            Column(Modifier.padding(16.dp)) {

                Text("Location", fontWeight = FontWeight.Bold)

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = state,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Select State") },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        malaysiaStates.forEach {
                            DropdownMenuItem(
                                text = { Text(it) },
                                onClick = {
                                    state = it
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val d = diameter.toIntOrNull() ?: 10
                val h = height.toIntOrNull() ?: 10
                viewModel.calculateWater(
                    diameter = d,
                    height = h,
                    sunlight = sunlight,
                    placement = placement,
                    state = state
                )

                navController.navigate("water_result")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate")
        }
    }
}