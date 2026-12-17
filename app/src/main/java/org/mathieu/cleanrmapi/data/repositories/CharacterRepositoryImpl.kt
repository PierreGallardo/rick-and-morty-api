package org.mathieu.cleanrmapi.data.repositories

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.mathieu.cleanrmapi.data.local.CharacterDao
import org.mathieu.cleanrmapi.data.local.LocationDao
import org.mathieu.cleanrmapi.data.local.objects.CharacterEntity
import org.mathieu.cleanrmapi.data.local.objects.toEntity
import org.mathieu.cleanrmapi.data.local.objects.toModel
import org.mathieu.cleanrmapi.data.local.objects.toPreview
import org.mathieu.cleanrmapi.data.remote.CharacterApi
import org.mathieu.cleanrmapi.data.remote.LocationApi
import org.mathieu.cleanrmapi.data.remote.responses.CharacterResponse
import org.mathieu.cleanrmapi.domain.models.character.Character
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview
import org.mathieu.cleanrmapi.domain.repositories.CharacterRepository

private const val CHARACTER_PREFS = "character_repository_preferences"
private val nextPage = intPreferencesKey("next_characters_page_to_load")

private val Context.dataStore by preferencesDataStore(
    name = CHARACTER_PREFS
)

/** [CharacterRepository] reading the characters from Room first, then from the API. */
internal class CharacterRepositoryImpl(
    private val context: Context,
    private val characterApi: CharacterApi,
    private val characterDao: CharacterDao,
    private val locationApi: LocationApi,
    private val locationDao: LocationDao
) : CharacterRepository {

    override suspend fun getCharacters(): Flow<List<CharacterPreview>> =
        characterDao
            .getCharacters()
            .mapElement(transform = CharacterEntity::toPreview)
            .also { if (it.first().isEmpty()) fetchNext() }

    /**
     * Fetches the next batch of characters and saves them to local storage.
     *
     * This function works as follows:
     * 1. Reads the next page number from the data store.
     * 2. If there's a valid next page (i.e., page is not -1), it fetches characters from the API for that page.
     * 3. Extracts the next page number from the API response and updates the data store with it.
     * 4. Transforms the fetched character data into their corresponding local entities.
     * 5. Saves the transformed entities to the local database.
     *
     * Note: If the `next` attribute from the API response is null or missing, the page number is set to -1, indicating there's no more data to fetch.
     */
    private suspend fun fetchNext() {

        val page = context.dataStore.data.map { prefs -> prefs[nextPage] }.first()

        if (page != -1) {

            val response = characterApi.getCharacters(page)

            val nextPageToLoad = response.info.next?.split("?page=")?.last()?.toInt() ?: -1

            context.dataStore.edit { prefs -> prefs[nextPage] = nextPageToLoad }

            val objects = response.results.map(transform = CharacterResponse::toEntity)

            characterDao.saveCharacters(objects)
        }

    }

    override suspend fun loadMore() = fetchNext()

    override suspend fun getCharacter(id: Int): Character {
        val entity = characterDao.getCharacter(id)
            ?: characterApi.getCharacter(id = id)?.toEntity()?.also { characterDao.insert(it) }
            ?: throw Exception("Character not found.")

        return entity.toModel(location = getLocationPreview(entity.locationId))
    }

    /**
     * Returns the preview of the location with the given ID.
     *
     * Reads it from the local storage first; if missing, fetches it from the API and saves it.
     *
     * @param locationId The location ID, or `-1` when the location is unknown.
     * @return The [LocationPreview], or `null` when the location is unknown or not found.
     */
    private suspend fun getLocationPreview(locationId: Int): LocationPreview? {
        //if a character don't have a location (ex: Antenna Rick) so there is -1 and not null because locationId is an integer.
        //so if locationId is -1, the function return null to doesn't fetch in Api ex : location/-1
        if (locationId == -1) return null
        val entity = locationDao.getLocation(locationId)
            ?: locationApi.getLocation(locationId)?.toEntity()?.also { locationDao.insert(it) }

        return entity?.toPreview()
    }
}

/** Runs [block] and returns its result, or null if it throws an exception. */
fun <T> tryOrNull(block: () -> T) = try {
    block()
} catch (_: Exception) {
    null
}

/** Applies [transform] to every element of the lists sent by this flow. */
inline fun <T, R> Flow<List<T>>.mapElement(crossinline transform: suspend (value: T) -> R): Flow<List<R>> =
    this.map { list ->
        list.map { element -> transform(element) }
    }
