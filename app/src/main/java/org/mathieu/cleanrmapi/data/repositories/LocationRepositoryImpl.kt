package org.mathieu.cleanrmapi.data.repositories

import org.mathieu.cleanrmapi.data.local.LocationDao
import org.mathieu.cleanrmapi.data.local.objects.LocationEntity
import org.mathieu.cleanrmapi.data.local.objects.toEntity
import org.mathieu.cleanrmapi.data.local.objects.toModel
import org.mathieu.cleanrmapi.data.remote.CharacterApi
import org.mathieu.cleanrmapi.data.remote.LocationApi
import org.mathieu.cleanrmapi.data.remote.responses.toPreview
import org.mathieu.cleanrmapi.domain.models.location.Location
import org.mathieu.cleanrmapi.domain.repositories.LocationRepository

/**
 * Gets the locations from Room first, then from the API.
 *
 * The residents are not saved: only their IDs are kept in [LocationEntity.residents],
 * their previews are fetched with one API call each time.
 */
internal class LocationRepositoryImpl(
    private val locationApi: LocationApi,
    private val locationDao: LocationDao,
    private val characterApi: CharacterApi
) : LocationRepository {

    override suspend fun getLocation(id: Int): Location {
        val entity = locationDao.getLocation(id)
            ?: locationApi.getLocation(id)?.toEntity()?.also { locationDao.insert(it) }
            ?: throw Exception("Location not found.")

        val residents = if (entity.residents.isEmpty()) emptyList()
        else characterApi.getCharactersByIds(entity.residents).map { it.toPreview() }

        return entity.toModel(residents)
    }
}
