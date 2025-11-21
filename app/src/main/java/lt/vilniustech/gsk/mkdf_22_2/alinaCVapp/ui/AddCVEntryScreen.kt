package lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

@Composable
fun AddCVEntryScreen(navController: NavController) {

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var role by remember { mutableStateOf("") }
    var company by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var years by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(top = 60.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Atgal",
                    tint = Color(0xFF4D5D53)
                )
            }
            Text(
                "Pridėti įrašą",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        OutlinedTextField(
            value = role,
            onValueChange = { role = it },
            label = { Text("Pareigos") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = company,
            onValueChange = { company = it },
            label = { Text("Įmonė / Įstaiga") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Aprašymas") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = years,
            onValueChange = { years = it },
            label = { Text("Laikotarpis (pvz. 2022–2024)") },
            modifier = Modifier.fillMaxWidth()
        )

        if (showError) {
            Text(
                text = "Prašome užpildyti visus laukus",
                color = Color(0xFFB00020),
                textAlign = TextAlign.Center
            )
        }

        Button(
            onClick = {
                if (role.isBlank() || company.isBlank() || description.isBlank() || years.isBlank()) {
                    showError = true
                } else {
                    coroutineScope.launch {
                        CVStore.addEntry(context, "$role|$company|$description|$years")
                        navController.popBackStack()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D5D53)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Išsaugoti", color = Color.White)
        }
    }
}
