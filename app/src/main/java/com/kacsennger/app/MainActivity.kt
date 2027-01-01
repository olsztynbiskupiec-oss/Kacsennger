package com.kacsennger.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101018)
private val Surface = Color(0xFF1D1D2A)
private val Accent = Color(0xFF8B5CF6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KacsenngerApp()
        }
    }
}

@Composable
fun KacsenngerApp() {
    var page by remember { mutableStateOf("home") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("K", color = Accent, fontSize = 34.sp,
                        fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(10.dp))
                    Text("Kacsennger", color = Color.White,
                        fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }

                when (page) {
                    "home" -> HomeScreen()
                    "chats" -> ChatsScreen()
                    "calls" -> CallsScreen()
                    "profile" -> ProfileScreen()
                }

                Spacer(Modifier.weight(1f))

                NavigationBar(containerColor = Surface) {
                    NavigationBarItem(
                        selected = page == "home",
                        onClick = { page = "home" },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Start") }
                    )
                    NavigationBarItem(
                        selected = page == "chats",
                        onClick = { page = "chats" },
                        icon = { Icon(Icons.Default.Chat, null) },
                        label = { Text("Czaty") }
                    )
                    NavigationBarItem(
                        selected = page == "calls",
                        onClick = { page = "calls" },
                        icon = { Icon(Icons.Default.Call, null) },
                        label = { Text("Połączenia") }
                    )
                    NavigationBarItem(
                        selected = page == "profile",
                        onClick = { page = "profile" },
                        icon = { Icon(Icons.Default.Person, null) },
                        label = { Text("Profil") }
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(Modifier.padding(20.dp)) {
        Text("Witaj w Kacsennger 👋",
            color = Color.White, fontSize = 25.sp,
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Twój świat rozmów w jednym miejscu.",
            color = Color.LightGray)
        Spacer(Modifier.height(30.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Surface),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("💬", fontSize = 35.sp)
                Text("Twoje rozmowy",
                    color = Color.White, fontSize = 20.sp)
                Text("Tutaj pojawią się Twoje czaty.",
                    color = Color.LightGray)
            }
        }
    }
}

@Composable
fun ChatsScreen() {
    EmptyScreen("💬", "Twoje czaty",
        "Po rejestracji znajdziesz tutaj rozmowy.")
}

@Composable
fun CallsScreen() {
    EmptyScreen("📹", "Połączenia",
        "Tutaj pojawią się rozmowy głosowe i wideo.")
}

@Composable
fun ProfileScreen() {
    EmptyScreen("👤", "Twój profil",
        "Tutaj znajdą się ustawienia konta.")
}

@Composable
fun EmptyScreen(icon: String, title: String, description: String) {
    Column(Modifier.padding(20.dp)) {
        Text(icon, fontSize = 40.sp)
        Spacer(Modifier.height(12.dp))
        Text(title, color = Color.White, fontSize = 25.sp,
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Color.LightGray)
    }
}
