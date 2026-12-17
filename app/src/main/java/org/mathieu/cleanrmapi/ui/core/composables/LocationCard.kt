package org.mathieu.cleanrmapi.ui.core.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Clickable card showing the name and the type of a location.
 *
 * @param name The location name, shown as the title.
 * @param type The location type, shown under the name.
 * @param onClick Called when the card is clicked.
 * @param modifier Modifier applied to the card.
 */
@Composable
fun LocationCard(
    name: String,
    type: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) = Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = name, style = MaterialTheme.typography.titleMedium)
        Text(text = type, style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview
@Composable
private fun LocationCardPreview() = PreviewContent {
    LocationCard(name = "Citadel of Ricks", type = "Space station", onClick = {})
}
