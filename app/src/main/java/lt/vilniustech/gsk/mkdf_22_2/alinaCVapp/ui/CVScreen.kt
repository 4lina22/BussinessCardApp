package lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun CVScreen(navController: NavController) {

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val entries by CVStore.entriesFlow(context).collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
    ) {

        // header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, bottom = 16.dp)
        ) {

        IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Atgal",
                    tint = Color(0xFF4D5D53)
                )
            }

            Text(
                "Mano CV",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(Modifier.height(8.dp))


        entries.forEachIndexed { index, entry ->
            val parts = entry.split("|")
            val role = parts.getOrNull(0) ?: ""
            val company = parts.getOrNull(1) ?: ""
            val description = parts.getOrNull(2) ?: ""
            val years = parts.getOrNull(3) ?: ""

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .border(
                        width = 1.dp,
                        color = Color(0xFF4D5D53),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(16.dp)
            ) {


                IconButton(
                    onClick = {
                        coroutineScope.launch { CVStore.removeEntry(context, index) }
                    },
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Pašalinti",
                        tint = Color(0xFF4D5D53),
                        modifier = Modifier.size(18.dp)
                    )
                }


                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 32.dp)
                ) {
                    Text(role, style = MaterialTheme.typography.titleMedium)
                    Text("$company, $years", style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(4.dp))
                    Text(description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Spacer(Modifier.height(32.dp))


        Button(
            onClick = { navController.navigate("add_cv") },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4D5D53)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Pridėti įrašą", color = Color.White)
        }
    }
}
