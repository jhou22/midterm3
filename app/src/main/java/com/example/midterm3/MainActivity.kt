package com.example.midterm3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.midterm3.ui.theme.Midterm3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Midterm3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val students = listOf(
        "Alice","Bob","Charlie","Dana","Eric",
        "Fatima","Grace","Hiro","Isabel","Jack",
        "Karen","Luis","Maya","Nate","Olivia",
        "Priya","Quinn","Ravi","Sara","Tom"
    )
    LazyColumn() {
        items(students) {student -> Text(student)}
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Midterm3Theme {
        Greeting("Android")
    }
}