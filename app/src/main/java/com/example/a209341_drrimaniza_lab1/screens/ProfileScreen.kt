package com.example.a209341_drrimaniza_lab1.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import com.example.a209341_drrimaniza_lab1.PlantViewModel
import com.example.a209341_drrimaniza_lab1.R

@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: PlantViewModel
) {

    var name by remember {
        mutableStateOf(viewModel.userName)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile",
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(100.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (viewModel.userName.isEmpty())
                "Guest"
            else
                viewModel.userName,

            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "nureen@gmail.com",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },

            label = {
                Text("Enter your name")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                viewModel.updateUserName(name)
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                ProfileItem("My Plants") {
                    navController.navigate("myPlants")
                }

                ProfileItem("My Activity") {
                    navController.navigate("myActivity")
                }

                ProfileItem("Settings") {}

                ProfileItem("Logout") {
                    navController.popBackStack("home", false)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}

@Composable
fun ProfileItem(
    title: String,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(12.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        val icon = when (title) {

            "My Plants" -> Icons.Filled.Eco

            "My Activity" -> Icons.Filled.History

            "Settings" -> Icons.Filled.Settings

            "Logout" -> Icons.Filled.Close

            else -> Icons.Filled.Person
        }

        Icon(
            imageVector = icon,
            contentDescription = title
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(text = title)
    }
}