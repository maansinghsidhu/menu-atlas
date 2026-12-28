package com.northfield.menuatlas

import android.app.Application
import androidx.room.Room
import com.northfield.menuatlas.data.ai.MenuAiDecoderService
import com.northfield.menuatlas.data.billing.PlayBillingRepository
import com.northfield.menuatlas.data.local.MenuAtlasDatabase
import com.northfield.menuatlas.data.local.UserPreferencesRepository
import com.northfield.menuatlas.data.local.menuAtlasDataStore
import com.northfield.menuatlas.data.ocr.MultiScriptMenuOcrService
import com.northfield.menuatlas.data.sync.CloudSyncRepository

class MenuAtlasContainer(application: Application) {
    val database: MenuAtlasDatabase by lazy {
        Room.databaseBuilder(
            application,
            MenuAtlasDatabase::class.java,
            "menuatlas.db",
        ).build()
    }

    val preferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(application.menuAtlasDataStore)
    }

    val billingRepository: PlayBillingRepository by lazy {
        PlayBillingRepository(application)
    }

    val ocrService: MultiScriptMenuOcrService by lazy {
        MultiScriptMenuOcrService()
    }

    val aiDecoderService: MenuAiDecoderService by lazy {
        MenuAiDecoderService(application)
    }

    val cloudSyncRepository: CloudSyncRepository by lazy {
        CloudSyncRepository(application)
    }
}

class MenuAtlasApp : Application() {
    val container: MenuAtlasContainer by lazy {
        MenuAtlasContainer(this)
    }
}
