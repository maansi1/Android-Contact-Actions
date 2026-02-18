package com.example.contact


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Call composable directly – NO THEME
        setContent {
            ContactScreen()
        }
    }
}

@Composable
fun ContactScreen() {

    // LocalContext for starting intent
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {
                val callIntent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:9876543210")
                }
                context.startActivity(callIntent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Call")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:example@gmail.com")
                }
                context.startActivity(emailIntent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Email")
        }
    }
}
