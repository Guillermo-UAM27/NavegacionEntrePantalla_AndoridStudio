package ni.edu.uam.navegacionentrepantalla

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import ni.edu.uam.navegacionentrepantalla.navigation.AppNavHost
import ni.edu.uam.navegacionentrepantalla.ui.theme.NavegacionentrepantallaTheme
import ni.edu.uam.navegacionentrepantalla.ui.viewmodel.ProfilesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val profilesViewModel = ViewModelProvider(this)[ProfilesViewModel::class.java]
        setContent {
            NavegacionentrepantallaTheme {
                AppNavHost(profilesViewModel = profilesViewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    NavegacionentrepantallaTheme {
        AppNavHost(profilesViewModel = ProfilesViewModel())
    }
}