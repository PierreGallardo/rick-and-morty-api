package org.mathieu.cleanrmapi.domain.models.character

/**
 * Short version of a character, used in the lists.
 *
 * @property name The name of the character.
 * @property id The unique identifier of the character.
 * @property avatarUrl The URL of the avatar of the character.
 */
data class CharacterPreview(
    val name: String,
    val id: Int,
    val avatarUrl: String
)
