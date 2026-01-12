package com.example.reusablecomponents

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.reusablecomponents.ui.theme.ReusableComponentsTheme
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReusableComponentsTheme {
                val context = LocalContext.current

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { _ ->
                    HomeScreen()
                }
            }
        }
    }
}


@Composable
fun HomeScreen() {
    val context = LocalContext.current

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Welcome! What do you want to do?")

        Spacer(modifier = Modifier.padding(8.dp))

        // Login button
        CommonButton(text = "Login") {
            val intent = Intent(context, LoginActivity::class.java)
            context.startActivity(intent)
        }

        Spacer(modifier = Modifier.padding(8.dp))

        // Signup button
        CommonButton(text = "Sign up") {
            val intent = Intent(context, SignupActivity::class.java)
            context.startActivity(intent)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ReusableComponentsTheme {
        CommonButton(text = "Sample") { }
    }
}