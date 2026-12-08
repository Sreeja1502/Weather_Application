
package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController


data class BottomNavitems(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)


@Composable
fun BottomNavigationBar(
    navController: NavController
) {

    // Navigation destinations already present in your application.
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

    // Observe the currently active navigation destination.
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    // Rounded translucent container surrounding the navigation items.
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp),

        shape = RoundedCornerShape(30.dp),

        color = Color.White.copy(alpha = 0.20f),

        border = BorderStroke(
            width = 1.dp,
            color = Color.White.copy(alpha = 0.35f)
        ),

        shadowElevation = 8.dp
    ) {

        NavigationBar(

            modifier = Modifier.height(64.dp),

            containerColor = Color.Transparent,

            tonalElevation = 0.dp

        ) {

            items.forEach { item ->

                val selected = currentRoute == item.route

                NavigationBarItem(

                    selected = selected,

                    onClick = {

                        // Avoid creating duplicate copies of the same screen.
                        navController.navigate(item.route) {

                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }

                            launchSingleTop = true

                            restoreState = true
                        }
                    },

                    icon = {

                        Icon(
                            imageVector = if (selected) {
                                item.selectedIcon
                            } else {
                                item.unselectedIcon
                            },

                            contentDescription = item.route
                        )
                    },

                    // Reference design uses icons without text labels.
                    label = null,

                    alwaysShowLabel = false,

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = Color.White,

                        unselectedIconColor = Color.White.copy(alpha = 0.75f),

                        indicatorColor = Color.White.copy(alpha = 0.20f)

                    )
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun BottomNavigationBarPreview(){
    BottomNavigationBar(rememberNavController())
}
