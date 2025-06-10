package com.crombie.opthicare.presentation.utils

import androidx.navigation.NavController

fun <T: Any> NavController.navigateUpTo(route: T) {
    val currentRoute = this.currentBackStackEntry?.destination?.id
    this.navigate(route) {
        popUpTo(currentRoute ?: graph.startDestinationId) {
            inclusive = true
        }
        launchSingleTop = true
    }
}