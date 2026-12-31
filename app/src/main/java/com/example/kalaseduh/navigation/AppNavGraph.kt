package com.example.kalaseduh.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kalaseduh.screens.HomeScreen
import com.example.kalaseduh.screens.order.OrderScreen
import com.example.kalaseduh.screens.orderdetail.OrderDetailScreen
import com.example.kalaseduh.screens.reservation.ReservationScreen
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.viewmodel.CartViewModel

@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = listOf(
        BottomNavItem.Home.route,
        BottomNavItem.Order.route,
        BottomNavItem.Reservation.route
    )
    val showBottomBar = currentRoute in bottomBarRoutes

    val cartViewModel: CartViewModel = viewModel()

    Scaffold(
        bottomBar = {
            if (showBottomBar) BottomBarNavigation(navController)
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            NavHost(
                navController,
                startDestination = "home",
                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(300)
                    )
                },
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { fullWidth -> -fullWidth },
                        animationSpec = tween(300)
                    )
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> -fullWidth },
                        animationSpec = tween(300)
                    )
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(300)
                    )
                }
            ) {
                composable("home") {
                    HomeScreen(
                        navController,
                        cartViewModel
                    )
                }
                composable("reservation") {
                    ReservationScreen()
                }
                composable("order") {
                    OrderScreen()
                }
                composable("product/{productId}") { backStackEntry ->
                    val productId = backStackEntry.arguments
                        ?.getString("productId")
                        ?.toIntOrNull() ?: return@composable

                    OrderDetailScreen(
                        navController,
                        productId,
                        cartViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun BottomBarNavigation(navController: NavController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Reservation,
        BottomNavItem.Order,
    )
    Column {
        HorizontalDivider(
            thickness = 1.dp,
            color = OutlineVariantLight
        )
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 6.dp,
        ) {
            val currentRoute =
                navController.currentBackStackEntryAsState().value?.destination?.route

            items.forEach { item ->
                val selected = currentRoute == item.route

                NavigationBarItem(
                    selected = selected,
                    onClick = {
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
                            imageVector = if (selected) item.activeIcon else item.inactiveIcon,
                            contentDescription = "navigation-icon",
                            tint = if (selected) PrimaryLight else OnSurfaceVariantLight
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent
                    ),
                    label = {
                        Text(
                            item.label,
                            color = if (selected) PrimaryLight else OnSurfaceVariantLight
                        )
                    }
                )
            }
        }
    }
}