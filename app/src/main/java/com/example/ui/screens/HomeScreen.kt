package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.model.*
import com.example.ui.components.NasoLogoBadge
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToSplash: () -> Unit,
    onNavigateToOnboarding: (Int) -> Unit
) {
    var currentTab by remember { mutableIntStateOf(0) }
    var selectedDestination by remember { mutableStateOf<Destination?>(null) }
    var selectedBooking by remember { mutableStateOf<BookingItem?>(null) }
    var showBookingSuccess by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier.navigationBarsPadding()
            ) {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    icon = { Icon(if (currentTab == 0) Icons.Filled.Explore else Icons.Outlined.Explore, "Explore") },
                    label = { Text("Explore") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = NasoNavy,
                        selectedTextColor = NasoNavy,
                        indicatorColor = Color(0xFFE2E8F0)
                    )
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    icon = { Icon(if (currentTab == 1) Icons.Filled.ConfirmationNumber else Icons.Outlined.ConfirmationNumber, "Bookings") },
                    label = { Text("Bookings") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = NasoNavy,
                        selectedTextColor = NasoNavy,
                        indicatorColor = Color(0xFFE2E8F0)
                    )
                )
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { currentTab = 2 },
                    icon = { Icon(if (currentTab == 2) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth, "Itinerary") },
                    label = { Text("Itinerary") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = NasoNavy,
                        selectedTextColor = NasoNavy,
                        indicatorColor = Color(0xFFE2E8F0)
                    )
                )
                NavigationBarItem(
                    selected = currentTab == 3,
                    onClick = { currentTab = 3 },
                    icon = { Icon(if (currentTab == 3) Icons.Filled.Person else Icons.Outlined.Person, "Profile") },
                    label = { Text("Profile") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = NasoNavy,
                        selectedTextColor = NasoNavy,
                        indicatorColor = Color(0xFFE2E8F0)
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(NasoBackground)
                .padding(innerPadding)
        ) {
            when (currentTab) {
                0 -> ExploreTabContent(
                    onSelectDestination = { selectedDestination = it },
                    onOpenBooking = { selectedBooking = it },
                    onNavigateToSplash = onNavigateToSplash,
                    onNavigateToOnboarding = onNavigateToOnboarding
                )
                1 -> BookingsTabContent(
                    onSelectBooking = { selectedBooking = it }
                )
                2 -> ItineraryTabContent()
                3 -> ProfileTabContent(
                    onNavigateToSplash = onNavigateToSplash,
                    onNavigateToOnboarding = onNavigateToOnboarding
                )
            }

            // Destination Booking Details Dialog
            selectedDestination?.let { dest ->
                DestinationDetailDialog(
                    destination = dest,
                    onDismiss = { selectedDestination = null },
                    onBookNow = {
                        selectedDestination = null
                        showBookingSuccess = true
                    }
                )
            }

            // Booking Voucher Dialog
            selectedBooking?.let { booking ->
                BookingVoucherDialog(
                    booking = booking,
                    onDismiss = { selectedBooking = null }
                )
            }

            if (showBookingSuccess) {
                AlertDialog(
                    onDismissRequest = { showBookingSuccess = false },
                    confirmButton = {
                        Button(
                            onClick = { showBookingSuccess = false },
                            colors = ButtonDefaults.buttonColors(containerColor = NasoNavy)
                        ) {
                            Text("View in Itinerary")
                        }
                    },
                    title = { Text("Reservation Confirmed!", fontWeight = FontWeight.Bold, color = NasoNavy) },
                    text = { Text("Your bespoke itinerary and concierge confirmation have been added to your NASO Voyager account.") },
                    shape = RoundedCornerShape(20.dp),
                    containerColor = Color.White
                )
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Explore Tab
// -------------------------------------------------------------------------------------------------
@Composable
fun ExploreTabContent(
    onSelectDestination: (Destination) -> Unit,
    onOpenBooking: (BookingItem) -> Unit,
    onNavigateToSplash: () -> Unit,
    onNavigateToOnboarding: (Int) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All Stays") }
    val categories = listOf("All Stays", "Curated Villas", "Alpine Retreats", "Private Islands", "Michelin Stays")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Top Brand Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(top = 16.dp, start = 20.dp, end = 20.dp, bottom = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NasoLogoBadge(size = 36.dp, cornerRadius = 8.dp, elevation = 2.dp)
                        Column {
                            Text(
                                text = "NASO",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = NasoNavy,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Voyager Edition",
                                fontSize = 11.sp,
                                color = NasoGoldDark,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    // User Profile Avatar (Image 2)
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .border(2.dp, NasoGold, CircleShape)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_user_avatar),
                            contentDescription = "User Avatar",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Welcome back, Alexander",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = NasoTextPrimary
                )
                Text(
                    text = "Where will your journey take you next?",
                    fontSize = 14.sp,
                    color = NasoTextSecondary
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search luxury stays, flights & experiences...") },
                    leadingIcon = { Icon(Icons.Filled.Search, "Search", tint = NasoNavy) },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = NasoSurfaceVariant,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = NasoNavy
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }

        // Fast screen previews bar
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                shape = RoundedCornerShape(16.dp),
                color = NasoNavy
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "DESIGN PREVIEW SELECTOR",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = NasoGold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Jump to specific prototype screens:",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onNavigateToSplash,
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.horizontalGradient(listOf(Color.White.copy(alpha = 0.5f), Color.White.copy(alpha = 0.5f)))),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp)
                        ) {
                            Text("Splash", fontSize = 11.sp)
                        }
                        OutlinedButton(
                            onClick = { onNavigateToOnboarding(0) },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.horizontalGradient(listOf(Color.White.copy(alpha = 0.5f), Color.White.copy(alpha = 0.5f)))),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp)
                        ) {
                            Text("Screen 1", fontSize = 11.sp)
                        }
                        OutlinedButton(
                            onClick = { onNavigateToOnboarding(1) },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.horizontalGradient(listOf(Color.White.copy(alpha = 0.5f), Color.White.copy(alpha = 0.5f)))),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp)
                        ) {
                            Text("Screen 2", fontSize = 11.sp)
                        }
                        OutlinedButton(
                            onClick = { onNavigateToOnboarding(2) },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.horizontalGradient(listOf(Color.White.copy(alpha = 0.5f), Color.White.copy(alpha = 0.5f)))),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp)
                        ) {
                            Text("Screen 3", fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Active Trip Live Banner (Matching Image 7 layout)
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Upcoming Itinerary",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NasoTextPrimary
                    )
                    Text(
                        text = "2 Days Left",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NasoGoldDark
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                TravelData.activeBookings.forEach { booking ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onOpenBooking(booking) },
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(
                                        if (booking.type == BookingType.FLIGHT) NasoNavy else NasoBronze,
                                        RoundedCornerShape(12.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (booking.type == BookingType.FLIGHT) Icons.Filled.AirplanemodeActive else Icons.Filled.Hotel,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = booking.title,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NasoTextPrimary
                                )
                                Text(
                                    text = booking.subtitle,
                                    fontSize = 13.sp,
                                    color = NasoTextSecondary
                                )
                            }

                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "View",
                                tint = NasoTextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        // Categories Row
        item {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    text = "Curated Collections",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NasoTextPrimary,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        val isSelected = category == selectedCategory
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = category },
                            label = { Text(category, fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = NasoNavy,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White,
                                labelColor = NasoTextSecondary
                            ),
                            shape = RoundedCornerShape(20.dp)
                        )
                    }
                }
            }
        }

        // Featured Destinations Cards
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Handpicked Stays & Retreats",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NasoTextPrimary,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        items(TravelData.featuredDestinations) { dest ->
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .clickable { onSelectDestination(dest) }
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) {
                        Image(
                            painter = painterResource(id = dest.imageRes),
                            contentDescription = dest.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        // Price tag
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(12.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = NasoNavy.copy(alpha = 0.88f)
                        ) {
                            Text(
                                text = "${dest.pricePerNight} / night",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }

                        // Rating badge
                        Surface(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp),
                            shape = RoundedCornerShape(10.dp),
                            color = Color.White.copy(alpha = 0.95f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Star, null, tint = NasoGold, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${dest.rating}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NasoTextPrimary
                                )
                            }
                        }
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = dest.title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = NasoTextPrimary
                        )
                        Text(
                            text = "${dest.location}, ${dest.country}",
                            fontSize = 13.sp,
                            color = NasoTextSecondary
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            dest.tags.forEach { tag ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = NasoSurfaceVariant
                                ) {
                                    Text(
                                        text = tag,
                                        fontSize = 11.sp,
                                        color = NasoTextSecondary,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Bookings Tab Content
// -------------------------------------------------------------------------------------------------
@Composable
fun BookingsTabContent(
    onSelectBooking: (BookingItem) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "My Reservations",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = NasoTextPrimary
            )
            Text(
                text = "Live confirmed flights and luxury hotel passes",
                fontSize = 14.sp,
                color = NasoTextSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))
        }

        items(TravelData.activeBookings) { booking ->
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectBooking(booking) }
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (booking.type == BookingType.FLIGHT) Color(0xFFEFF6FF) else Color(0xFFFEF3C7)
                        ) {
                            Text(
                                text = if (booking.type == BookingType.FLIGHT) "FIRST CLASS FLIGHT" else "5★ LUXURY HOTEL",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (booking.type == BookingType.FLIGHT) NasoNavy else NasoBronze,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = NasoSuccess.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = booking.status,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = NasoSuccess,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = booking.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NasoTextPrimary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Schedule: ${booking.date} • ${booking.time}",
                        fontSize = 13.sp,
                        color = NasoTextSecondary
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = NasoDivider)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Ref: ${booking.referenceCode}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NasoNavy
                        )

                        Text(
                            text = "View Digital Voucher ➔",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NasoNavyLight
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Itinerary Tab Content
// -------------------------------------------------------------------------------------------------
@Composable
fun ItineraryTabContent() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "London Journey",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = NasoTextPrimary
            )
            Text(
                text = "Interactive chronological travel schedule",
                fontSize = 14.sp,
                color = NasoTextSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))
        }

        items(TravelData.itineraryDays) { day ->
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Day ${day.dayNumber}: ${day.dateText}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NasoNavy
                    )
                    Text(
                        text = day.title,
                        fontSize = 13.sp,
                        color = NasoTextSecondary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    day.activities.forEachIndexed { index, act ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(if (act.isCompleted) NasoSuccess else NasoGold, CircleShape)
                                )
                                if (index < day.activities.size - 1) {
                                    Box(
                                        modifier = Modifier
                                            .width(2.dp)
                                            .height(48.dp)
                                            .background(Color(0xFFE2E8F0))
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = act.time,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NasoNavy
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = act.title,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = NasoTextPrimary
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = act.description,
                                    fontSize = 12.sp,
                                    color = NasoTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Profile Tab Content
// -------------------------------------------------------------------------------------------------
@Composable
fun ProfileTabContent(
    onNavigateToSplash: () -> Unit,
    onNavigateToOnboarding: (Int) -> Unit
) {
    val user = TravelData.user

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Profile Card (Matching Image 2 portrait)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .border(3.dp, NasoGold, CircleShape)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_user_avatar),
                            contentDescription = "User Avatar",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = user.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = NasoTextPrimary
                    )

                    Text(
                        text = user.tier,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NasoGoldDark
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(user.miles, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NasoNavy)
                            Text("Miles Balance", fontSize = 12.sp, color = NasoTextSecondary)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${user.activeBookings}", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NasoNavy)
                            Text("Active Trips", fontSize = 12.sp, color = NasoTextSecondary)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${user.savedPlaces}", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NasoNavy)
                            Text("Saved Stays", fontSize = 12.sp, color = NasoTextSecondary)
                        }
                    }
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Replay Design Flow", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NasoNavy)
                    Spacer(modifier = Modifier.height(10.dp))
                    TextButton(onClick = onNavigateToSplash, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("View Splash Screen (Image 3)", color = NasoTextPrimary)
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = NasoNavy)
                        }
                    }
                    TextButton(onClick = { onNavigateToOnboarding(0) }, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("View Onboarding 1: Discover (Image 5)", color = NasoTextPrimary)
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = NasoNavy)
                        }
                    }
                    TextButton(onClick = { onNavigateToOnboarding(1) }, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("View Onboarding 2: Book (Image 9)", color = NasoTextPrimary)
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = NasoNavy)
                        }
                    }
                    TextButton(onClick = { onNavigateToOnboarding(2) }, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("View Onboarding 3: Organize (Image 7)", color = NasoTextPrimary)
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = NasoNavy)
                        }
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Destination Detail Dialog
// -------------------------------------------------------------------------------------------------
@Composable
fun DestinationDetailDialog(
    destination: Destination,
    onDismiss: () -> Unit,
    onBookNow: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                ) {
                    Image(
                        painter = painterResource(id = destination.imageRes),
                        contentDescription = destination.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = destination.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NasoTextPrimary
                )
                Text(
                    text = "${destination.location}, ${destination.country}",
                    fontSize = 13.sp,
                    color = NasoTextSecondary
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = destination.description,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    color = NasoTextSecondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Rate", fontSize = 11.sp, color = NasoTextMuted)
                        Text(destination.pricePerNight, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = NasoNavy)
                    }

                    Button(
                        onClick = onBookNow,
                        colors = ButtonDefaults.buttonColors(containerColor = NasoNavy),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text("Reserve Experience")
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Digital Voucher Dialog
// -------------------------------------------------------------------------------------------------
@Composable
fun BookingVoucherDialog(
    booking: BookingItem,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Digital Boarding Pass", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NasoNavy)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, null)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = NasoSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(booking.title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = NasoTextPrimary)
                        Text(booking.subtitle, fontSize = 13.sp, color = NasoTextSecondary)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Confirmation Code: ${booking.referenceCode}", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = NasoNavy)
                        Text("Date: ${booking.date}", fontSize = 12.sp, color = NasoTextSecondary)
                        booking.seat?.let { Text("Seat / Suite: $it", fontSize = 12.sp, color = NasoTextSecondary) }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = NasoNavy),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Close Pass")
                }
            }
        }
    }
}
