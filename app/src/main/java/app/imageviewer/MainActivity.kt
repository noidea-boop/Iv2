package app.imageviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Surface
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {

	override fun onCreate(savedInstanceState: Bundle?) {
		enableEdgeToEdge()
		super.onCreate(savedInstanceState)
		setContent {
			val context = LocalContext.current
			val dark = isSystemInDarkTheme()
			val colorScheme = when {
				dark -> dynamicDarkColorScheme(context)
				else -> dynamicLightColorScheme(context)
			}
			MaterialExpressiveTheme(
				colorScheme = colorScheme,
				motionScheme = MotionScheme.expressive()
			) {
				Surface(modifier = Modifier.fillMaxSize()) {
					AppNavigation()
				}
			}
		}
	}
}
