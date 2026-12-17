package org.mathieu.cleanrmapi.data.local.objects

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.mathieu.cleanrmapi.data.extensions.extractIdOrNull
import org.mathieu.cleanrmapi.data.local.CharacterDatabase
import org.mathieu.cleanrmapi.data.remote.responses.CharacterResponse
import org.mathieu.cleanrmapi.data.repositories.tryOrNull
import org.mathieu.cleanrmapi.domain.models.character.Character
import org.mathieu.cleanrmapi.domain.models.character.CharacterGender
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.models.character.CharacterStatus
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview

/**
 * Room entity of a character stored in the local database.
 *
 * Every persisted field and field name is carried over verbatim from the former Realm
 * `CharacterObject` (same presence semantics: all fields are non-null exactly as the
 * Realm object declared them). This type never leaves the data layer — mapping to and
 * from the domain [Character] is done by [toModel] / [toEntity] below.
 *
 * @property id Unique identifier of the character (primary key).
 * @property name Name of the character.
 * @property status Current status of the character (e.g. 'Alive', 'Dead').
 * @property species Biological species of the character.
 * @property type The type or subspecies of the character.
 * @property gender Gender of the character (e.g. 'Female', 'Male').
 * @property originName The origin location name.
 * @property originId The origin location id.
 * @property locationName The current location name.
 * @property locationId The current location id.
 * @property image URL pointing to the character's avatar image.
 * @property created Timestamp indicating when the character entity was created in the database.
 */
@Entity(tableName = CharacterDatabase.CHARACTER_TABLE)
class CharacterEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val originName: String,
    val originId: Int,
    val locationName: String,
    val locationId: Int,
    val image: String,
    val created: String
)

/**
 * Maps the API [CharacterResponse] to the [CharacterEntity] saved in Room.
 *
 * The IDs of the origin and of the location are read at the end of their URL,
 * -1 when the URL is empty (unknown location).
 */
internal fun CharacterResponse.toEntity() = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    originName = origin.name,
    originId = origin.url.extractIdOrNull() ?: -1,
    locationName = location.name,
    locationId = location.url.extractIdOrNull() ?: -1,
    image = image,
    created = created
)

/**
 * Maps the persisted [CharacterEntity] to the domain [Character].
 *
 * The full [LocationPreview] is not stored in this entity, so it is passed in by the repository.
 *
 * @param location The character's location, or `null` when it is unknown.
 * @return The domain [Character].
 */
internal fun CharacterEntity.toModel(location: LocationPreview?) = Character(
    id = id,
    name = name,
    status = tryOrNull { CharacterStatus.valueOf(status) } ?: CharacterStatus.Unknown,
    species = species,
    type = type,
    gender = tryOrNull { CharacterGender.valueOf(gender) } ?: CharacterGender.Unknown,
    origin = originName to originId,
    location = location,
    avatarUrl = image
)

/** Maps the [CharacterEntity] saved in Room to the domain [CharacterPreview]. */
internal fun CharacterEntity.toPreview() = CharacterPreview(
    id = id,
    name = name,
    avatarUrl = image
)
