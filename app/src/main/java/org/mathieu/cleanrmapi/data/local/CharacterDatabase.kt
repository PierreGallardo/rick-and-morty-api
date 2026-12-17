package org.mathieu.cleanrmapi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import org.mathieu.cleanrmapi.data.local.objects.CharacterEntity
import org.mathieu.cleanrmapi.data.local.objects.LocationEntity

/**
 * Room database of the application: it stores the characters and the locations.
 *
 * Provided by the Koin `dataModule` through `Room.databaseBuilder`. There is no migration:
 * when the version changes, the database is deleted and filled again from the API.
 */
@Database(entities = [CharacterEntity::class, LocationEntity::class], version = 2, exportSchema = false)
abstract class CharacterDatabase : RoomDatabase() {

    /** Access point to the character table. */
    abstract fun characterDao(): CharacterDao

    /** Access point to the location table. */
    abstract fun locationDao(): LocationDao

    companion object {
        /** Persisted table name (carried over verbatim from the proven Room wiring). */
        const val CHARACTER_TABLE = "character_table"

        /** Name of the table of the locations. */
        const val LOCATION_TABLE = "location_table"
    }

}
