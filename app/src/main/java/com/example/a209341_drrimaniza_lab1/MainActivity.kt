package com.example.a209341_drrimaniza_lab1
import com.example.a209341_drrimaniza_lab1.screens.MainScreen
import com.example.a209341_drrimaniza_lab1.screens.DetailScreen
import com.example.a209341_drrimaniza_lab1.screens.MyPlantsScreen
import com.example.a209341_drrimaniza_lab1.screens.ProfileScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.a209341_drrimaniza_lab1.screens.SuccessScreen
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Insights
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.filled.Person
import com.example.a209341_drrimaniza_lab1.screens.MyActivityScreen
import com.example.a209341_drrimaniza_lab1.screens.WaterCalculatorScreen
import com.example.a209341_drrimaniza_lab1.screens.WaterResultScreen


import com.example.a209341_drrimaniza_lab1.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {

                val navController = rememberNavController()
                val viewModel: PlantViewModel = viewModel()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomNavBar(navController) },
                    floatingActionButton = { CameraButton() },
                    floatingActionButtonPosition = FabPosition.Center
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("home") {
                            MainScreen(navController, viewModel)
                        }

                        composable("details") {
                            DetailScreen(navController, viewModel)
                        }

                        composable("profile") {
                            ProfileScreen(navController, viewModel)
                        }

                        composable("myPlants") {
                            MyPlantsScreen(navController, viewModel)
                        }

                        // TAMBAH NI
                        composable("myActivity") {
                            MyActivityScreen(navController, viewModel)
                        }

                        composable("success") {
                            SuccessScreen(navController)
                        }
                        composable("diagnose") {
                            WaterCalculatorScreen(navController, viewModel)
                        }
                        composable("water") {
                            WaterCalculatorScreen(navController, viewModel)
                        }

                        composable("water_result") {
                            WaterResultScreen(navController, viewModel)
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun CameraButton() {
    FloatingActionButton(
        onClick = { },
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier
            .size(75.dp)
            .offset(y = (83).dp)
            .clip(RoundedCornerShape(100.dp))

    ) {
        Icon(
            imageVector = Icons.Filled.CameraAlt,
            contentDescription = "Camera",
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.size(35.dp)
        )
    }
}


@Composable
fun BottomNavBar(navController: NavController) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("home") {
                    popUpTo("home")
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = "Home"
                )
            },
            label = { Text("For You") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                indicatorColor = MaterialTheme.colorScheme.surfaceVariant
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("diagnose") {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Insights,
                    contentDescription = "Diagnose"
                )
            },
            label = { Text("Diagnose") },

            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                indicatorColor = MaterialTheme.colorScheme.surfaceVariant
            )
        )

        Spacer(modifier = Modifier.weight(1f))

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("myPlants")
            },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = "Plants"
                )
            },
            label = { Text("My Plants") },

            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                indicatorColor = MaterialTheme.colorScheme.surfaceVariant
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("profile")
            },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Profile"
                )
            },
            label = { Text("Profile") },

            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                indicatorColor = MaterialTheme.colorScheme.surfaceVariant
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    AppTheme {
        val navController = rememberNavController()
        val viewModel: PlantViewModel = viewModel()
        MainScreen(navController, viewModel)
    }
}
@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    showSystemUi = true
)
@Composable
fun MainScreenDarkPreview() {
    AppTheme {
        val navController = rememberNavController()
        val viewModel: PlantViewModel = viewModel()
        MainScreen(navController, viewModel)
    }
}


