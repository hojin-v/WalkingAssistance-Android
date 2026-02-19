package com.walkingassistance.core.network.model

data class ApiEnvelope<T>(
    val success: Boolean? = null,
    val code: Int? = null,
    val message: String? = null,
    val data: T? = null,
)

data class UserProfileDto(
    val id: String,
    val email: String,
    val name: String,
    val phone: String? = null,
    val user_type: String? = null,
    val created_at: String? = null,
    val updated_at: String? = null,
)

data class SignUpRequestDto(
    val email: String,
    val password: String,
    val name: String,
    val phone: String? = null,
)

data class SignUpResponseDto(
    val success: Boolean,
    val user: AuthUserDto,
)

data class AuthUserDto(
    val id: String,
)

data class UpdateUserTypeRequestDto(
    val user_type: String,
)

data class UpdateUserTypeResponseDto(
    val success: Boolean,
    val profile: UserProfileDto,
)

data class ConnectGuardianRequestDto(
    val guardian_email: String,
)

data class ConnectGuardianResponseDto(
    val success: Boolean,
    val connection_id: String,
)

data class GeoPointDto(
    val latitude: Double,
    val longitude: Double,
)

data class CreateAlertRequestDto(
    val alert_type: String,
    val message: String,
    val location: GeoPointDto? = null,
    val distance: Double? = null,
)

data class AlertDto(
    val id: String,
    val walker_id: String,
    val guardian_id: String,
    val alert_type: String,
    val message: String,
    val location: GeoPointDto? = null,
    val distance: Double? = null,
    val resolved: Boolean,
    val created_at: String,
)

data class CreateAlertResponseDto(
    val success: Boolean,
    val alerts: List<AlertDto>,
)

data class AlertsResponseDto(
    val alerts: List<AlertDto>,
)

data class HealthResponseDto(
    val status: String,
    val timestamp: String,
)

data class CreateInviteRequestDto(
    val expires_in_minutes: Int = 1440,
)

data class InviteDto(
    val id: String,
    val token: String,
    val walker_id: String,
    val status: String,
    val expires_at: String,
    val created_at: String,
)

data class CreateInviteResponseDto(
    val invite: InviteDto,
)

data class InviteListResponseDto(
    val invites: List<InviteDto>,
)

data class AcceptInviteRequestDto(
    val device_name: String? = null,
)

data class ConnectionDto(
    val id: String,
    val walker_id: String,
    val guardian_id: String,
    val status: String,
    val created_at: String,
    val updated_at: String? = null,
)

data class EventDto(
    val id: String,
    val walker_id: String,
    val guardian_id: String? = null,
    val type: String,
    val priority: String,
    val status: String,
    val message: String,
    val location: GeoPointDto? = null,
    val distance_meters: Double? = null,
    val created_at: String,
    val acknowledged_at: String? = null,
    val resolved_at: String? = null,
)

data class EventListResponseDto(
    val events: List<EventDto>,
)

data class CreateSosEventRequestDto(
    val message: String,
    val location: GeoPointDto? = null,
)

data class WalkerLocationUpdateRequestDto(
    val latitude: Double,
    val longitude: Double,
    val captured_at: String,
)

data class WalkerStatusUpdateRequestDto(
    val battery_percent: Int,
    val is_online: Boolean,
    val last_active_at: String,
)

data class WalkerStatusDto(
    val walker_id: String,
    val battery_percent: Int,
    val is_online: Boolean,
    val last_active_at: String,
    val location: GeoPointDto? = null,
)

data class WalkerStatusListResponseDto(
    val walkers: List<WalkerStatusDto>,
)

data class WalkSessionStartRequestDto(
    val started_at: String,
)

data class WalkSessionStartResponseDto(
    val session_id: String,
)

data class WalkSessionEndRequestDto(
    val ended_at: String,
    val total_distance_km: Double,
    val total_duration_minutes: Int,
    val anomaly_count: Int,
)

data class WalkDailySummaryDto(
    val walker_id: String,
    val date: String,
    val total_distance_km: Double,
    val total_duration_minutes: Int,
    val anomaly_count: Int,
)

data class NotificationSettingsDto(
    val notify_fall: Boolean,
    val notify_route_deviation: Boolean,
    val notify_sos: Boolean,
    val notify_battery_low: Boolean,
    val notify_sound: Boolean,
    val notify_vibration: Boolean,
)

data class RegisterDeviceTokenRequestDto(
    val fcm_token: String,
    val device_id: String,
    val device_name: String? = null,
)

data class CreateCallRequestDto(
    val walker_id: String,
    val guardian_id: String,
)

data class CallSessionDto(
    val id: String,
    val walker_id: String,
    val guardian_id: String,
    val status: String,
    val created_at: String,
    val ended_at: String? = null,
)

data class SessionDescriptionDto(
    val sdp: String,
    val type: String,
)

data class IceCandidateDto(
    val sdp_mid: String?,
    val sdp_mline_index: Int?,
    val candidate: String,
)
