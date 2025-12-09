package com.example.addtoapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.addtoapp.ui.theme.AddToAppTheme
import io.flutter.embedding.android.FlutterActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AddToAppTheme {
                MainScreen {
                    openFlutterScreen()
                }
            }
        }
    }

    private fun openFlutterScreen() {
        startActivity(
            FlutterActivity
                .withCachedEngine("my_flutter_engine")
                .build(this)
        )
    }
}

@Composable
fun MainScreen(onOpenFlutter: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = onOpenFlutter) {
            Text("Open Flutter Screen")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    AddToAppTheme {
        MainScreen {}
    }
}
