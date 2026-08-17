package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.NasoBronze
import com.example.ui.theme.NasoNavy
import com.example.ui.theme.NasoTextPrimary
import com.example.ui.theme.NasoTextSecondary

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun OnboardingScreen(
    initialPage: Int = 0,
    onComplete: () -> Unit
) {
    var currentPage by remember { mutableIntStateOf(initialPage) }

    AnimatedContent(
        targetState = currentPage,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "onboarding_step"
    ) { page ->
        when (page) {
            0 -> OnboardingStep1(
                onNext = { currentPage = 1 },
                onSkip = onComplete
            )
            1 -> OnboardingStep2(
                onNext = { currentPage = 2 },
                onSkip = onComplete
            )
            else -> OnboardingStep3(
                onGetStarted = onComplete
            )
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Step 1: Discover the World (Matching Image 5.png)
// -------------------------------------------------------------------------------------------------
@Composable
fun OnboardingStep1(
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Full background mountain image
        Image(
            painter = painterResource(id = R.drawable.img_mountain_sunrise),
            contentDescription = "Mountain Vista",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Bottom floating card
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 36.dp)
                .shadow(16.dp, RoundedCornerShape(24.dp), ambientColor = Color(0x1F000000), spotColor = Color(0x2E000000)),
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFFFAFAFD)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 26.dp)
            ) {
                Text(
                    text = "Discover the World",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = NasoTextPrimary
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Explore curated destinations and uncover hidden gems tailored to your sophisticated taste.",
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = NasoTextSecondary
                )

                Spacer(modifier = Modifier.height(28.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Indicator: [▬] [•] [•]
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(5.dp)
                                .background(NasoNavy, RoundedCornerShape(3.dp))
                        )
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(Color(0xFFCBD5E1), CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(Color(0xFFCBD5E1), CircleShape)
                        )
                    }

                    // Skip & Next Button
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Skip",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF334155),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onSkip() }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        )

                        Button(
                            onClick = onNext,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NasoNavy,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Next",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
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
// Step 2: Book With Ease (Matching Image 9.png)
// -------------------------------------------------------------------------------------------------
@Composable
fun OnboardingStep2(
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFC))
            .navigationBarsPadding()
    ) {
        // Upper Penthouse Image Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.3f)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_luxury_penthouse),
                contentDescription = "Penthouse Suite",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp)),
                contentScale = ContentScale.Crop
            )
        }

        // Bottom Info & Controls Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.0f)
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Book With Ease",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = NasoTextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Search and book flights and hotels\nfrom one app.",
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = NasoTextSecondary,
                    textAlign = TextAlign.Center
                )
            }

            // Indicator [•] [▬] [•]
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFFCBD5E1), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(5.dp)
                        .background(NasoNavy, RoundedCornerShape(3.dp))
                )
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFFCBD5E1), CircleShape)
                )
            }

            // Buttons
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NasoNavy,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text(
                        text = "Next",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Skip",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF334155),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onSkip() }
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }
    }
}

// -------------------------------------------------------------------------------------------------
// Step 3: Organize Your Journey (Matching Image 7.png)
// -------------------------------------------------------------------------------------------------
@Composable
fun OnboardingStep3(
    onGetStarted: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFC))
            .padding(top = 16.dp, start = 20.dp, end = 20.dp, bottom = 28.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Card with Woman & Overlaid Booking Chips
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.3f)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = R.drawable.img_travel_woman),
                    contentDescription = "Traveler planning",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Overlaid Booking Chips at bottom of card
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Chip 1: JFK to LHR
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF1F3F7),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(NasoNavy, RoundedCornerShape(10.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AirplanemodeActive,
                                    contentDescription = "Flight",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = "JFK to LHR",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NasoTextPrimary
                                )
                                Text(
                                    text = "Departs 09:30 AM",
                                    fontSize = 12.sp,
                                    color = NasoTextSecondary
                                )
                            }
                        }
                    }

                    // Chip 2: The Savoy, London
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF1F3F7),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(NasoBronze, RoundedCornerShape(10.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Hotel,
                                    contentDescription = "Hotel",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = "The Savoy, London",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NasoTextPrimary
                                )
                                Text(
                                    text = "Check-in 15:00 PM",
                                    fontSize = 12.sp,
                                    color = NasoTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom Info & "Get Started" Button
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.9f)
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Organize Your\nJourney",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = NasoTextPrimary,
                    textAlign = TextAlign.Center,
                    lineHeight = 28.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Keep bookings, travel plans, and\nyour complete itinerary in one\nseamless view.",
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = NasoTextSecondary,
                    textAlign = TextAlign.Center
                )
            }

            // Indicator [•] [•] [▬]
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFFCBD5E1), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFFCBD5E1), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(5.dp)
                        .background(NasoNavy, RoundedCornerShape(3.dp))
                )
            }

            Button(
                onClick = onGetStarted,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NasoNavy,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Get Started",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
