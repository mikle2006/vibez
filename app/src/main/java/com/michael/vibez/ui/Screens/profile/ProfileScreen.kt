package com.michael.vibez.ui.Screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.michael.navigation.ROUT_SHOWBOARD
import com.michael.navigation.ROUT_TICKETS
import com.michael.navigation.ROUT_PROFILE

// --- Bottom Nav Items ---
sealed class ProfileNavItem(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : ProfileNavItem("home", "Home", { Icon(Icons.Filled.Home, contentDescription = "Home") })
    object Tickets : ProfileNavItem(ROUT_TICKETS, "Tickets", { Icon(painter = painterResource(R.drawable.ticket), contentDescription = "Tickets") })
    object Showboard : ProfileNavItem(ROUT_SHOWBOARD, "Showboard", { Icon(painter = painterResource(
        R.drawable.showboard
    ), contentDescription = "Showboard") })
    object Profile : ProfileNavItem(ROUT_PROFILE, "Profile", { Icon(Icons.Filled.Person, contentDescription = "Profile") })
}

private val profileBottomItems = listOf(
    ProfileNavItem.Home,
    ProfileNavItem.Tickets,
    ProfileNavItem.Showboard,
    ProfileNavItem.Profile
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    var selectedBottom by remember { mutableStateOf(ProfileNavItem.Profile.route) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My Profile", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* Settings */ }) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                    IconButton(onClick = { /* Logout */ }) {
                        Icon(painter = painterResource(R.drawable.logout), contentDescription = "Logout")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                profileBottomItems.forEach { item ->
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
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                            Color.LightGray
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Profile Image
            Image(
                painter = rememberAsyncImagePainter("https://randomuser.me/api/portraits/men/75.jpg"),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // User Info
            Text("John Doe", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            Text("johndoe@email.com", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(20.dp))

            // Edit Profile Button
            Button(
                onClick = { /* Edit profile */ },
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Filled.Edit, contentDescription = "Edit")
                Spacer(modifier = Modifier.width(6.dp))
                Text("Edit Profile")
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Profile Options
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfileOptionCard(icon = Icons.Filled.AccountCircle, title = "My Tickets")
                ProfileOptionCard(icon = Icons.Filled.Favorite, title = "Favorites")
                ProfileOptionCard(icon = Icons.Filled.Settings, title = "App Settings")
                ProfileOptionCard(icon = Icons.Filled.Info, title = "Help & Support")
            }
        }
    }
}

@Composable
fun ProfileOptionCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Filled.ArrowForward, contentDescription = "Go", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(rememberNavController())
}
