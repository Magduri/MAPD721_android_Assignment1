package com.example.assignment1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignment1.data.StudentStore
import com.example.assignment1.ui.theme.Assignment1Theme
import com.example.assignment1.ui.theme.HoneyBronze
import com.example.assignment1.ui.theme.IntenseCherry
import kotlinx.coroutines.launch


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
    val context = LocalContext.current
    val studentStore = remember { StudentStore(context) }
    val scope = rememberCoroutineScope()

    val savedId by studentStore.getStudentId.collectAsState(initial = "")
    val savedName by studentStore.getStudentName.collectAsState(initial = "")
    val savedCourse by studentStore.getCourseName.collectAsState(initial = "")

    var id by remember { mutableStateOf("817") }
    var nameInput by remember { mutableStateOf("") }
    var courseName by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = "Iffat ara",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "301499817",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            }
        }


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Column {
                OutlinedTextField(
                    value = id,
                    onValueChange = { id = it },
                    label = { Text("Student ID") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = courseName,
                    onValueChange = { courseName = it },
                    label = { Text("Course Name") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

       //LOAD
        Row (modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp))
        {
            Button(
                onClick = {
                    if (savedId.isEmpty() && savedName.isEmpty()) {
                        Toast.makeText(context, "No saved data found", Toast.LENGTH_SHORT).show()
                    } else {
                        id = savedId
                        nameInput = savedName
                        courseName = savedCourse
                        Toast.makeText(context, "Data Loaded", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.weight(1f).height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,

                ), shape = RoundedCornerShape(12.dp),
                //contentPadding = PaddingValues(10.dp)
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
            //Store
            Button(
                onClick = {
                    scope.launch {
                        studentStore.saveStudentId(id)
                        studentStore.saveStudentName(nameInput)
                        studentStore.saveCourseName(courseName)
                        Toast.makeText(context, "Data Stored Successfully!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.weight(1f).height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HoneyBronze,

                ), shape = RoundedCornerShape(12.dp),
              // contentPadding = PaddingValues(10.dp)
            ) {
                Row {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Store"
                    )
                    Spacer(modifier = Modifier.padding(8.dp))
                    Text("Store")
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        //Reset
        Button(
            onClick = {
                id = ""
                nameInput = ""
                courseName = ""

                scope.launch {
                    studentStore.saveStudentId("")
                    studentStore.saveStudentName("")
                    studentStore.saveCourseName("")

                    Toast.makeText(context, "Storage Cleared", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = IntenseCherry,

            ), shape = RoundedCornerShape(12.dp),
            //contentPadding = PaddingValues(10.dp)
        ) {
            Row {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Reset"
                )
                Spacer(modifier = Modifier.padding(8.dp))
                Text("Reset")
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "MAPD721 Course ",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.outline,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
        )
    }

}


@Preview(showBackground = true)
@Composable
fun StudentInfoPreview() {
    Assignment1Theme {
        StudentInfo("Android")
    }
}