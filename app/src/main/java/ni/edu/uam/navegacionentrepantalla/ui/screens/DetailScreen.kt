package ni.edu.uam.navegacionentrepantalla.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ni.edu.uam.navegacionentrepantalla.R
import ni.edu.uam.navegacionentrepantalla.ui.components.UriImagePreview
import androidx.compose.ui.layout.ContentScale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    savedProfilesCount: Int,
    initialNombre: String,
    initialDescripcion: String,
    initialFotoUri: String,
    isEditing: Boolean,
    onSaveProfile: (String, String, String) -> Unit,
    onGoToHome: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf(initialNombre) }
    var descripcion by rememberSaveable { mutableStateOf(initialDescripcion) }
    var fotoUri by rememberSaveable { mutableStateOf(initialFotoUri) }
    var attemptedSave by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(initialNombre, initialDescripcion, initialFotoUri) {
        nombre = initialNombre
        descripcion = initialDescripcion
        fotoUri = initialFotoUri
        attemptedSave = false
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        fotoUri = uri?.toString().orEmpty()
    }

    val canSave = nombre.isNotBlank() && descripcion.isNotBlank()
    val background = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF8FBFF),
            Color(0xFFE9F7F0),
            Color(0xFFFBEFE6)
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditing) {
                            stringResource(R.string.detail_edit_title)
                        } else {
                            stringResource(R.string.detail_title)
                        }
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(innerPadding)
                .navigationBarsPadding()
                .imePadding()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = stringResource(R.string.detail_form_title),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = stringResource(R.string.detail_form_hint),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.profile_total_format, savedProfilesCount),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = stringResource(R.string.detail_description),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    UriImagePreview(
                        uriString = fotoUri.ifBlank { null },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        placeholderText = stringResource(R.string.detail_photo_preview),
                        contentScale = ContentScale.Fit
                    )

                    Button(
                        onClick = { launcher.launch("image/*") },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = stringResource(R.string.detail_select_photo))
                    }

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = {
                            nombre = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(text = stringResource(R.string.detail_name_label)) },
                        isError = attemptedSave && nombre.isBlank(),
                        singleLine = true
                    )
                    if (attemptedSave && nombre.isBlank()) {
                        Text(
                            text = stringResource(R.string.error_name_required),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = {
                            descripcion = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(text = stringResource(R.string.detail_description_label)) },
                        isError = attemptedSave && descripcion.isBlank(),
                        minLines = 3
                    )
                    if (attemptedSave && descripcion.isBlank()) {
                        Text(
                            text = stringResource(R.string.error_description_required),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                attemptedSave = true
                                if (canSave) {
                                    onSaveProfile(nombre.trim(), descripcion.trim(), fotoUri)
                                    if (!isEditing) {
                                        nombre = ""
                                        descripcion = ""
                                        fotoUri = ""
                                    }
                                    attemptedSave = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (isEditing) {
                                    stringResource(R.string.detail_save_changes)
                                } else {
                                    stringResource(R.string.detail_save_profile)
                                }
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                nombre = ""
                                descripcion = ""
                                fotoUri = ""
                                attemptedSave = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = stringResource(R.string.detail_clear_form))
                        }
                    }

                    if (attemptedSave && !canSave) {
                        Text(
                            text = stringResource(R.string.error_form_incomplete),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    OutlinedButton(
                        onClick = onGoToHome,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = stringResource(R.string.back_to_home))
                    }
                }
            }
        }
    }
}
