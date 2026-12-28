package com.northfield.menuatlas.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "allergen_profiles")
data class AllergenProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val isActive: Boolean,
    val activeAllergensCsv: String,
    val customTriggersCsv: String,
    val targetLanguageCode: String,
    val updatedAtEpochMs: Long,
)

@Entity(tableName = "saved_menu_scans")
data class SavedMenuScanEntity(
    @PrimaryKey val id: String,
    val restaurantName: String,
    val rawMenuText: String,
    val analyzedDishesJson: String,
    val highestRisk: String,
    val usedAiDecoder: Boolean,
    val createdAtEpochMs: Long,
)

@Entity(tableName = "dish_journal")
data class DishJournalEntity(
    @PrimaryKey val id: String,
    val dishName: String,
    val restaurantName: String,
    val safetyVerdict: String,
    val notes: String,
    val createdAtEpochMs: Long,
)

@Dao
interface AllergenProfileDao {
    @Query("SELECT * FROM allergen_profiles ORDER BY isActive DESC, updatedAtEpochMs DESC")
    fun observeAll(): Flow<List<AllergenProfileEntity>>

    @Query("SELECT * FROM allergen_profiles ORDER BY isActive DESC, updatedAtEpochMs DESC")
    suspend fun getAllOnce(): List<AllergenProfileEntity>

    @Upsert
    suspend fun upsert(profile: AllergenProfileEntity)

    @Upsert
    suspend fun upsertAll(profiles: List<AllergenProfileEntity>)

    @Query("DELETE FROM allergen_profiles WHERE id = :profileId")
    suspend fun deleteById(profileId: String)
}

@Dao
interface SavedMenuScanDao {
    @Query("SELECT * FROM saved_menu_scans ORDER BY createdAtEpochMs DESC LIMIT 50")
    fun observeRecent(): Flow<List<SavedMenuScanEntity>>

    @Query("SELECT * FROM saved_menu_scans ORDER BY createdAtEpochMs DESC LIMIT 50")
    suspend fun getAllOnce(): List<SavedMenuScanEntity>

    @Upsert
    suspend fun upsert(scan: SavedMenuScanEntity)
}

@Dao
interface DishJournalDao {
    @Query("SELECT * FROM dish_journal ORDER BY createdAtEpochMs DESC LIMIT 100")
    fun observeAll(): Flow<List<DishJournalEntity>>

    @Query("SELECT * FROM dish_journal ORDER BY createdAtEpochMs DESC LIMIT 100")
    suspend fun getAllOnce(): List<DishJournalEntity>

    @Upsert
    suspend fun upsert(entry: DishJournalEntity)

    @Query("DELETE FROM dish_journal WHERE id = :entryId")
    suspend fun deleteById(entryId: String)
}

@Database(
    entities = [
        AllergenProfileEntity::class,
        SavedMenuScanEntity::class,
        DishJournalEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class MenuAtlasDatabase : RoomDatabase() {
    abstract fun profileDao(): AllergenProfileDao
    abstract fun menuScanDao(): SavedMenuScanDao
    abstract fun dishJournalDao(): DishJournalDao
}
