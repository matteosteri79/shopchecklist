package com.matteosteri.shopchecklist.data.preset

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

object PresetIconMapper {

    fun getIcon(iconName: String?): ImageVector {
        return when (iconName) {
            "shopping_cart" -> Icons.Default.ShoppingCart
            "nutrition" -> Icons.Default.Eco
            "restaurant" -> Icons.Default.Restaurant
            "local_drink" -> Icons.Default.LocalDrink
            "bakery_dining" -> Icons.Default.BakeryDining
            "kitchen" -> Icons.Default.Kitchen
            "free_breakfast" -> Icons.Default.FreeBreakfast
            "ac_unit" -> Icons.Default.AcUnit
            "cleaning_services" -> Icons.Default.CleaningServices
            "soap" -> Icons.Default.Soap
            "home" -> Icons.Default.Home
            "work" -> Icons.Default.Work
            "backpack" -> Icons.Default.Backpack
            "description" -> Icons.Default.Description
            "devices" -> Icons.Default.Devices
            "checkroom" -> Icons.Default.Checkroom
            "medical_services" -> Icons.Default.MedicalServices
            "directions_car" -> Icons.Default.DirectionsCar
            "beach_access" -> Icons.Default.BeachAccess
            "wb_sunny" -> Icons.Default.WbSunny
            "pool" -> Icons.Default.Pool
            "sports" -> Icons.Default.Sports
            "terrain" -> Icons.Default.Terrain
            "hiking" -> Icons.Default.Hiking
            "camping" -> Icons.Default.Home
            "light" -> Icons.Default.Light
            "build" -> Icons.Default.Build
            "health_and_safety" -> Icons.Default.HealthAndSafety
            "luggage" -> Icons.Default.Luggage
            "navigation" -> Icons.Default.Navigation
            "warning" -> Icons.Default.Warning
            else -> Icons.AutoMirrored.Filled.List
        }
    }
}