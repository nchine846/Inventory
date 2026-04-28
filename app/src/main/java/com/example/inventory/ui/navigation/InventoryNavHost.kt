package com.example.inventory.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.*

@Composable
fun InventoryNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable(route = "home") {
            HomeScreen(
                navigateToItemEntry = { navController.navigate("item_entry") },
                navigateToItemUpdate = { navController.navigate("item_details/$it") }
            )
        }
        composable(route = "item_entry") {
            ItemEntryScreen(
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "item_details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemDetailsScreen(
                navigateToEditItem = { navController.navigate("item_edit/$it") },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "item_edit/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}