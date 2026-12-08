// Two-screen practice activity: Song Names
// Screen 1: the user types a song name and adds it to an array (already populated)
// Screen 2: shows all the song names in the array, with a Back button

package com.example.songlisttwo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SongScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SongScreen(modifier: Modifier = Modifier) {
    // false = show the input screen, true = show the list screen
    var showList by remember { mutableStateOf(false) }

    // The array of song names, declared with arrayOf() as in the module manual.
    // The first 3 spots are already populated. The empty "" spots are free
    // for the user to fill in.
    val songs = remember {
        arrayOf("Midnight Drive", "Electric Skies", "City Lights", "", "", "", "", "", "", "")
    }

    // The index of the next free spot in the array (3 to start with)
    var arraySIZE by remember { mutableStateOf(3) }

    // songName is the variable that will store the new song added to the array
    var songName by remember { mutableStateOf("") }
    //Error message that will appear below the input field
    var message by remember { mutableStateOf("") }

    //Screen one will show first
    if (!showList) {
        // Screen 1, where the user will enter a song name
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Heading that will appear above
            Text("Add a Song", fontSize = 28.sp)
            //Adds space between the heading and input field
            Spacer(modifier = Modifier.height(16.dp))
            //The input field
            OutlinedTextField(
                value = songName,
                onValueChange = { songName = it },
                label = { Text("Song name") } //Small text that will appear in the outline of the input field
            )
            //The error message will appear in red
            Text(message, color = Color.Red)
            //You can add a "Spacer" here again
            //Button appearing
            Button(onClick = {
                if (songName.isBlank()) {
                    message = "Please enter a song name."
                } else if (arraySIZE >= songs.size) {
                    message = "The array is full."
                } else {
                    songs[arraySIZE] = songName    // store the song in the next free spot
                    arraySIZE = arraySIZE + 1       // move on to the next free spot
                    songName = ""                 // clear the text box
                    message = ""
                }
            }) {
                //The text that will appear on button
                Text("Add Song")
            }

            // Go to screen 2 button
            Button(onClick = { showList = true }) {
                //Text that will appear on the button
                Text("View Song List")
            }
        }
    } else {
        // Screen 2
        //Heading that appears above the screen
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Heading Text that will appear
            Text("Song List", fontSize = 28.sp)

            //Adds space between the heading and the array of songs
            Spacer(modifier = Modifier.height(16.dp))

            // Loop through the array and show every song that is not empty
            for (song in songs) {
                if (song != "") { //This prevents that the empty spaces are also displayed on the 2nd screen
                    Text(song, fontSize = 18.sp)
                }

            }
            //Adds space between the array of songs and the button
            Spacer(modifier = Modifier.height(16.dp))

            // Back button that goes back to screen 1
            Button(onClick = { showList = false }) {
                //text that will appear on the button
                Text("Back")
            }
        }
    }
}