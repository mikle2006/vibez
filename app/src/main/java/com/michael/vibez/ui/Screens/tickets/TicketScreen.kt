package com.michael.vibez.ui.Screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.michael.vibez.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketsScreen(navController: NavController) {
    var selectedTab by rememberSaveable { mutableStateOf(1) }

    val tickets = remember { sampleTickets() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My Tickets", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: search tickets */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(painter = painterResource(R.drawable.ticket), contentDescription = "Tickets") },
                    label = { Text("Tickets") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Filled.Favorite, contentDescription = "Likes") },
                    label = { Text("Likes") }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { inner ->
        if (tickets.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(inner),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = android.R.drawable.ic_menu_report_image),
                        contentDescription = "No Tickets",
                        modifier = Modifier.size(200.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text("You haven’t booked any tickets yet.")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(inner)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(tickets) { ticket ->
                    TicketCard(ticket)
                }
            }
        }
    }
}

@Composable
private fun TicketCard(ticket: TicketUi) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = R.drawable.kicc),
                contentDescription = ticket.eventName,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(ticket.eventName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(4.dp))
                Text(ticket.location, style = MaterialTheme.typography.bodyMedium)
                Text(ticket.dateTime, style = MaterialTheme.typography.bodyMedium)

                Spacer(Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Seat: ${ticket.seat}", fontWeight = FontWeight.SemiBold)
                    Text("QR Code", color = MaterialTheme.colorScheme.primary)
                }

                Spacer(Modifier.height(12.dp))

                Button(onClick = { /* TODO: view ticket */ }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Icon(painter = painterResource(R.drawable.passwordshow), contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("View Ticket")
                }
            }
        }
    }
}

// --- Sample Data ---
data class TicketUi(
    val id: String,
    val eventName: String,
    val location: String,
    val dateTime: String,
    val seat: String,
    val imageRes: Int
)

private fun sampleTickets(): List<TicketUi> = listOf(
    TicketUi(
        id = "1",
        eventName = "Sunset Rooftop Party",
        location = "KICC Rooftop, Nairobi",
        dateTime = "Fri, Sep 5 · 6:00 PM",
        seat = "VIP A12",
        imageRes = android.R.drawable.ic_menu_gallery
    ),
    TicketUi(
        id = "2",
        eventName = "Tech Summit 2025",
        location = "Sarova Stanley, CBD",
        dateTime = "Sat, Oct 11 · 9:00 AM",
        seat = "Hall B · Seat 34",
        imageRes = android.R.drawable.ic_menu_report_image
    )
)

@Preview(showBackground = true)
@Composable
fun TicketScreenPreview() {
    MaterialTheme {
        TicketsScreen(rememberNavController())
    }
}
