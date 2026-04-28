package ni.edu.uam.navegacionentrepantalla.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import ni.edu.uam.navegacionentrepantalla.ui.model.Perfil

class ProfilesViewModel : ViewModel() {
    private val _profiles = mutableStateListOf<Perfil>()
    val profiles: List<Perfil> = _profiles

    fun addProfile(nombre: String, descripcion: String, fotoUri: String) {
        _profiles.add(
            0,
            Perfil(
                id = System.currentTimeMillis(),
                fotoUri = fotoUri,
                nombre = nombre,
                descripcion = descripcion
            )
        )
    }

    fun getProfile(profileId: Long): Perfil? = _profiles.firstOrNull { it.id == profileId }

    fun updateProfile(profileId: Long, nombre: String, descripcion: String, fotoUri: String) {
        val index = _profiles.indexOfFirst { it.id == profileId }
        if (index != -1) {
            _profiles[index] = _profiles[index].copy(
                nombre = nombre,
                descripcion = descripcion,
                fotoUri = fotoUri
            )
        }
    }

    fun isEmpty(): Boolean = _profiles.isEmpty()
}
