package com.meetingsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.meetingsapp.ui.screens.*
import com.meetingsapp.ui.theme.MeetingsAppTheme
import com.meetingsapp.ui.theme.OrangePrimary
import com.meetingsapp.ui.theme.TextPrimary
import com.meetingsapp.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MeetingsAppTheme {
                MeetingsApp()
            }
        }
    }
}

@Composable
fun MeetingsApp() {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    val screensWithBottomNav = listOf(
        Screen.Invitations.route,
        Screen.Calendar.route,
        Screen.Profile.route,
        Screen.Chat.route
    )

    Scaffold(
        bottomBar = {

            if (currentRoute in screensWithBottomNav) {
                BottomNavigationBar(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Screen.Invitations.route,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(Screen.Invitations.route) {
                InvitationsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onMeetingClick = { navController.navigate(Screen.MeetingDetails.route) }
                )
            }

            composable(Screen.Calendar.route) {
                CalendarScreen(
                    onMeetingClick = { navController.navigate(Screen.MeetingDetails.route) }
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Chat.route) {
                TeamChatScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.NewMeeting.route) {
                NewMeetingScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onSave = { navController.popBackStack() }
                )
            }

            composable(Screen.MeetingDetails.route) {
                MeetingDetailsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onCancelParticipation = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    currentRoute: String?
) {
    NavigationBar(
        containerColor = Color(0xFF1A1A1A),
        tonalElevation = 8.dp
    ) {
        bottomNavItems.forEach { item ->
            val isSelected = currentRoute == item.route
            
            NavigationBarItem(
                selected = isSelected,
                onClick = {

                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {

                            popUpTo(Screen.Invitations.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    if (isSelected) {

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(OrangePrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                item.icon,
                                contentDescription = item.label,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    } else {

                        Icon(
                            item.icon,
                            contentDescription = item.label,
                            tint = TextSecondary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                label = {
                    Text(
                        text = item.label,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) OrangePrimary else TextSecondary
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

sealed class Screen(val route: String) {
    object Invitations : Screen("invitations")
    object Calendar : Screen("calendar")
    object Profile : Screen("profile")
    object Chat : Screen("chat")
    object NewMeeting : Screen("new_meeting")
    object MeetingDetails : Screen("meeting_details")
}

data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Invitations.route, Icons.Default.Notifications, "Встречи"),
    BottomNavItem(Screen.Calendar.route, Icons.Default.CalendarToday, "Календарь"),
    BottomNavItem(Screen.Chat.route, Icons.Default.Chat, "Чат"),
    BottomNavItem(Screen.Profile.route, Icons.Default.Person, "Профиль")
)
