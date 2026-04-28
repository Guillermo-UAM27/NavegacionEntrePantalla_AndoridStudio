@file:Suppress("unused")

package ni.edu.uam.navegacionentrepantalla.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.net.toUri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Suppress("unused")
@Composable
fun UriImagePreview(
    uriString: String?,
    modifier: Modifier = Modifier,
    placeholderText: String = "Sin foto",
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val bitmapState = produceState<ImageBitmap?>(initialValue = null, uriString) {
        value = uriString?.let { loadImageBitmap(context, it) }
    }

    val shape = RoundedCornerShape(24.dp)

    if (bitmapState.value != null) {
        Image(
            bitmap = bitmapState.value!!,
            contentDescription = placeholderText,
            contentScale = contentScale,
            modifier = modifier
                .clip(shape)
                .background(Color.Black.copy(alpha = 0.04f))
        )
    } else {
        Box(
            modifier = modifier
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), shape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = placeholderText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private suspend fun loadImageBitmap(context: Context, uriString: String): ImageBitmap? {
    return withContext(Dispatchers.IO) {
        runCatching {
            val uri = uriString.toUri()
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                BitmapFactory.decodeStream(inputStream)?.asImageBitmap()
            }
        }.getOrNull()
    }
}

@Preview(showBackground = true)
@Composable
private fun UriImagePreviewPreview() {
    UriImagePreview(uriString = null, modifier = Modifier.size(120.dp))
}
