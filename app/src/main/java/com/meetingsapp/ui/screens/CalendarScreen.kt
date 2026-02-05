package com.meetingsapp.ui.screens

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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.meetingsapp.model.Meeting
import com.meetingsapp.model.MeetingStatus
import com.meetingsapp.model.MeetingType
import com.meetingsapp.model.User
import com.meetingsapp.ui.theme.*

data class CalendarDay(
    val day: Int,
    val dayOfWeek: String,
    val isSelected: Boolean = false,
    val hasEvents: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    onMeetingClick: (Meeting) -> Unit = {}
) {
    var selectedView by remember { mutableStateOf(CalendarView.WEEK) }
    var currentMonth by remember { mutableStateOf("Январь 2026") }

    val weekDays = listOf("ПН", "ВТ", "СР", "ЧТ", "ПТ", "СБ", "ВС")

    val calendarDays = remember {
        listOf(
            CalendarDay(13, "ПН"),
            CalendarDay(14, "ВТ"),
            CalendarDay(15, "СР", hasEvents = true),
            CalendarDay(16, "ЧТ", hasEvents = true),
            CalendarDay(17, "ПТ", isSelected = true, hasEvents = true),
            CalendarDay(18, "СБ", hasEvents = true),
            CalendarDay(19, "ВС")
        )
    }

    val timeSlots = remember {
        (8..18).map { hour ->
            String.format("%02d:00", hour)
        }
    }

    val meetings = remember {
        listOf(
            CalendarMeeting(
                meeting = Meeting(
                    id = "1",
                    title = "Брейншторм по архитектуре",
                    description = "",
                    date = "Пт, 17 янв",
                    time = "10:00 - 11:00",
                    location = "",
                    organizer = User("", "", "", AvatarGreen, ""),
                    participants = listOf(),
                    status = MeetingStatus.NEW,
                    type = MeetingType.BRAINSTORM
                ),
                startTime = 10,
                duration = 1
            ),
            CalendarMeeting(
                meeting = Meeting(
                    id = "2",
                    title = "Синк команды по фронту",
                    description = "",
                    date = "Пт, 17 янв",
                    time = "14:00 - 15:00",
                    location = "",
                    organizer = User("", "", "", AvatarOrange, ""),
                    participants = listOf(),
                    status = MeetingStatus.NEW,
                    type = MeetingType.STANDUP
                ),
                startTime = 14,
                duration = 2
            ),
            CalendarMeeting(
                meeting = Meeting(
                    id = "3",
                    title = "Рефлексия спринта",
                    description = "",
                    date = "Пт, 17 янв",
                    time = "17:00 - 18:00",
                    location = "",
                    organizer = User("", "", "", AvatarGreen, ""),
                    participants = listOf(),
                    status = MeetingStatus.ACCEPTED,
                    type = MeetingType.REVIEW
                ),
                startTime = 17,
                duration = 1
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(onClick = {  }) {
                            Icon(
                                Icons.Default.ChevronLeft,
                                contentDescription = "Назад",
                                tint = TextPrimary
                            )
                        }
                        Text(
                            text = currentMonth,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center
                        )
                        IconButton(onClick = {  }) {
                            Icon(
                                Icons.Default.ChevronRight,
                                contentDescription = "Вперёд",
                                tint = TextPrimary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundDark,
                    titleContentColor = TextPrimary
                )
            )
        },
        containerColor = BackgroundDark
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalendarView.values().forEach { view ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = if (selectedView == view) OrangePrimary else BackgroundCard,
                        shape = RoundedCornerShape(8.dp),
                        onClick = { selectedView = view }
                    ) {
                        Text(
                            text = view.label,
                            modifier = Modifier.padding(vertical = 8.dp),
                            textAlign = TextAlign.Center,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedView == view) Color.White else TextSecondary
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                weekDays.forEach { day ->
                    Text(
                        text = day,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(40.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(calendarDays) { day ->
                    CalendarDayItem(day = day)
                }
            }

            Divider(
                color = BorderColor,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Box(modifier = Modifier.fillMaxSize()) {
                Row(modifier = Modifier.fillMaxSize()) {

                    LazyColumn(
                        modifier = Modifier.width(60.dp),
                        verticalArrangement = Arrangement.spacedBy(0.dp)
                    ) {
                        items(timeSlots) { time ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(60.dp)
                                    .padding(end = 8.dp),
                                contentAlignment = Alignment.TopEnd
                            ) {
                                Text(
                                    text = time,
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {

                        LazyColumn {
                            items(timeSlots) {
                                Divider(
                                    color = BorderColor.copy(alpha = 0.3f),
                                    modifier = Modifier.padding(vertical = 30.dp)
                                )
                            }
                        }

                        meetings.forEach { calendarMeeting ->
                            CalendarEventCard(
                                meeting = calendarMeeting,
                                onClick = { onMeetingClick(calendarMeeting.meeting) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalendarDayItem(day: CalendarDay) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(40.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(
                    if (day.isSelected) OrangePrimary else Color.Transparent
                )
                .border(
                    width = if (day.hasEvents && !day.isSelected) 1.dp else 0.dp,
                    color = OrangePrimary,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day.day.toString(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (day.isSelected) Color.White else TextPrimary
            )
        }
        
        if (day.hasEvents && !day.isSelected) {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(OrangePrimary)
            )
        }
    }
}

@Composable
fun BoxScope.CalendarEventCard(
    meeting: CalendarMeeting,
    onClick: () -> Unit
) {
    val topOffset = (meeting.startTime - 8) * 60
    val height = meeting.duration * 60
    
    val backgroundColor = when (meeting.meeting.type) {
        MeetingType.STANDUP -> MeetingBrown
        MeetingType.BRAINSTORM -> MeetingBrown
        MeetingType.REVIEW -> MeetingGreen
    }

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(height.dp)
            .padding(horizontal = 8.dp)
            .offset(y = topOffset.dp),
        color = backgroundColor,
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            Text(
                text = meeting.meeting.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = meeting.meeting.time,
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

enum class CalendarView(val label: String) {
    DAY("День"),
    WEEK("Неделя"),
    MONTH("Месяц")
}

data class CalendarMeeting(
    val meeting: Meeting,
    val startTime: Int,
    val duration: Int
)
