package org.mathieu.cleanrmapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.mathieu.cleanrmapi.data.local.objects.CharacterEntity
import org.mathieu.cleanrmapi.data.local.objects.LocationEntity

@Dao
interface LocationDao {

    @Query("select * from ${CharacterDatabase.LOCATION_TABLE} where id = :id")
    suspend fun getLocation(id: Int): LocationEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(location : LocationEntity)
}