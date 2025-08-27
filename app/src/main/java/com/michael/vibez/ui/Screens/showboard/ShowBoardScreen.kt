package com.michael.vibez.ui.Screens.showboard

import android.annotation.SuppressLint
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import com.michael.vibez.R
import androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.michael.vibez.ui.theme.newblue
import kotlin.math.roundToInt

// ---------- Data Models ----------

data class Event(
    val id: String,
    val title: String,
    val category: String,
    val date: String,
    val time: String,
    val location: String,
    val price: String,
    val rating: Double,
    val imageRes: Int? = null, // 👈 for local drawables
    val imageUrl: String? = null, // 👈 for remote URLs
    val featured: Boolean = false
)

private val sampleEvents = listOf(
        Event(
            id = "1",
            title = "Sunset Vibes Festival",
            category = "Music",
            date = "Sat, Sep 14",
            time = "4:00 PM",
            location = "Waterfront Arena",
            price = "From Ksh.45",
            rating = 4.7,
            imageRes = R.drawable.wed // ✅ correct way for local drawable
        ),

    Event(
        id = "2",
        title = "Street Food Fiesta",
        category = "Food",
        date = "Sun, Sep 15",
        time = "12:00 PM",
        location = "Market Square",
        price = "Free Entry",
        rating = 4.5,
        imageUrl = "https://images.unsplash.com/photo-1504754524776-8f4f37790ca0?q=80&w=1600&auto=format&fit=crop",
        featured = true
    ),
    Event(
        id = "3",
        title = "Tech Innovators Meetup",
        category = "Tech",
        date = "Fri, Sep 20",
        time = "6:30 PM",
        location = "Innovation Hub",
        price = "From Ksh.20",
        rating = 4.3,
        imageUrl = "https://images.unsplash.com/photo-1551836022-4c4c79ecde51?q=80&w=1600&auto=format&fit=crop"
    ),
    Event(
        id = "4",
        title = "Art & Wine Night",
        category = "Art",
        date = "Thu, Sep 26",
        time = "7:00 PM",
        location = "Gallery District",
        price = "From $30",
        rating = 4.8,
        imageUrl = "https://images.unsplash.com/photo-1545235617-9465d2a55698?q=80&w=1600&auto=format&fit=crop"
    ),
    Event(
        id = "5",
        title = "City Marathon 10K",
        category = "Sports",
        date = "Sun, Oct 06",
        time = "7:00 AM",
        location = "Central Park",
        price = "From Ksh.35",
        rating = 4.6,
        imageUrl = "https://images.unsplash.com/photo-1544816155-12df9643f363?q=80&w=1600&auto=format&fit=crop"
    ),
)

// ---------- Navigation Items ----------

sealed class BottomNavItem(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : BottomNavItem("home", "Home", { Icon(Icons.Filled.Home, contentDescription = "Home") })
    object Tickets : BottomNavItem("tickets", "Tickets", {Icon(
        painter = painterResource(id = R.drawable.ticket),
        contentDescription = "Ticket"
    )

    })
    object Favorites : BottomNavItem("favorites", "Favorites", { Icon(Icons.Filled.Favorite, contentDescription = "Favorites") })
    object Profile : BottomNavItem("profile", "Profile", { Icon(Icons.Filled.Person, contentDescription = "Profile") })
}

private val bottomItems = listOf(
    BottomNavItem.Home,
    BottomNavItem.Tickets,
    BottomNavItem.Favorites,
    BottomNavItem.Profile
)

// ---------- Screen ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowboardScreen(navController: NavController) {
    val scrollBehavior = enterAlwaysScrollBehavior()
    var selectedBottom by remember { mutableStateOf(BottomNavItem.Home.route) }
    var query by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Vibez",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                actions = {
                    IconButton(onClick = { /* TODO: open search */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* TODO: notifications */ }) {
                        Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = newblue
                )
                ,
                scrollBehavior = scrollBehavior
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = newblue
            ){
                bottomItems.forEach { item ->
                    NavigationBarItem(
                        selected = selectedBottom == item.route,
                        onClick = {
                            selectedBottom = item.route
                            // navController.navigate(item.route) // Uncomment when routes exist
                        },
                        icon = { item.icon() },
                        label = { Text(item.label) }
                    )
                }
            }
        },
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                // Flashy, minimal search + category row
                SearchBarRow(
                    query = query,
                    onQueryChange = { query = it },
                    onClear = { query = "" }
                )

                EventsGrid(
                    events = sampleEvents.filter {
                        query.isBlank() || it.title.contains(query, ignoreCase = true) || it.category.contains(query, ignoreCase = true)
                    },
                    onEventClick = { /* navController.navigate("event/${it.id}") */ },
                    onFavoriteToggle = { /* TODO: favorite */ }
                )
            }
        }
    )
}

// ---------- UI Pieces ----------

@Composable
private fun SearchBarRow(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Search events, artists, venues…") },
            singleLine = true,
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotBlank()) {
                    Text(
                        "Clear",
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onClear() }
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 12.sp
                    )
                }
            },
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.width(12.dp))
        // Quick category chip (static demo)
        AssistChip(
            onClick = { /* open category sheet */ },
            label = { Text("Trending") }
        )
    }
}

@Composable
private fun EventsGrid(
    events: List<Event>,
    onEventClick: (Event) -> Unit,
    onFavoriteToggle: (Event) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 180.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(events, key = { it.id }) { event ->
            EventCard(
                event = event,
                onClick = { onEventClick(event) },
                onFavorite = { onFavoriteToggle(event) }
            )
        }
    }
}

@Composable
private fun EventCard(
    event: Event,
    onClick: () -> Unit,
    onFavorite: () -> Unit
) {
    var liked by remember { mutableStateOf(false) }
    val gradient = Brush.verticalGradient(
        colors = listOf(Color.Transparent, Color(0xB3000000)),
        startY = 0f,
        endY = with(LocalDensity.current) { 240.dp.toPx() }
    )

    ElevatedCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .animateContentSize()
    ) {
        Box(Modifier.fillMaxSize()) {
            // Image
            AsyncImage(
                model = event.imageUrl,
                contentDescription = event.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Gradient overlay (bottom)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(gradient)
            )

            // Featured badge
            if (event.featured) {
                Box(
                    modifier = Modifier
                        .padding(12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        "Featured",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Like/Favorite
            IconButton(
                onClick = {
                    liked = !liked
                    onFavorite()
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0x55000000))
            ) {
                Icon(
                    imageVector = if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (liked) MaterialTheme.colorScheme.error else Color.White
                )
            }

            // Bottom Details
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                // Category & Price row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SmallPill(text = event.category)
                    SmallPill(text = event.price)
                }
                Spacer(Modifier.height(8.dp))

                Text(
                    text = event.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${event.date} • ${event.time}",
                    color = Color(0xFFEEEEEE),
                    fontSize = 13.sp,
                    maxLines = 1
                )
                Text(
                    text = event.location,
                    color = Color(0xFFDDDDDD),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RatingBar(rating = event.rating)
                    FilledTonalButton(
                        onClick = onClick,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Book")
                    }
                }
            }
        }
    }
}

@Composable
private fun SmallPill(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(Color(0x88000000))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun RatingBar(rating: Double, max: Int = 5) {
    val fullStars = rating.toInt().coerceIn(0, max)
    val half = ((rating * 2).roundToInt() % 2 == 1) && fullStars < max
    Row(verticalAlignment = Alignment.CenterVertically) {
        repeat(fullStars) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0xFFFFD54F),
                modifier = Modifier.size(16.dp)
            )
        }
        if (half) {
            // Half star visual hack: faded star
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0x80FFD54F),
                modifier = Modifier.size(16.dp)
            )
        }
        repeat(max - fullStars - if (half) 1 else 0) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0x40FFFFFF),
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(Modifier.width(6.dp))
        Text(
            text = "%.1f".format(rating),
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// ---------- Preview ----------

@Preview(showBackground = true)
@Composable
fun ShowboardScreenPreview() {
    ShowboardScreen(rememberNavController())
}
