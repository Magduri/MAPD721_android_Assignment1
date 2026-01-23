package com.example.assignment1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignment1.ui.theme.Assignment1Theme
import com.example.assignment1.ui.theme.HoneyBronze
import com.example.assignment1.ui.theme.IntenseCherry


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment1Theme(dynamicColor = false) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StudentInfo(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun StudentInfo(name: String, modifier: Modifier = Modifier) {
    var id by remember { mutableStateOf("") }
    var nameInput by remember { mutableStateOf("") }
    var courseName by remember { mutableStateOf("") }
//    Box (modifier = Modifier.border(1.dp, Color.Cyan,
//        RoundedCornerShape(8.dp)).padding(16.dp)){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("Student ID") },
        )
        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("Name") },
        )
        OutlinedTextField(
            value = courseName,
            onValueChange = { courseName = it },
            label = { Text("Course Name") },
        )
        Row {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,

                ), shape = RoundedCornerShape(15.dp),
                contentPadding = PaddingValues(10.dp)
            ) {
                Row {
                    Icon(
                        Icons.Default.Refresh,
                        contentDescription = "Load"
                    )
                    Spacer(modifier = Modifier.padding(2.dp))
                    Text("Load")
                }
            }
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = HoneyBronze,

                ), shape = RoundedCornerShape(15.dp),
                contentPadding = PaddingValues(10.dp)
            ) {
                Row {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Store"
                    )
                    Spacer(modifier = Modifier.padding(2.dp))
                    Text("Store")
                }
            }
        }
        Button(
            onClick = {
                id = ""
                nameInput = ""
                courseName = ""
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = IntenseCherry,

            ), shape = RoundedCornerShape(15.dp),
            contentPadding = PaddingValues(10.dp)
        ) {
            Row {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Reset"
                )
                Spacer(modifier = Modifier.padding(2.dp))
                Text("Reset")
            }

        }
    }

}


@Preview(showBackground = true)
@Composable
fun StudentInfoPreview() {
    Assignment1Theme {
        StudentInfo("Android")
    }
}