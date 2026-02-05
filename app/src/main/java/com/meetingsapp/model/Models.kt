package com.meetingsapp.model

import androidx.compose.ui.graphics.Color

data class User(
    val id: String,
    val name: String,
    val position: String,
    val avatarColor: Color,
    val initials: String,
    val email: String? = null
)

data class Meeting(
    val id: String,
    val title: String,
    val description: String,
    val date: String,
    val time: String,
    val location: String,
    val organizer: User,
    val participants: List<Participant>,
    val status: MeetingStatus,
    val type: MeetingType
)

data class Participant(
    val user: User,
    val status: ParticipantStatus
)

enum class MeetingStatus {
    NEW,
    ACCEPTED,
    DECLINED,
    PENDING
}

enum class ParticipantStatus {
    ORGANIZER,
    ACCEPTED,
    DECLINED,
    PENDING
}

enum class MeetingType {
    STANDUP,
    BRAINSTORM,
    REVIEW
}

data class ProfileStats(
    val meetings: Int,
    val accepted: Int,
    val created: Int
)

data class ChatMessage(
    val id: String,
    val user: User,
    val text: String,
    val time: String,
    val isOwn: Boolean = false
)
