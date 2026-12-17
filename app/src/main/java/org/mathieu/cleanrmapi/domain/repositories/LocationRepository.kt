package org.mathieu.cleanrmapi.domain.repositories

import org.mathieu.cleanrmapi.domain.models.location.Location

/** Access to the locations of the Rick and Morty universe. */
interface LocationRepository {

    /**
     * Returns the location with the ID and the previews of its residents.
     *
     * @param id ID of the location.
     * @throws Exception If the location cannot be found in the database or in the API.
     */
    suspend fun getLocation(id: Int): Location
}
