package org.mathieu.cleanrmapi.domain.models.character


/**
 * Represents a character for a location
 * @property name The name of the character
 * @property id The id of the character
 * @property avatarUrl The avatar's url of the character
 */
data class CharacterPreview (
    val name: String,
    val id: Int,
    val avatarUrl: String

)
