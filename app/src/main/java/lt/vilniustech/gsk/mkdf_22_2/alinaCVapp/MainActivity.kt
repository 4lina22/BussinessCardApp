package lt.vilniustech.gsk.mkdf_22_2.alinaCVapp

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vizitinekortele.ui.PortfolioScreen
import lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui.AddCVEntryScreen
import lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui.CVScreen
import lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui.CameraScreen
import lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui.ContactFormScreen

import lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui.theme.VizitineKorteleTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            VizitineKorteleTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "home") {

                    composable("home") { backStackEntry ->
                        val bitmap = backStackEntry
                            .savedStateHandle
                            .get<Bitmap?>("photo")

                        HomeScreen(navController, bitmap)
                    }

                    composable("contact") { ContactFormScreen(navController) }
                    composable("cv") { CVScreen(navController) }
                    composable("add_cv") { AddCVEntryScreen(navController) }
                    composable("portfolio") { PortfolioScreen(navController) }
                    composable("camera") { CameraScreen(navController) }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController, photoBitmap: Bitmap?) {

    val scrollState = rememberScrollState()
    val screenWidth = LocalConfiguration.current.screenWidthDp

    val buttonSize = if (screenWidth < 500) 44.dp else 56.dp
    val iconSize = if (screenWidth < 500) 24.dp else 28.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Spacer(Modifier.height(12.dp))


        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            val imageModifier = Modifier
                .fillMaxWidth(0.8f)
                .aspectRatio(0.7f)
                .clip(MaterialTheme.shapes.medium)

            if (photoBitmap == null) {
                Image(
                    painter = painterResource(id = R.drawable.nuotrauka),
                    contentDescription = null,
                    modifier = imageModifier,
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    bitmap = photoBitmap.asImageBitmap(),
                    contentDescription = null,
                    modifier = imageModifier,
                    contentScale = ContentScale.Crop
                )
            }


            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 20.dp, bottom = 20.dp)
                    .size(buttonSize)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF0F0F0))
                    .clickable { navController.navigate("camera") },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.PhotoCamera,
                    contentDescription = "Camera",
                    tint = Color(0xFF4D5D53),
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Alina Švaikovskytė", style = MaterialTheme.typography.headlineSmall)
        Text("Grafikos dizainerė", style = MaterialTheme.typography.bodyMedium)

        Divider(
            color = Color(0xFF4D5D53),
            thickness = 1.dp,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Text("alinasvaikovskyte@gmail.com")
        Text("+37068245522")
        Spacer(Modifier.height(18.dp))


        Button(
            onClick = { navController.navigate("contact") },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D5D53)),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Susisiek su manimi!", color = Color.White, fontSize = 18.sp)
        }

        Spacer(Modifier.height(18.dp))


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 48.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "CV",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .weight(1f)
                    .clickable { navController.navigate("cv") },
                textAlign = TextAlign.Center
            )

            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(20.dp)
                    .background(Color(0xFF4D5D53))
            )

            Text(
                text = "Portfolio",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .weight(1f)
                    .clickable { navController.navigate("portfolio") },
                textAlign = TextAlign.Center
            )
        }
    }
}
