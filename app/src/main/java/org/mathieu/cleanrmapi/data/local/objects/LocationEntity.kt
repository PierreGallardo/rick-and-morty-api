package org.mathieu.cleanrmapi.data.local.objects

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.mathieu.cleanrmapi.data.extensions.extractIdOrNull
import org.mathieu.cleanrmapi.data.local.CharacterDatabase
import org.mathieu.cleanrmapi.data.remote.responses.LocationResponse
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.models.location.Location
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview

/**
 * Location saved in Room.
 *
 * @property id The unique identifier of the location (primary key).
 * @property name The name of the location.
 * @property type The type of the location.
 * @property dimension The dimension where the location is.
 * @property residents The IDs of the residents separated by commas, ex: "38,45,71".
 */
@Entity(tableName = CharacterDatabase.LOCATION_TABLE)
class LocationEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residents: String
)

/** Maps the API [LocationResponse] to the [LocationEntity] saved in Room. */
internal fun LocationResponse.toEntity() = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residents = residents.mapNotNull { it.extractIdOrNull() }.joinToString(",")
)

/** Maps the [LocationEntity] saved in Room to the domain [LocationPreview]. */
internal fun LocationEntity.toPreview() = LocationPreview(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)

/**
 * Maps the persisted [LocationEntity] to the domain [Location].
 *
 * @param residents The previews of the residents, loaded by the repository.
 */
internal fun LocationEntity.toModel(residents: List<CharacterPreview>) = Location(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residents = residents
)
