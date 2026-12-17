package org.mathieu.cleanrmapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.mathieu.cleanrmapi.data.local.objects.LocationEntity

/** Access to the locations saved in Room. */
@Dao
interface LocationDao {

    /** Returns the saved location with this ID, or null if it is not saved. */
    @Query("select * from ${CharacterDatabase.LOCATION_TABLE} where id = :id")
    suspend fun getLocation(id: Int): LocationEntity?

    /** Saves a location, replaces it if it already exists. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(location: LocationEntity)
}
