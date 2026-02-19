package com.walkingassistance.core.common.domain

data class UserProfileEntity(
    val id: String,
    val email: String,
    val name: String,
    val phone: String?,
    val userType: UserType?,
    val createdAt: String,
    val updatedAt: String?,
)

enum class UserType {
    WALKER,
    GUARDIAN,
}

data class ConnectionEntity(
    val id: String,
    val walkerId: String,
    val guardianId: String,
    val status: ConnectionStatus,
    val createdAt: String,
    val updatedAt: String?,
)

enum class ConnectionStatus {
    PENDING,
    ACCEPTED,
    REJECTED,
    DISCONNECTED,
}

data class InviteEntity(
    val id: String,
    val token: String,
    val walkerId: String,
    val status: InviteStatus,
    val expiresAt: String,
    val createdAt: String,
)

enum class InviteStatus {
    PENDING,
    ACCEPTED,
    CANCELED,
    EXPIRED,
}

data class SafetyEventEntity(
    val id: String,
    val walkerId: String,
    val guardianId: String?,
    val type: SafetyEventType,
    val priority: SafetyEventPriority,
    val status: SafetyEventStatus,
    val message: String,
    val location: GeoPointEntity?,
    val distanceMeters: Double?,
    val createdAt: String,
    val acknowledgedAt: String?,
    val resolvedAt: String?,
)

enum class SafetyEventType {
    FALL,
    ROUTE_DEVIATION,
    SOS,
    BATTERY_LOW,
    OFFLINE,
}

enum class SafetyEventPriority {
    INFO,
    WARNING,
    DANGER,
    CRITICAL,
}

enum class SafetyEventStatus {
    OPEN,
    ACKNOWLEDGED,
    RESOLVED,
}

data class GeoPointEntity(
    val latitude: Double,
    val longitude: Double,
)

data class WalkerStatusEntity(
    val walkerId: String,
    val batteryPercent: Int,
    val isOnline: Boolean,
    val lastActiveAt: String,
    val location: GeoPointEntity?,
)

data class WalkDailySummaryEntity(
    val walkerId: String,
    val date: String,
    val totalDistanceKm: Double,
    val totalDurationMinutes: Int,
    val anomalyCount: Int,
)

data class NotificationSettingsEntity(
    val notifyFall: Boolean,
    val notifyRouteDeviation: Boolean,
    val notifySos: Boolean,
    val notifyBatteryLow: Boolean,
    val notifySound: Boolean,
    val notifyVibration: Boolean,
)

data class CallSessionEntity(
    val id: String,
    val walkerId: String,
    val guardianId: String,
    val status: CallStatus,
    val createdAt: String,
    val endedAt: String?,
)

enum class CallStatus {
    REQUESTED,
    CONNECTING,
    CONNECTED,
    ENDED,
    FAILED,
}

enum class SosTransmissionState {
    IDLE,
    SENDING,
    SENT,
    FAILED,
}
