package com.walkingassistance.core.network.api

import com.walkingassistance.core.network.model.AcceptInviteRequestDto
import com.walkingassistance.core.network.model.AlertDto
import com.walkingassistance.core.network.model.AlertsResponseDto
import com.walkingassistance.core.network.model.CallSessionDto
import com.walkingassistance.core.network.model.ConnectGuardianRequestDto
import com.walkingassistance.core.network.model.ConnectGuardianResponseDto
import com.walkingassistance.core.network.model.CreateAlertRequestDto
import com.walkingassistance.core.network.model.CreateAlertResponseDto
import com.walkingassistance.core.network.model.CreateCallRequestDto
import com.walkingassistance.core.network.model.CreateInviteRequestDto
import com.walkingassistance.core.network.model.CreateInviteResponseDto
import com.walkingassistance.core.network.model.CreateSosEventRequestDto
import com.walkingassistance.core.network.model.EventDto
import com.walkingassistance.core.network.model.EventListResponseDto
import com.walkingassistance.core.network.model.HealthResponseDto
import com.walkingassistance.core.network.model.IceCandidateDto
import com.walkingassistance.core.network.model.InviteDto
import com.walkingassistance.core.network.model.InviteListResponseDto
import com.walkingassistance.core.network.model.NotificationSettingsDto
import com.walkingassistance.core.network.model.RegisterDeviceTokenRequestDto
import com.walkingassistance.core.network.model.SessionDescriptionDto
import com.walkingassistance.core.network.model.SignUpRequestDto
import com.walkingassistance.core.network.model.SignUpResponseDto
import com.walkingassistance.core.network.model.UpdateUserTypeRequestDto
import com.walkingassistance.core.network.model.UpdateUserTypeResponseDto
import com.walkingassistance.core.network.model.UserProfileDto
import com.walkingassistance.core.network.model.WalkDailySummaryDto
import com.walkingassistance.core.network.model.WalkSessionEndRequestDto
import com.walkingassistance.core.network.model.WalkSessionStartRequestDto
import com.walkingassistance.core.network.model.WalkSessionStartResponseDto
import com.walkingassistance.core.network.model.WalkerLocationUpdateRequestDto
import com.walkingassistance.core.network.model.WalkerStatusDto
import com.walkingassistance.core.network.model.WalkerStatusListResponseDto
import com.walkingassistance.core.network.model.WalkerStatusUpdateRequestDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface WalkingAssistanceApi {

    // Existing Edge Function APIs.
    @POST("make-server-3bb61fd1/signup")
    suspend fun signUp(
        @Body request: SignUpRequestDto,
    ): SignUpResponseDto

    @GET("make-server-3bb61fd1/profile")
    suspend fun getProfile(): UserProfileDto

    @POST("make-server-3bb61fd1/update-user-type")
    suspend fun updateUserType(
        @Body request: UpdateUserTypeRequestDto,
    ): UpdateUserTypeResponseDto

    @POST("make-server-3bb61fd1/connect-guardian")
    suspend fun connectGuardian(
        @Body request: ConnectGuardianRequestDto,
    ): ConnectGuardianResponseDto

    @POST("make-server-3bb61fd1/create-alert")
    suspend fun createAlert(
        @Body request: CreateAlertRequestDto,
    ): CreateAlertResponseDto

    @GET("make-server-3bb61fd1/alerts")
    suspend fun getAlerts(): AlertsResponseDto

    @GET("make-server-3bb61fd1/health")
    suspend fun getHealth(): HealthResponseDto

    // Recommended APIs for production Android app.
    @POST("invites")
    suspend fun createInvite(
        @Body request: CreateInviteRequestDto,
    ): CreateInviteResponseDto

    @GET("invites")
    suspend fun getInvites(
        @Query("status") status: String = "pending",
    ): InviteListResponseDto

    @DELETE("invites/{inviteId}")
    suspend fun cancelInvite(
        @Path("inviteId") inviteId: String,
    )

    @POST("invites/{token}/accept")
    suspend fun acceptInvite(
        @Path("token") token: String,
        @Body request: AcceptInviteRequestDto = AcceptInviteRequestDto(),
    ): InviteDto

    @DELETE("connections/{connectionId}")
    suspend fun disconnectConnection(
        @Path("connectionId") connectionId: String,
    )

    @GET("events")
    suspend fun getEvents(
        @Query("status") status: String = "open",
    ): EventListResponseDto

    @PATCH("events/{eventId}/ack")
    suspend fun acknowledgeEvent(
        @Path("eventId") eventId: String,
    ): EventDto

    @PATCH("events/{eventId}/resolve")
    suspend fun resolveEvent(
        @Path("eventId") eventId: String,
    ): EventDto

    @POST("events/sos")
    suspend fun createSosEvent(
        @Body request: CreateSosEventRequestDto,
    ): AlertDto

    @POST("walkers/{walkerId}/location")
    suspend fun updateWalkerLocation(
        @Path("walkerId") walkerId: String,
        @Body request: WalkerLocationUpdateRequestDto,
    )

    @POST("walkers/{walkerId}/status")
    suspend fun updateWalkerStatus(
        @Path("walkerId") walkerId: String,
        @Body request: WalkerStatusUpdateRequestDto,
    )

    @GET("guardians/me/walkers/status")
    suspend fun getGuardianWalkerStatus(): WalkerStatusListResponseDto

    @POST("walk-sessions/start")
    suspend fun startWalkSession(
        @Body request: WalkSessionStartRequestDto,
    ): WalkSessionStartResponseDto

    @POST("walk-sessions/{sessionId}/end")
    suspend fun endWalkSession(
        @Path("sessionId") sessionId: String,
        @Body request: WalkSessionEndRequestDto,
    )

    @GET("walk-sessions/daily-summary")
    suspend fun getDailySummary(
        @Query("walkerId") walkerId: String,
        @Query("date") date: String,
    ): WalkDailySummaryDto

    @GET("notification-settings")
    suspend fun getNotificationSettings(): NotificationSettingsDto

    @PUT("notification-settings")
    suspend fun putNotificationSettings(
        @Body request: NotificationSettingsDto,
    ): NotificationSettingsDto

    @POST("devices/fcm-token")
    suspend fun registerDeviceToken(
        @Body request: RegisterDeviceTokenRequestDto,
    )

    @POST("calls")
    suspend fun createCall(
        @Body request: CreateCallRequestDto,
    ): CallSessionDto

    @POST("calls/{callId}/offer")
    suspend fun sendOffer(
        @Path("callId") callId: String,
        @Body offer: SessionDescriptionDto,
    )

    @POST("calls/{callId}/answer")
    suspend fun sendAnswer(
        @Path("callId") callId: String,
        @Body answer: SessionDescriptionDto,
    )

    @POST("calls/{callId}/ice-candidate")
    suspend fun sendIceCandidate(
        @Path("callId") callId: String,
        @Body candidate: IceCandidateDto,
    )

    @POST("calls/{callId}/end")
    suspend fun endCall(
        @Path("callId") callId: String,
    )

    @GET("guardians/me/walkers/locations")
    suspend fun getGuardianWalkerLocations(): WalkerStatusListResponseDto

    @GET("walkers/{walkerId}/status")
    suspend fun getWalkerStatus(
        @Path("walkerId") walkerId: String,
    ): WalkerStatusDto
}
