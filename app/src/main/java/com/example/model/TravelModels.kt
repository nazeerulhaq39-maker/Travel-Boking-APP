package com.example.model

import androidx.annotation.DrawableRes
import com.example.R

data class Destination(
    val id: String,
    val title: String,
    val location: String,
    val country: String,
    val rating: Double,
    val reviewCount: Int,
    val pricePerNight: String,
    @DrawableRes val imageRes: Int,
    val tags: List<String>,
    val description: String,
    val highlights: List<String>,
    val isFeatured: Boolean = false,
    val isCurated: Boolean = true
)

enum class BookingType {
    FLIGHT, HOTEL, EXPERIENCE, CHAUFFEUR
}

data class BookingItem(
    val id: String,
    val type: BookingType,
    val title: String,
    val subtitle: String,
    val date: String,
    val time: String,
    val status: String,
    val referenceCode: String,
    val price: String,
    val departureAirport: String? = null,
    val arrivalAirport: String? = null,
    val flightNumber: String? = null,
    val seat: String? = null,
    val hotelRoomType: String? = null,
    val duration: String? = null
)

data class ItineraryActivity(
    val time: String,
    val title: String,
    val description: String,
    val location: String,
    val type: BookingType,
    val isCompleted: Boolean = false
)

data class ItineraryDay(
    val dayNumber: Int,
    val dateText: String,
    val title: String,
    val activities: List<ItineraryActivity>
)

data class UserProfile(
    val name: String,
    val email: String,
    val tier: String,
    val miles: String,
    val passportVerified: Boolean,
    val activeBookings: Int,
    val savedPlaces: Int
)

object TravelData {
    val user = UserProfile(
        name = "Alexander Wright",
        email = "alexander.wright@naso.luxury",
        tier = "NASO Platinum Voyager",
        miles = "124,500 pts",
        passportVerified = true,
        activeBookings = 2,
        savedPlaces = 8
    )

    val activeBookings = listOf(
        BookingItem(
            id = "bk_1",
            type = BookingType.FLIGHT,
            title = "JFK to LHR",
            subtitle = "Departs 09:30 AM",
            date = "Oct 24, 2026",
            time = "09:30 AM - 21:45 PM",
            status = "Confirmed",
            referenceCode = "NS-8924A",
            price = "$2,450",
            departureAirport = "New York (JFK) - Terminal 4",
            arrivalAirport = "London Heathrow (LHR) - Terminal 5",
            flightNumber = "BA 0178 (First Class Suite)",
            seat = "02A (Private Cabin)",
            duration = "7h 15m"
        ),
        BookingItem(
            id = "bk_2",
            type = BookingType.HOTEL,
            title = "The Savoy, London",
            subtitle = "Check-in 15:00 PM",
            date = "Oct 24 - 29, 2026",
            time = "Check-in 15:00 PM",
            status = "Reserved",
            referenceCode = "SVY-99120",
            price = "$1,120 / night",
            hotelRoomType = "River View Deluxe Suite",
            duration = "5 Nights"
        )
    )

    val featuredDestinations = listOf(
        Destination(
            id = "dest_1",
            title = "The Savoy Palace & River Suite",
            location = "London, Strand",
            country = "United Kingdom",
            rating = 4.96,
            reviewCount = 348,
            pricePerNight = "$1,120",
            imageRes = R.drawable.img_luxury_penthouse,
            tags = listOf("River View", "Michelin 3★", "Butler Service"),
            description = "Iconic Edwardian landmark on the north bank of the River Thames, offering peerless English hospitality, historic suites, and legendary cocktail service.",
            highlights = listOf("Private Thames view balcony", "24/7 Dedicated Butler", "Gordon Ramsay Savoy Grill access", "Chauffeur Rolls Royce pickup"),
            isFeatured = true
        ),
        Destination(
            id = "dest_2",
            title = "Dolomiti Alpine Sanctuary",
            location = "Cortina d'Ampezzo",
            country = "Italy",
            rating = 4.98,
            reviewCount = 512,
            pricePerNight = "$1,480",
            imageRes = R.drawable.img_mountain_sunrise,
            tags = listOf("Alpine Vista", "Heated Infinity Pool", "Helipad"),
            description = "Set high in the majestic peaks of the Italian Alps, surrounded by mist-veiled needles and golden sunrise vistas. Experience Michelin gastronomy in the clouds.",
            highlights = listOf("Private Helicopter charter", "Panoramic sauna & thermal bath", "Ski-in / ski-out mountain access", "Wine cellar tasting with Master Sommelier"),
            isFeatured = true
        ),
        Destination(
            id = "dest_3",
            title = "Skyline Penthouse St. Moritz",
            location = "Upper Engadin",
            country = "Switzerland",
            rating = 4.95,
            reviewCount = 280,
            pricePerNight = "$2,100",
            imageRes = R.drawable.img_luxury_penthouse,
            tags = listOf("Penthouse Suite", "Private Spa", "Fireplace"),
            description = "Contemporary architectural marvel overlooking snowcapped alpine valleys with bespoke interior styling and curated art collections.",
            highlights = listOf("Floor-to-ceiling glass salon", "Private chef daily curated menu", "Limousine airport transfer", "Concierge private lodge pass"),
            isFeatured = false
        )
    )

    val itineraryDays = listOf(
        ItineraryDay(
            dayNumber = 1,
            dateText = "Friday, Oct 24",
            title = "Departure & Arrival in London",
            activities = listOf(
                ItineraryActivity(
                    time = "07:00 AM",
                    title = "Chauffeur to JFK Terminal 4",
                    description = "Private Mercedes Maybach pickup at Manhattan residence.",
                    location = "New York, NY",
                    type = BookingType.CHAUFFEUR,
                    isCompleted = true
                ),
                ItineraryActivity(
                    time = "09:30 AM",
                    title = "Flight BA 0178 (JFK ➔ LHR)",
                    description = "Boeing 777-300ER First Class Suite 02A. Gourmet tasting menu onboard.",
                    location = "JFK Airport Gate 12",
                    type = BookingType.FLIGHT,
                    isCompleted = false
                ),
                ItineraryActivity(
                    time = "21:45 PM",
                    title = "Touchdown at London Heathrow",
                    description = "VIP fast-track customs escort & luggage direct to suite.",
                    location = "Heathrow Terminal 5",
                    type = BookingType.FLIGHT,
                    isCompleted = false
                ),
                ItineraryActivity(
                    time = "22:45 PM",
                    title = "Check-in at The Savoy London",
                    description = "River View Suite check-in with champagne welcome.",
                    location = "Strand, London WC2R 0EZ",
                    type = BookingType.HOTEL,
                    isCompleted = false
                )
            )
        ),
        ItineraryDay(
            dayNumber = 2,
            dateText = "Saturday, Oct 25",
            title = "Private Art & Michelin Dinner",
            activities = listOf(
                ItineraryActivity(
                    time = "10:00 AM",
                    title = "Private Curator Tour at Tate Modern",
                    description = "Exclusive before-hours access to modern master exhibits.",
                    location = "Bankside, London",
                    type = BookingType.EXPERIENCE,
                    isCompleted = false
                ),
                ItineraryActivity(
                    time = "19:30 PM",
                    title = "Dinner at Savoy Grill by Gordon Ramsay",
                    description = "Chef's Table reservation with wine pairing.",
                    location = "The Savoy, Strand",
                    type = BookingType.EXPERIENCE,
                    isCompleted = false
                )
            )
        )
    )
}
