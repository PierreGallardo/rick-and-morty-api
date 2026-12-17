package org.mathieu.cleanrmapi.ui.screens.characterdetails

import android.app.Application
import org.koin.core.component.inject
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview
import org.mathieu.cleanrmapi.domain.repositories.CharacterRepository
import org.mathieu.cleanrmapi.managers.VibrationManager
import org.mathieu.cleanrmapi.presentation.navigation.CharacterDetailsNavigation
import org.mathieu.cleanrmapi.ui.core.ViewModel

/**
 * Event channel of the details screen.
 *
 * No navigation-only event exists any more: closing the screen after a failed load is folded
 * into the view model, which calls the navigation intention directly.
 */
sealed interface UiEvent

class CharacterDetailsViewModel(application: Application) : ViewModel<CharacterDetailsState, UiEvent>(CharacterDetailsState(), application) {

    private val characterRepository: CharacterRepository by inject()

    private val characterDetailsNavigation: CharacterDetailsNavigation by inject()

    private val vibrationManager: VibrationManager by inject()

    /**
     * Loads the character to show.
     *
     * @param characterId ID of the character.
     */
    fun init(characterId: Int) {

        fetchData(
            source = { characterRepository.getCharacter(id = characterId) }
        ) {

            onSuccess {
                updateState { copy(avatarUrl = it.avatarUrl, name = it.name, location = it.location, error = null) }
            }

            onFailure {
                updateState { copy(error = it.toString()) }
                characterDetailsNavigation.goBack()
            }

            updateState { copy(isLoading = false) }
        }
    }

    /** Back button pressed: closes this screen through the navigation intention. */
    fun onBackClicked() {
        characterDetailsNavigation.goBack()
    }

    /** Location card clicked: vibrates, then shows the details of the location. */
    fun onLocationClicked() {
        vibrationManager.vibrate()
        state.value.location?.let { characterDetailsNavigation.showLocationDetails(locationId = it.id) }
    }
}

/**
 * State of the character details screen.
 *
 * @property isLoading True while the character is loading.
 * @property avatarUrl The URL of the avatar of the character.
 * @property name The name of the character.
 * @property location The location of the character, null if it is unknown.
 * @property error The error message if the loading fails.
 */
data class CharacterDetailsState(
    val isLoading: Boolean = true,
    val avatarUrl: String = "",
    val name: String = "",
    val location: LocationPreview? = null,
    val error: String? = null
)
