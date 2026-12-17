package org.mathieu.cleanrmapi.ui.core.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview

/**
 * Card with the avatar and the name of a character.
 *
 * @param character The character to show.
 * @param modifier Modifier applied to the card.
 */
@Composable
fun CharacterCard(
    character: CharacterPreview,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier
        .shadow(5.dp)
        .background(Color.White)
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    SubcomposeAsyncImage(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape),
        model = character.avatarUrl,
        contentDescription = null
    )

    Spacer(modifier = Modifier.width(12.dp))

    Text(text = character.name, color = Color.Black)
}

@Preview
@Composable
private fun CharacterCardPreview() = PreviewContent {
    CharacterCard(character = CharacterPreview(name = "Rick Sanchez", id = 1, avatarUrl = ""))
}
