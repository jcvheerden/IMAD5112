package com.example.welcomeapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.welcomeapp.ui.theme.WelcomeAppTheme

// Declared outside every function: the whole file can use it
private val TAG = "WelcomeApp"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WelcomeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WelcomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    // The context is needed to show a Toast
    val context = LocalContext.current

    // mutableStateOf watches these and redraws the screen when they change.
    // These variables only exist inside WelcomeScreen (scope).
    var welcomeMessage by remember { mutableStateOf("Hello World!") }
    var name by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }

    Column(g
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // OUTPUT: shows the current message
        Text(text = welcomeMessage, fontSize = 28.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // Input field: the name box
        OutlinedTextField(
            value = name,                       // what the box shows
            onValueChange = { name = it },      // save what the user types
            label = { Text("Name") }            // the hint (the words that show inside the input field
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Input field: the surname box
        OutlinedTextField(
            value = surname,
            onValueChange = { surname = it },
            label = { Text("Surname") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // This code only runs when the button is tapped
            welcomeMessage = "Welcome, $name $surname!"
            Log.v(TAG, "Button tapped. Name: $name $surname")
            Toast.makeText(context, "Message updated", Toast.LENGTH_SHORT).show()
        }) {
            Text("Say hello")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeAppTheme {
        WelcomeScreen()
    }
}
