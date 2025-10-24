package com.bhojon.jetpackstructures

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.bhojon.jetpackstructures.View.HomeScreen
import com.bhojon.jetpackstructures.View.LayoutWidgets
import com.bhojon.jetpackstructures.View.LoginScreen
import com.bhojon.jetpackstructures.View.NavigationStructure
import com.bhojon.jetpackstructures.ui.theme.JetpackStructuresTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackStructuresTheme {
                val navController = rememberNavController()
                AppNavHost(navController)
            }
        }
    }
}
@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "auth") {

        // ---------- AUTH GRAPH (login/signup) ----------
        navigation(startDestination = "login", route = "auth") {
            composable("login") { LoginScreen(navController) }
//            composable("signup") { SignupScreen(navController) }
        }

        // ---------- MAIN GRAPH (authenticated with drawer) ----------
        navigation(startDestination = "home", route = "main") {
            composable("home") {
                AuthenticatedDrawer(navController) { openDrawer ->
                    HomeScreen(navController, openDrawer)
                }
            }
            composable("layoutWidget") {
                AuthenticatedDrawer(navController) { openDrawer ->
                    LayoutWidgets(navController, openDrawer)
                }
            }
            composable("layoutNavigation") {
                AuthenticatedDrawer(navController) { openDrawer ->
                    NavigationStructure(navController, openDrawer)
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthenticatedDrawer(
    navController: NavController,
    content: @Composable (openDrawer: () -> Unit) -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val bottomItems = listOf("Home", "Widgets", "Navigation")
    var selectedTab by remember { mutableStateOf(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Navigation Drawer", modifier = Modifier.padding(16.dp))
                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() } }
                )
                NavigationDrawerItem(
                    label = { Text("Layout Widgets") },
                    selected = false,
                    onClick = {
                        navController.navigate("layoutWidget") { launchSingleTop = true }
                        scope.launch { drawerState.close() }
                    }
                )
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    onClick = {
                        navController.navigate("login") { popUpTo("auth") { inclusive = true } }
                        scope.launch { drawerState.close() }
                    }
                )
            }
        },
        content = {
            Box(modifier = Modifier.fillMaxSize()) {
                // show content with bottom bar manually
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.weight(1f)) {
                        when (selectedTab) {
                            0 -> content { scope.launch { drawerState.open() } } // Home
                            1 -> LayoutWidgets(navController, openDrawer = { scope.launch { drawerState.open() } })
                            2 -> NavigationStructure(navController, openDrawer = { scope.launch { drawerState.open() } })
                        }
                    }

                    NavigationBar {
                        bottomItems.forEachIndexed { index, item ->
                            NavigationBarItem(
                                icon = {
                                    when (index) {
                                        0 -> Icon(Icons.Default.Home, contentDescription = item)
                                        1 -> Icon(Icons.Default.List, contentDescription = item)
                                        2 -> Icon(Icons.Default.Build, contentDescription = item)
                                    }
                                },
                                label = { Text(item) },
                                selected = selectedTab == index,
                                onClick = { selectedTab = index }
                            )
                        }
                    }
                }
            }
        }
    )
}











