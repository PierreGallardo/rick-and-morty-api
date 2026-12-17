package org.mathieu.cleanrmapi.ui.screens.locationdetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.ui.core.composables.CharacterCard
import org.mathieu.cleanrmapi.ui.core.composables.PreviewContent
import org.mathieu.cleanrmapi.ui.core.theme.Purple40
import org.mathieu.cleanrmapi.ui.navigation.NavScreen

private typealias UIState = LocationDetailsState

/** Location details as a navigation key: the ID of the location travels in the constructor. */
data class LocationDetailsScreen(val locationId: Int) : NavScreen {

    /** Shows the location details and links the screen to its view model. */
    @Composable
    override fun MainComponent(modifier: Modifier) {
        val viewModel: LocationDetailsViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        //MainComponent is reloaded for each time the state modified
        //don't need to reload more, just one time at the moment where the screen is in the app
        //if locationId changed, the init is called and location is reloaded
        LaunchedEffect(locationId) {
            viewModel.init(locationId = locationId)
        }

        LocationDetailsContent(
            modifier = modifier,
            state = state,
            onClickBack = viewModel::onBackClicked
        )
    }
}

@Composable
private fun LocationDetailsContent(
    modifier: Modifier = Modifier,
    state: UIState = UIState(),
    onClickBack: () -> Unit = { }
) = Scaffold(modifier = modifier, topBar = {
    Row(
        modifier = Modifier
            .background(Purple40)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .padding(16.dp)
                .clickable(onClick = onClickBack),
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "",
            colorFilter = ColorFilter.tint(Color.White)
        )

        Text(
            text = "Location",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}) { paddingValues ->
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> CircularProgressIndicator()

            state.error != null -> Text(
                modifier = Modifier.padding(16.dp),
                text = state.error,
                textAlign = TextAlign.Center,
                color = Purple40,
                fontSize = 32.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 36.sp
            )

            else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = state.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = state.type, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                items(state.residents, key = { it.id }) { resident ->
                    CharacterCard(
                        character = resident,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun LocationDetailsPreview() = PreviewContent {
    LocationDetailsContent(
        state = UIState(
            isLoading = false,
            name = "Citadel of Ricks",
            type = "Space station",
            residents = listOf(
                CharacterPreview(name = "Rick Sanchez", id = 1, avatarUrl = ""),
                CharacterPreview(name = "Morty Smith", id = 2, avatarUrl = "")
            )
        )
    )
}
