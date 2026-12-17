package org.mathieu.cleanrmapi.ui.screens.locationdetails

import android.app.Application
import org.koin.core.component.inject
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.repositories.LocationRepository
import org.mathieu.cleanrmapi.presentation.navigation.LocationDetailsNavigation
import org.mathieu.cleanrmapi.ui.core.ViewModel

/** Loads a location with its residents for the location details screen. */
class LocationDetailsViewModel(application: Application) :
    ViewModel<LocationDetailsState, Unit>(LocationDetailsState(), application) {

    private val locationRepository: LocationRepository by inject()

    private val locationDetailsNavigation: LocationDetailsNavigation by inject()

    /**
     * Loads the location to show.
     *
     * @param locationId ID of the location.
     */
    fun init(locationId: Int) {
        fetchData(source = { locationRepository.getLocation(id = locationId) }) {
            onSuccess {
                updateState {
                    copy(name = it.name, type = it.type, residents = it.residents, error = null)
                }
            }
            onFailure {
                updateState { copy(error = it.toString()) }
            }
            updateState { copy(isLoading = false) }
        }
    }

    /** Back button pressed: closes the screen. */
    fun onBackClicked() {
        locationDetailsNavigation.goBack()
    }
}

/**
 * State of the location details screen.
 *
 * @property isLoading True while the location is loading.
 * @property name The name of the location.
 * @property type The type of the location.
 * @property residents The characters who live in this location.
 * @property error The error message if the loading fails.
 */
data class LocationDetailsState(
    val isLoading: Boolean = true,
    val name: String = "",
    val type: String = "",
    val residents: List<CharacterPreview> = emptyList(),
    val error: String? = null
)
