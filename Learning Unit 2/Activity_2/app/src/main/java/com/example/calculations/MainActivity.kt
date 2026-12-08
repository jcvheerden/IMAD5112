package com.example.calculations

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
import com.example.calculations.ui.theme.CalculationsTheme

class MainActivity : ComponentActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create the receipt
        val itemName = "Notebook"
        val pricePerItem = 25.50          // Double
        var quantity = 4                  // Int
        val vatPercent = 15               // Int
        val vatRate = vatPercent / 100.0

        quantity += 1   // can also be quantity = quantity + 2

        val subtotal = pricePerItem * quantity   // Double * Int = Double
        val vatAmount = subtotal * vatRate
        val total = subtotal + vatAmount

        // "%.2f" shows 2 decimal places
        val subtotalText = "%.2f".format(subtotal)
        val vatText = "%.2f".format(vatAmount)
        val totalText = "%.2f".format(total)

        // Divide and remainder
        val sweets = 17
        val learners = 5
        val sweetsEach = sweets / learners
        val sweetsLeft = sweets % learners


        enableEdgeToEdge()
        setContent {
            CalculationsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ReceiptScreen(
                        itemName = itemName,
                        quantity = quantity,
                        vatPercent = vatPercent,
                        subtotalText = subtotalText,
                        vatText = vatText,
                        totalText = totalText,
                        sweetsEach = sweetsEach,
                        sweetsLeft = sweetsLeft,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ReceiptScreen(
    itemName: String,
    quantity: Int,
    vatPercent: Int,
    subtotalText: String,
    vatText: String,
    totalText: String,
    sweetsEach: Int,
    sweetsLeft: Int,
    modifier: Modifier = Modifier
) {

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Receipt", fontSize = 28.sp)
        Text(text = "$itemName x $quantity")
        Text(text = "Subtotal: R$subtotalText")
        Text(text = "VAT ($vatPercent%): R$vatText")
        Text(text = "Total: R$totalText")

        Text(text = "Sweets", fontSize = 28.sp)
        Text(text = "Each learner gets $sweetsEach, with $sweetsLeft left over")
    }
}

@Preview(showBackground = true)
@Composable
fun ReceiptScreenPreview() {
    CalculationsTheme {
        ReceiptScreen(
            itemName = "Notebook",
            quantity = 6,
            vatPercent = 15,
            subtotalText = "153.00",
            vatText = "22.95",
            totalText = "175.95",
            sweetsEach = 3,
            sweetsLeft = 2
        )
    }
}
