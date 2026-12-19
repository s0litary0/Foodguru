import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.presentation.settings.SettingsScreen
import com.example.foodguru.presentation.settings.SettingsViewModel
import com.example.foodguru.presentation.shared.ScreenLayout

@Composable
fun SettingsRoute(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val theme by viewModel.theme.collectAsStateWithLifecycle()

    ScreenLayout(
        modifier = modifier
    ) {
        SettingsScreen(
            theme = theme,
            onSaveTheme = { option -> viewModel.setTheme(option) }
        )
    }
}