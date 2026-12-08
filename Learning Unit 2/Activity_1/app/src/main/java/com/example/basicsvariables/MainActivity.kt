package com.example.basicsvariables

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basicsvariables.ui.theme.BasicsVariablesTheme

class MainActivity : ComponentActivity() {

    // Declared in the class, so every function in MainActivity can use it.
    // We use it to find our messages in Logcat.
    private val TAG = "PlayerData"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Students need to add the different variables with their types
        // val means the data can not be changed
        val currentYear = 2027
        //var means data can be changed at a later stage in code
        var ageOfPlayer = 20

        // Basic Data Types: https://www.w3schools.com/kotlin/kotlin_data_types.php
        val playerName : String = "Thandi"    // String
        val level: Int = 7                   // Int
        val height: Double = 1.65           // Double
        val isPremium : Boolean = false    // Boolean
        val grade: Char = 'A'             // Char

        // Students can practise their logcat
        Log.v(TAG, "Name: $playerName")
        Log.v(TAG, "Age: $ageOfPlayer")
        Log.v(TAG, "Level: $level")
        Log.v(TAG, "Height: $height")
        Log.v(TAG, "Premium player: $isPremium")
        Log.v(TAG, "Grade: $grade")
        Log.v(TAG, "Current year: $currentYear")

        // var: changing the ageOfPlayer from 20 to 21
        ageOfPlayer = 30   // allowed, because it is a var
        Log.v(TAG, "Age after birthday: $ageOfPlayer")

        //Allow the student to try out the errors here so that they can see what happens
        // currentYear = 2028
        // ageOfPlayer = "Bob"

        // Display calculation: shows how to display a message
        // Use ${ } when you need more than just the variable name
        Log.v(TAG, "$playerName will be ${ageOfPlayer + 1} next year")

        enableEdgeToEdge()
        setContent {
            BasicsVariablesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Send our variables to the screen
                    ProfileScreen(
                        name = playerName,
                        age = ageOfPlayer,
                        level = level,
                        height = height,
                        isPremium = isPremium,
                        grade = grade,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Composable names start with a capital letter
@Composable
fun ProfileScreen(
    name: String,
    age: Int,
    level: Int,
    height: Double,
    isPremium: Boolean,
    grade: Char,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Player Profile", fontSize = 28.sp)
        // The $ puts the value of a variable into the text
        Text(text = "Name: $name")
        Text(text = "Age: $age")
        Text(text = "Level: $level")
        Text(text = "Height: $height m")
        Text(text = "Premium player: $isPremium")
        Text(text = "Grade: $grade")
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    BasicsVariablesTheme {
        ProfileScreen(
            name = "Thandi",
            age = 21,
            level = 7,
            height = 1.65,
            isPremium = false,
            grade = 'A'
        )
    }
}
