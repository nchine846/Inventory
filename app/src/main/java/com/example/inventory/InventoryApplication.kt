package com.example.inventory

import android.app.Application
import com.example.inventory.data.InventoryDatabase
import com.example.inventory.data.ItemsRepository
import com.example.inventory.data.OfflineItemsRepository

class InventoryApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}

/**
 * Dependency Injection container
 */
interface AppContainer {
    val itemsRepository: ItemsRepository
}

class AppDataContainer(private val context: android.content.Context) : AppContainer {
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(InventoryDatabase.getDatabase(context).itemDao())
    }
}