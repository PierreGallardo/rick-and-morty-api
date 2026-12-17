package org.mathieu.cleanrmapi.data.local.objects

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.mathieu.cleanrmapi.data.local.CharacterDatabase
import org.mathieu.cleanrmapi.data.remote.responses.LocationResponse
import org.mathieu.cleanrmapi.data.extensions.extractIdOrNull
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview

@Entity(tableName = CharacterDatabase.LOCATION_TABLE)
class LocationEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residents: String
)

internal fun LocationResponse.toEntity() = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residents = residents.mapNotNull { it.extractIdOrNull() }.joinToString(",")
)

internal fun LocationEntity.toPreview() = LocationPreview(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)

