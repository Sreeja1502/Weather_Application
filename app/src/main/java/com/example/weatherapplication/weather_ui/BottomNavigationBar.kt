package com.example.weatherapplication.weather_ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.wear.compose.navigation.currentBackStackEntryAsState


data class BottomNavitems(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)


@Composable
fun BottomNavigationBar(
    navController: NavController
){
    val items = listOf(
        BottomNavitems(
            Screen.Home.route,
            Icons.Filled.Home,
            Icons.Outlined.Home
        ),
        BottomNavitems(
            Screen.Search.route,
            Icons.Filled.Search,
            Icons.Outlined.Search
        ),
        BottomNavitems(
            Screen.Settings.route,
            Icons.Filled.Settings,
            Icons.Outlined.Settings
        ),
        BottomNavitems(
            Screen.Saved.route,
            Icons.Filled.AccountCircle,
            Icons.Outlined.AccountCircle
        )
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {

        items.forEach { item ->

            NavigationBarItem(

                selected = currentRoute==item.route,

                onClick = {
                    navController.navigate(item.route)
                },

                icon = {
                    Icon(
                        imageVector =
                        if(currentRoute==item.route) item.selectedIcon
                        else item.unselectedIcon,

                        contentDescription = null
                    )
                }
            )
        }
    }
/*
    var selecteditemindex by rememberSaveable{
        mutableStateOf(0)
    }

    Spacer(modifier= Modifier.height(20.dp))

    Surface (
        modifier= Modifier.fillMaxWidth(),
        color= MaterialTheme.colorScheme.background
    ){
        Scaffold(
            bottomBar = {
                NavigationBar {
                    itemslist.forEachIndexed { index, bottomNavitems ->
                        NavigationBarItem(
                            selected = selecteditemindex == index,  //???????????????????????????????
                            onClick = {
                                selecteditemindex = index
                            },
                            icon = {
                                Icon(
                                    imageVector =
                                        if (selecteditemindex == index)
                                            bottomNavitems.selectedIcon
                                        else bottomNavitems.unselectedIcon,
                                    contentDescription = null
                                )
                            }
                        )
                    }

                }
            }

        )

 */
}