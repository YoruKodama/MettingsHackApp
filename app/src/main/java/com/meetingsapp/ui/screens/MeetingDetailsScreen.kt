package com.meetingsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.meetingsapp.model.*
import com.meetingsapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeetingDetailsScreen(
    onNavigateBack: () -> Unit = {},
    onCancelParticipation: () -> Unit = {}
) {

    val meeting = remember {
        Meeting(
            id = "1",
            title = "Синк команды по фронту",
            description = "Обсуждение прогресса и план на неделю",
            date = "Пт, 17 января",
            time = "14:00 - 15:00",
            location = "Конференц-зал А",
            organizer = User(
                "mk",
                "Марк Козлов (Team Lead)",
                "Team Lead",
                AvatarBlue,
                "МК"
            ),
            participants = listOf(
                Participant(
                    User("mk", "Марк Козлов", "Team Lead • Организатор", AvatarBlue, "МК"),
                    ParticipantStatus.ORGANIZER
                ),
                Participant(
                    User("yr", "Юрий Ринтиков", "Android Developer • Вы", AvatarOrange, "ЮР"),
                    ParticipantStatus.ACCEPTED
                ),
                Participant(
                    User("as", "Алёна Смирнова", "UI/UX Designer", AvatarGreen, "АС"),
                    ParticipantStatus.ACCEPTED
                ),
                Participant(
                    User("dn", "Даша Некрасова", "Backend Developer", AvatarPink, "ДН"),
                    ParticipantStatus.PENDING
                )
            ),
            status = MeetingStatus.ACCEPTED,
            type = MeetingType.STANDUP
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали встречи", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {  }) {
                        Icon(
                            Icons.Default.MoreVert,
                            contentDescription = "Больше",
                            tint = TextPrimary
                        )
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
                .verticalScroll(rememberScrollState())
        ) {

            Surface(
                color = StatusAccepted.copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = StatusAccepted,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Вы приняли",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = StatusAccepted
                    )
                }
            }

            Column(
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                Text(
                    text = meeting.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = meeting.description,
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Surface(
                color = BackgroundCard,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    MeetingDetailRow(
                        icon = Icons.Default.Schedule,
                        label = "ДАТА И ВРЕМЯ",
                        value = "${meeting.date} • ${meeting.time}"
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = BorderColor)
                    Spacer(modifier = Modifier.height(16.dp))

                    MeetingDetailRow(
                        icon = Icons.Default.LocationOn,
                        label = "МЕСТО",
                        value = meeting.location
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = BorderColor)
                    Spacer(modifier = Modifier.height(16.dp))

                    MeetingDetailRow(
                        icon = Icons.Default.Person,
                        label = "ОРГАНИЗАТОР",
                        value = meeting.organizer.name
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Участники (${meeting.participants.size})",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )

            meeting.participants.forEach { participant ->
                ParticipantDetailItem(participant = participant)
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onCancelParticipation,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = StatusDeclined.copy(alpha = 0.2f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    "Отменить участие",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = StatusDeclined
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun MeetingDetailRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(IconBackground),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = OrangePrimary,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        }
    }
}

@Composable
fun ParticipantDetailItem(
    participant: Participant
) {
    Surface(
        color = BackgroundCard,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(participant.user.avatarColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = participant.user.initials,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = participant.user.name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = participant.user.position,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            Surface(
                color = when (participant.status) {
                    ParticipantStatus.ORGANIZER -> OrangePrimary
                    ParticipantStatus.ACCEPTED -> StatusAccepted
                    ParticipantStatus.DECLINED -> StatusDeclined
                    ParticipantStatus.PENDING -> StatusPending
                },
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = when (participant.status) {
                        ParticipantStatus.ORGANIZER -> "Организатор"
                        ParticipantStatus.ACCEPTED -> "Принято"
                        ParticipantStatus.DECLINED -> "Отклонено"
                        ParticipantStatus.PENDING -> "Ожидание"
                    },
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}
