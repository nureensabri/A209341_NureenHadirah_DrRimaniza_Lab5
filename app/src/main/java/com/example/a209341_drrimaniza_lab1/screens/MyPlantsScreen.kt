package com.example.a209341_drrimaniza_lab1.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.a209341_drrimaniza_lab1.Plant
import com.example.a209341_drrimaniza_lab1.PlantViewModel
import com.example.a209341_drrimaniza_lab1.R

@Composable
fun MyPlantsScreen(
    navController: NavController,
    viewModel: PlantViewModel
) {

    val context = LocalContext.current

    var plantName by rememberSaveable {
        mutableStateOf("")
    }

    var selectedImageUriString by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    val selectedImageUri = selectedImageUriString?.let {
        Uri.parse(it)
    }

    var showSuccess by remember {
        mutableStateOf(false)
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->

        uri?.let {
            context.contentResolver.takePersistableUriPermission(
                it,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )

            selectedImageUriString = it.toString()
        }
    }

    var plantList by remember {
        mutableStateOf(
            listOf(
                Pair("Swiss Cheese Plant", R.drawable.flower8),
                Pair("Snake", R.drawable.flower7),
                Pair("Lily", R.drawable.flower),
                Pair("Rose", R.drawable.flower9)
            )
        )
    }

    val plants by viewModel.myPlants.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAF7))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "My Plants",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE8F5E9)
            ),
            shape = RoundedCornerShape(24.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = "Your Garden",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )

                    Text(
                        text = "${plants.size} Plants Added Today"
                    )
                }

                Text(
                    text = "🌿",
                    fontSize = 42.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Add Plant Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Add New Plant",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = plantName,
                    onValueChange = {
                        plantName = it
                    },
                    label = {
                        Text("Plant Name")
                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        launcher.launch(arrayOf("image/*"))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Choose Plant Image")
                }

                selectedImageUri?.let { uri ->

                    Spacer(modifier = Modifier.height(14.dp))

                    AsyncImage(
                        model = uri,
                        contentDescription = "Selected Image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(18.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {

                        if (plantName.isNotEmpty()) {

                            viewModel.addPlant(
                                Plant(
                                    name = plantName,
                                    scientificName = plantName,
                                    description = "My Plant",
                                    imageUri = selectedImageUriString ?: ""
                                )
                            )

                            plantName = ""
                            selectedImageUriString = null
                            showSuccess = true

                            navController.navigate("success")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Add Plant")
                }
            }
        }

        if (showSuccess) {

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Plant added successfully 🌱",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Recently Added Plants",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (plants.isEmpty()) {

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Text(
                    text = "No plants added yet",
                    color = Color.Gray
                )
            }
        }

        plants.chunked(2).forEach { rowPlants ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                rowPlants.forEach { plant ->

                    var expanded by remember {
                        mutableStateOf(false)
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            AsyncImage(
                                model = plant.imageUri,
                                contentDescription = plant.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .height(190.dp)
                                    .fillMaxWidth()
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 20.dp,
                                            topEnd = 20.dp
                                        )
                                    )
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = plant.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp
                            )

                            Text(
                                text = plant.scientificName,
                                color = Color.Gray,
                                fontSize = 13.sp
                            )

                            TextButton(
                                onClick = {
                                    expanded = !expanded
                                }
                            ) {
                                Text(
                                    if (expanded)
                                        "Hide"
                                    else
                                        "Options"
                                )
                            }

                            if (expanded) {

                                Button(
                                    onClick = {
                                        viewModel.deletePlant(plant)
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.Red
                                    ),
                                    modifier = Modifier
                                        .padding(bottom = 12.dp)
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }

                if (rowPlants.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "My Plants",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        plantList.chunked(2).forEach { rowPlants ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                rowPlants.forEach { (name, image) ->

                    var expanded by remember {
                        mutableStateOf(false)
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Image(
                                painter = painterResource(id = image),
                                contentDescription = name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .height(190.dp)
                                    .fillMaxWidth()
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 20.dp,
                                            topEnd = 20.dp
                                        )
                                    )
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = name,
                                fontWeight = FontWeight.Bold
                            )

                            TextButton(
                                onClick = {
                                    expanded = !expanded
                                }
                            ) {
                                Text(
                                    if (expanded)
                                        "Hide"
                                    else
                                        "Options"
                                )
                            }

                            if (expanded) {

                                Button(
                                    onClick = {
                                        plantList = plantList.filter {
                                            it.first != name
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.Red
                                    ),
                                    modifier = Modifier
                                        .padding(bottom = 12.dp)
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Back")
        }
    }
}
