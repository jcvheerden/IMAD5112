package com.example.billsplitter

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.billsplitter.ui.theme.BillSplitterTheme

// Declared outside every function: the whole file can use it
private val TAG = "BillSplitter"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BillSplitterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BillSplitterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BillSplitterScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // Input field
    var billInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("") }
    var peopleInput by remember { mutableStateOf("") }

    // the variables used for output
    var tipText by remember { mutableStateOf("0.00") }
    var totalText by remember { mutableStateOf("0.00") }
    var perPersonText by remember { mutableStateOf("0.00") }

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Bill Splitter", fontSize = 28.sp)
        //Adds space between the header and input field
        Spacer(modifier = Modifier.height(16.dp))
        //Input field for bill amount
        OutlinedTextField(
            value = billInput,
            onValueChange = { newText -> billInput = newText },   // save what the user types
            label = { Text("Bill amount (R)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )
        //Adds Space
        Spacer(modifier = Modifier.height(8.dp))
        //Input field for tip percentage
        OutlinedTextField(
            value = tipInput,
            onValueChange = { newText -> tipInput = newText },
            label = { Text("Tip (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        //Adds Space
        Spacer(modifier = Modifier.height(8.dp))
        //Input field for number of people
        OutlinedTextField(
            value = peopleInput,
            onValueChange = { newText -> peopleInput = newText },
            label = { Text("Number of people") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        //Adds Space
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // Convert the text to numbers.
            //    The result is null if the text is not a valid number.
            val bill = billInput.toDoubleOrNull()
            val tipPercent = tipInput.toIntOrNull()
            val people = peopleInput.toIntOrNull()

            // Does validation
            if (bill == null || tipPercent == null || people == null) {
                // At least one box is empty or is not a number
                Toast.makeText(context, "Fill in all three boxes with numbers", Toast.LENGTH_SHORT).show()
            } else if (bill < 0 || tipPercent < 0) {
                // Negative amounts make no sense
                Toast.makeText(context, "Bill and tip cannot be negative", Toast.LENGTH_SHORT).show()
            } else if (people < 1) {
                // Dividing by 0 people is not possible
                Toast.makeText(context, "There must be at least 1 person", Toast.LENGTH_SHORT).show()
            } else {
                // Calculations for the output
                val tipAmount = bill * tipPercent / 100
                val total = bill + tipAmount
                val perPerson = total / people

                //Format to 2 decimals and save in state. The screen updates by itself.
                tipText = "%.2f".format(tipAmount)
                totalText = "%.2f".format(total)
                perPersonText = "%.2f".format(perPerson)

                Log.v(TAG, "Bill: $bill, Tip: $tipPercent%, People: $people, Total: $total")
                Toast.makeText(context, "Bill calculated", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Calculate")
        }
        //Adds Space
        Spacer(modifier = Modifier.height(16.dp))

        // OUTPUT
        Text(text = "Tip: R$tipText")
        Text(text = "Total: R$totalText")
        Text(text = "Each person pays: R$perPersonText", fontSize = 20.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun BillSplitterScreenPreview() {
    BillSplitterTheme {
        BillSplitterScreen()
    }
}