package com.meetingsapp.ui.screens

import androidx.compose.foundation.background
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
import com.meetingsapp.model.ChatMessage
import com.meetingsapp.model.User
import com.meetingsapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamChatScreen(
    onNavigateBack: () -> Unit = {}
) {
    var messageText by remember { mutableStateOf("") }

    val teamMembers = remember {
        listOf(
            User("you", "Вы", "", AvatarOrange, "Вы"),
            User("as", "Алёна С", "", AvatarGreen, "АС"),
            User("mk", "Марк К", "", AvatarBlue, "МК"),
            User("dn", "Даша Н", "", AvatarPink, "ДН"),
            User("kr", "Кирилл", "", StatusDeclined, "КР")
        )
    }

    val messages = remember {
        listOf(
            ChatMessage(
                "1",
                User("as", "Алёна С.", "", AvatarGreen, "АС"),
                "Привет всем! Кто работает над навигацией сегодня?",
                "10:23",
                false
            ),
            ChatMessage(
                "2",
                User("you", "Вы", "", AvatarOrange, "Вы"),
                "Я работаю над экраном главной. Почти закончил навигацию между табами 🚀",
                "10:25",
                true
            ),
            ChatMessage(
                "3",
                User("dn", "Даша Н.", "", AvatarPink, "ДН"),
                "Отлично! Я закончу бекенд для регистрации к вечеру, можем тестить вместе.",
                "10:27",
                false
            ),
            ChatMessage(
                "4",
                User("mk", "Марк К.", "", AvatarBlue, "МК"),
                "Можете запушить дизайны в Figma? Буду смотреть параллельно.",
                "10:31",
                false
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(OrangePrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "T33",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "MeetingsApp",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(StatusAccepted)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "4 в сети",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                },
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
                            Icons.Default.Search,
                            contentDescription = "Поиск",
                            tint = TextPrimary
                        )
                    }
                    IconButton(onClick = {  }) {
                        Icon(
                            Icons.Default.MoreVert,
                            contentDescription = "Ещё",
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
        ) {

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(teamMembers) { member ->
                    TeamMemberChip(user = member)
                }
            }

            Divider(color = BorderColor)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = BackgroundCard,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "сегодня, 14 янв",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    ChatMessageItem(message = message)
                }
            }

            Surface(
                color = BackgroundCard,
                tonalElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {  },
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(IconBackground)
                    ) {
                        Icon(
                            Icons.Default.CameraAlt,
                            contentDescription = "Вложения",
                            tint = TextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text(
                                "Сообщение...",
                                color = TextSecondary
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = BackgroundCardDarker,
                            unfocusedContainerColor = BackgroundCardDarker,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    IconButton(
                        onClick = {  },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(OrangePrimary),
                        enabled = messageText.isNotBlank()
                    ) {
                        Icon(
                            Icons.Default.Send,
                            contentDescription = "Отправить",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TeamMemberChip(user: User) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(user.avatarColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = user.initials,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = user.name,
            fontSize = 11.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun ChatMessageItem(message: ChatMessage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isOwn) Alignment.End else Alignment.Start
    ) {
        if (!message.isOwn) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(message.user.avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = message.user.initials,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${message.user.name} ${message.time}",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }

        Surface(
            color = if (message.isOwn) MeetingBrown else BackgroundCard,
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isOwn) 16.dp else 4.dp,
                bottomEnd = if (message.isOwn) 4.dp else 16.dp
            ),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                fontSize = 14.sp,
                color = TextPrimary,
                modifier = Modifier.padding(12.dp)
            )
        }

        if (message.isOwn) {
            Text(
                text = message.time,
                fontSize = 11.sp,
                color = OrangePrimary,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
