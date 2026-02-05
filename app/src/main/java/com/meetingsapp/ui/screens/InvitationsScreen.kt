package com.meetingsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.meetingsapp.model.*
import com.meetingsapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvitationsScreen(
    onNavigateBack: () -> Unit = {},
    onMeetingClick: (Meeting) -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf(MeetingFilter.ALL) }

    val meetings = remember {
        listOf(
            Meeting(
                id = "1",
                title = "Синк команды по фронту",
                description = "Обсуждение прогресса",
                date = "Пт, 17 янв",
                time = "14:00 - 15:00",
                location = "Конференц-зал А",
                organizer = User("mk", "Марк Козлов", "Team Lead", AvatarBlue, "МК"),
                participants = listOf(),
                status = MeetingStatus.NEW,
                type = MeetingType.STANDUP
            ),
            Meeting(
                id = "2",
                title = "Брейншторм по архитектуре",
                description = "Обсуждение структуры",
                date = "Сб, 18 янв",
                time = "10:00 - 11:00",
                location = "Онлайн • Google Meet",
                organizer = User("as", "Алёна Смирнова", "UI/UX Designer", AvatarGreen, "АС"),
                participants = listOf(),
                status = MeetingStatus.NEW,
                type = MeetingType.BRAINSTORM
            ),
            Meeting(
                id = "3",
                title = "Рефлексия спринта",
                description = "Итоги спринта",
                date = "Чт, 16 янв",
                time = "17:00 - 18:00",
                location = "Конференц-зал B",
                organizer = User("dn", "Даша Некрасова", "Backend Developer", AvatarPink, "ДН"),
                participants = listOf(),
                status = MeetingStatus.ACCEPTED,
                type = MeetingType.REVIEW
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Приглашения", fontWeight = FontWeight.Bold) },
                actions = {
                    Surface(
                        shape = CircleShape,
                        color = OrangePrimary,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = "Создать",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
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
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(MeetingFilter.values()) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = {
                            Text(
                                text = filter.label,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (filter) {
                                MeetingFilter.ALL -> OrangePrimary
                                MeetingFilter.NEW -> StatusNew
                                MeetingFilter.ACCEPTED -> StatusAccepted
                                MeetingFilter.DECLINED -> StatusDeclined
                            },
                            selectedLabelColor = Color.White,
                            containerColor = BackgroundCard,
                            labelColor = TextSecondary
                        )
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(meetings) { meeting ->
                    MeetingInvitationCard(
                        meeting = meeting,
                        onAccept = {  },
                        onDecline = {  },
                        onClick = { onMeetingClick(meeting) }
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun MeetingInvitationCard(
    meeting: Meeting,
    onAccept: () -> Unit,
    onDecline: () -> Unit,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = BackgroundCard,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = meeting.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                if (meeting.status == MeetingStatus.NEW) {
                    Surface(
                        color = StatusNew,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "НОВОЕ",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                } else if (meeting.status == MeetingStatus.ACCEPTED) {
                    Surface(
                        color = StatusAccepted,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "ПРИНЯТО",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Schedule,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${meeting.date} • ${meeting.time}",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = meeting.location,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(meeting.organizer.avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = meeting.organizer.initials,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "От: ${meeting.organizer.name}",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            if (meeting.status == MeetingStatus.NEW) {
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onAccept,
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StatusAccepted.copy(alpha = 0.2f)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint = StatusAccepted,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "Принять",
                            color = StatusAccepted,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }

                    Button(
                        onClick = onDecline,
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StatusDeclined.copy(alpha = 0.2f)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = null,
                            tint = StatusDeclined,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "Отклонить",
                            color = StatusDeclined,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

enum class MeetingFilter(val label: String) {
    ALL("Все"),
    NEW("Новые"),
    ACCEPTED("Принято"),
    DECLINED("Отклонено")
}