package com.example.a209341_drrimaniza_lab1.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import com.example.a209341_drrimaniza_lab1.Plant
import com.example.a209341_drrimaniza_lab1.PlantViewModel
import com.example.a209341_drrimaniza_lab1.R

@Composable
fun MainScreen(
    navController: NavController,
    viewModel: PlantViewModel,
    modifier: Modifier = Modifier
) {

    var userInput by rememberSaveable {
        mutableStateOf("")
    }

    var searchTriggered by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Malaysia",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            fontFamily = FontFamily.SansSerif
        )

        if (viewModel.userName.isNotEmpty()) {

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Welcome, ${viewModel.userName.ifEmpty { "Guest" }}!",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = userInput,
            onValueChange = {
                userInput = it
                searchTriggered = it.isNotEmpty()
            },

            placeholder = {
                Text("Search plants")
            },

            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Search
            ),

            keyboardActions = KeyboardActions(
                onSearch = {
                    searchTriggered = true
                },
                onDone = {
                    searchTriggered = true
                }
            ),

            trailingIcon = {

                if (userInput.isNotEmpty()) {

                    IconButton(
                        onClick = {
                            userInput = ""
                            searchTriggered = false
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear"
                        )
                    }

                } else {

                    IconButton(
                        onClick = {
                            searchTriggered = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search"
                        )
                    }
                }
            },

            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color(0xFFE0E0E0),
                unfocusedContainerColor = Color(0xFFE0E0E0),

                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,

                cursorColor = MaterialTheme.colorScheme.primary,

                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
        )


        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "Daily Plant Care",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Text(
                        text = "${viewModel.streak} Days Streak 🔥"
                    )
                }

                Button(
                    onClick = {
                        viewModel.checkInToday()
                    },
                    enabled = !viewModel.hasCheckedInToday
                ) {
                    Text(
                        if (viewModel.hasCheckedInToday)
                            "Checked In ✓"
                        else
                            "Check In"
                    )
                }
            }
        }

        if (searchTriggered) {

            val results = when (userInput.lowercase()) {

                "lily" -> listOf(
                    listOf(
                        "Lily",
                        "Lilium",
                        "Lilies (Lilium) are tall, perennial flowering plants known for their large and fragrant blooms.",
                        R.drawable.flower.toString()
                    )
                )

                "tulip" -> listOf(
                    listOf(
                        "Tulip",
                        "Tulipa",
                        "Tulips are spring-blooming flowers famous for their bright colours and cup-shaped petals.",
                        R.drawable.flower2.toString()
                    )
                )

                else -> emptyList()
            }

            if (results.isEmpty()) {

                Text(
                    text = "No result",
                    fontSize = 18.sp,
                    color = Color.Gray
                )

            } else {

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    results.forEach { item ->

                        val name = item[0]
                        val subtitle = item[1]
                        val description = item[2]
                        val image = item[3].toInt()

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {

                                    val plant = Plant(
                                        id = 0,
                                        name = name,
                                        scientificName = subtitle,
                                        description = description,
                                        imageUri = "",
                                        imageRes = image
                                    )

                                    viewModel.selectPlant(plant)
                                    navController.navigate("details")
                                },

                            shape = RoundedCornerShape(12.dp)
                        ) {

                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Image(
                                    painter = painterResource(id = image),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(70.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {

                                    Text(
                                        text = name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )

                                    Text(
                                        text = subtitle,
                                        color = Color.Gray,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(16.dp))

        if (userInput.isEmpty()) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MenuItem(Icons.Filled.CameraAlt, "Identify")
                MenuItem(Icons.Filled.Insights, "Diagnose")
                MenuItem(Icons.Filled.Eco, "My Garden")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Trending in Malaysia",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                PlantCard(
                    name = "Lily",
                    imageRes = R.drawable.flower,
                    description = "Lilies (Lilium) are tall, perennial flowering plants known for their large and fragrant blooms.",
                    navController = navController,
                    viewModel = viewModel
                )

                PlantCard(
                    name = "Tulip",
                    imageRes = R.drawable.flower2,
                    description = "Tulips are spring-blooming flowers famous for their bright colours and cup-shaped petals.",
                    navController = navController,
                    viewModel = viewModel
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Plant Index in Malaysia",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(16.dp))


            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    IndexCard(
                        "Native Plants",
                        R.drawable.flower5
                    )

                    IndexCard(
                        "Toxic Plants",
                        R.drawable.flower4
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Absolute.Left
                ) {

                    IndexCard(
                        "Flowers",
                        R.drawable.flower6
                    )
                }
            }
        }
    }
}

@Composable
fun MenuItem(icon: ImageVector, title: String) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = icon,
            contentDescription = title,
            modifier = Modifier.size(50.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = title,
            fontSize = 18.sp
        )
    }
}

@Composable
fun PlantCard(
    name: String,
    imageRes: Int,
    description: String,
    navController: NavController,
    viewModel: PlantViewModel
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .width(180.dp)
            .clickable {

                val plant = Plant(
                    id = 0,
                    name = name,
                    scientificName = name,
                    description = description,
                    imageUri = "",
                    imageRes = imageRes
                )

                viewModel.selectPlant(plant)
                navController.navigate("details")
            }
            .padding(4.dp),

        shape = RoundedCornerShape(12.dp)
    ) {

        Column(
            modifier = Modifier
                .animateContentSize()
        ) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(150.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = name,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 19.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = {
                    expanded = !expanded
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    if (expanded) "Hide"
                    else "Details"
                )
            }

            if (expanded) {

                Text(
                    text = description,
                    modifier = Modifier.padding(8.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun IndexCard(title: String, imageRes: Int) {

    Column(
        modifier = Modifier
            .width(180.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFe0e5d1))
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "— Malaysia —")
        }

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(160.dp)
                .fillMaxWidth()
        )
    }
}
