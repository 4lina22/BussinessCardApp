package lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ContactFormScreen(navController: NavController) {

    val context = LocalContext.current

    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, bottom = 16.dp)
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Atgal",
                    tint = Color(0xFF4D5D53)
                )
            }

            Text(
                "Susisiek su manimi",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Jūsų el. paštas") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Žinutė") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                if (email.isBlank() || message.isBlank()) {
                    Toast.makeText(context, "Užpildykite visus laukus", Toast.LENGTH_LONG).show()
                    return@Button
                }

                val subject = Uri.encode("Kontaktas iš vizitinės kortelės")
                val body = Uri.encode("Nuo: $email\n\n$message")

                val intent = Intent(
                    Intent.ACTION_SENDTO,
                    Uri.parse("mailto:alinasvaikovskyte@gmail.com?subject=$subject&body=$body")
                )

                try {
                    context.startActivity(intent)
                    showDialog = true
                } catch (e: Exception) {
                    Toast.makeText(context, "Nėra el. pašto programos telefone", Toast.LENGTH_LONG).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D5D53)),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Siųsti", color = Color.White)
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Laiškas išsiųstas!") },
                text = { Text("Ačiū, kad susisiekėte! Mes atrašysime kaip įmanoma greičiau.") },
                confirmButton = {
                    Button(
                        onClick = {
                            showDialog = false
                            navController.navigate("home")
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4D5D53)
                        ),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text("Grįžti", color = Color.White)
                    }
                }

            )
        }
    }
}
