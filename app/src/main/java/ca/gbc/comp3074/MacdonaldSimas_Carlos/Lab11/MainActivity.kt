package ca.gbc.comp3074.MacdonaldSimas_Carlos.Lab11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ca.gbc.comp3074.MacdonaldSimas_Carlos.Lab11.ui.theme.Lab11Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab11Theme {
                ContactApp()
            }
        }
    }
}