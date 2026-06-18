import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(text = text, modifier = modifier)
}