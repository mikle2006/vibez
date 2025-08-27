package com.michael.vibez.ui.Screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.michael.vibez.R
import com.michael.navigation.ROUT_PROFILE
import com.michael.navigation.ROUT_SHOWBOARD
import com.michael.navigation.ROUT_TICKETS

// --- Bottom Navigation Items ---
sealed class HomeNavItem(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : HomeNavItem("home", "Home", { Icon(Icons.Filled.Home, contentDescription = "Home") })
    object Tickets : HomeNavItem(ROUT_TICKETS, "Tickets", { Icon(painter = painterResource(id = R.drawable.ticket), contentDescription = "Tickets") })
    object Showboard : HomeNavItem(ROUT_SHOWBOARD, "Showboard", { Icon(painter = painterResource(id = R.drawable.ticket), contentDescription = "Showboard") })
    object Profile : HomeNavItem(ROUT_PROFILE, "Profile", { Icon(Icons.Filled.Person, contentDescription = "Profile") })
}

private val homeBottomItems = listOf(
    HomeNavItem.Home,
    HomeNavItem.Tickets,
    HomeNavItem.Showboard,
    HomeNavItem.Profile
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var selectedBottom by remember { mutableStateOf(HomeNavItem.Home.route) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Vibez",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                actions = {
                    IconButton(onClick = { /* Search */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                homeBottomItems.forEach { item ->
                    NavigationBarItem(
                        selected = selectedBottom == item.route,
                        onClick = { selectedBottom = item.route },
                        icon = { item.icon() },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {
            // 🎵 Banner with Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter("https://picsum.photos/800/400"),
                    contentDescription = "Event Banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                                startY = 100f
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        "Feel the Vibes 🎶",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Text(
                        "Discover & Book Events Instantly",
                        style = MaterialTheme.typography.bodyLarge.copy(color = Color.White)
                    )


                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 📅 Upcoming Events
            Text(
                "Upcoming Events",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
            )

            EventCard(
                title = "Music Festival 2025",
                date = "Aug 30, 2025",
                imageUrl = "https://picsum.photos/400/200?random=1"
            )
            EventCard(
                title = "Tech Expo Nairobi",
                date = "Sep 10, 2025",
                imageUrl = "https://picsum.photos/400/200?random=2"
            )
            EventCard(
                title = "Art & Culture Night",
                date = "Oct 05, 2025",
                imageUrl = "https://picsum.photos/400/200?random=3"
            )
        }
    }
}

// 🎟 Event Card
@Composable
fun EventCard(title: String, date: String, imageUrl: String) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column {
            Image(
                painter =painterResource(R.drawable.wed),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
            Text(
                date,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                color = MaterialTheme.colorScheme.primary
            )
            Button(
                onClick = {  },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(12.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("View Details")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
