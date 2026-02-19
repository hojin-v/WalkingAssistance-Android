package com.walkingassistance.feature.walker.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Vibration
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class PendingInvite(
    val id: String,
    val tokenSuffix: String,
    val createdAt: String,
)

private data class ConnectedGuardian(
    val id: String,
    val name: String,
    val connectedAt: String,
)

@Composable
fun WalkerSettingsScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
) {
    val voiceEnabled = remember { mutableStateOf(true) }
    val vibrationEnabled = remember { mutableStateOf(true) }
    val voiceSpeed = remember { mutableStateOf(0.9f) }
    val sensitivity = remember { mutableStateOf(3f) }
    val pendingInvites = remember { mutableStateListOf<PendingInvite>() }
    val connectedGuardians = remember {
        mutableStateListOf(
            ConnectedGuardian("1", "보호자 (김영희)", "2026-01-15"),
        )
    }

    var bannerMessage by remember { mutableStateOf("설정을 변경할 수 있습니다") }
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var showWithdrawConfirm by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF050917), Color(0xFF0B1030), Color(0xFF040714)),
                ),
            ),
        color = Color.Transparent,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(14.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "보행자 설정",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
            }

            Text(
                text = bannerMessage,
                modifier = Modifier.padding(start = 12.dp),
                color = Color(0xFF8F9ACA),
                style = MaterialTheme.typography.bodyLarge,
            )

            Spacer(modifier = Modifier.height(14.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.VolumeUp,
                            contentDescription = "음성 안내",
                            tint = Color(0xFFFFB02E),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "음성 안내",
                            color = Color(0xFFEAF0FF),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    ToggleRow(
                        label = "음성 안내",
                        description = "장애물과 상태 변화를 음성으로 안내합니다",
                        checked = voiceEnabled.value,
                        onCheckedChange = {
                            voiceEnabled.value = it
                            bannerMessage = if (it) "음성 안내가 켜졌습니다" else "음성 안내가 꺼졌습니다"
                        },
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("음성 속도", color = Color(0xFFAAB4DB))
                        Text(
                            text = "${String.format("%.1f", voiceSpeed.value)}x",
                            color = Color(0xFFFFD173),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Slider(
                        value = voiceSpeed.value,
                        onValueChange = { voiceSpeed.value = it },
                        valueRange = 0.5f..1.5f,
                        steps = 9,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Vibration,
                            contentDescription = "진동",
                            tint = Color(0xFFFFB02E),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "진동 피드백",
                            color = Color(0xFFEAF0FF),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    ToggleRow(
                        label = "진동 피드백",
                        description = "위험도에 따라 진동 강도를 조절합니다",
                        checked = vibrationEnabled.value,
                        onCheckedChange = {
                            vibrationEnabled.value = it
                            bannerMessage = if (it) "진동 피드백이 켜졌습니다" else "진동 피드백이 꺼졌습니다"
                        },
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("감지 민감도", color = Color(0xFFAAB4DB))
                        Text(
                            text = "${String.format("%.1f", sensitivity.value)}m",
                            color = Color(0xFFFFD173),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Slider(
                        value = sensitivity.value,
                        onValueChange = { sensitivity.value = it },
                        valueRange = 1f..5f,
                        steps = 7,
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        val activeBars = when {
                            sensitivity.value <= 2f -> 3
                            sensitivity.value <= 3.5f -> 2
                            else -> 1
                        }
                        repeat(3) { index ->
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(38.dp),
                                color = if (index < activeBars) Color(0xFFFFA20A) else Color(0xFF2F3567),
                                shape = RoundedCornerShape(8.dp),
                            ) {}
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "실제 기기에서는 Android VibrationEffect API를 사용합니다",
                        color = Color(0xFF666F9D),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Link,
                            contentDescription = "보호자 연결",
                            tint = Color(0xFFFFB02E),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "보호자 연결 관리",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF3B2B1E)),
                        modifier = Modifier.clickable {
                            val newInvite = PendingInvite(
                                id = System.currentTimeMillis().toString(),
                                tokenSuffix = (100000..999999).random().toString(),
                                createdAt = "방금 전",
                            )
                            pendingInvites.add(0, newInvite)
                            bannerMessage = "초대 링크가 생성되었습니다"
                        },
                    ) {
                        Text(
                            text = "카카오톡으로 초대 링크 보내기",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            color = Color(0xFFFFB000),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "초대 링크를 카카오톡 등으로 보호자에게 전달하면, 링크를 열어 연결이 완료됩니다.",
                        color = Color(0xFFAAB4DB),
                    )

                    if (pendingInvites.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "대기 중인 초대 (${pendingInvites.size})",
                            color = Color(0xFFAAB4DB),
                            fontWeight = FontWeight.SemiBold,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        pendingInvites.forEachIndexed { index, invite ->
                            Card(
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("...${invite.tokenSuffix}", color = Color(0xFFDCE2FF))
                                        Text(
                                            "${invite.createdAt} 생성 · 24시간 후 만료",
                                            color = Color(0xFF9AA4D1),
                                            style = MaterialTheme.typography.bodySmall,
                                        )
                                    }
                                    Text(
                                        text = "취소",
                                        color = Color(0xFFDCE2FF),
                                        modifier = Modifier.clickable {
                                            pendingInvites.remove(invite)
                                            bannerMessage = "초대를 취소했습니다"
                                        },
                                    )
                                }
                            }
                            if (index < pendingInvites.lastIndex) {
                                Spacer(modifier = Modifier.height(6.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "연결된 보호자 (${connectedGuardians.size})",
                        color = Color(0xFF7BE0B1),
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    connectedGuardians.forEachIndexed { index, guardian ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(guardian.name, color = Color.White, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = "연결일: ${guardian.connectedAt}",
                                        color = Color(0xFF9AA4D1),
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                }
                                Text(
                                    text = "해제",
                                    color = Color(0xFFFF8C99),
                                    modifier = Modifier.clickable {
                                        connectedGuardians.remove(guardian)
                                        bannerMessage = "보호자 연결을 해제했습니다"
                                    },
                                )
                            }
                        }
                        if (index < connectedGuardians.lastIndex) {
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "어두운 모드",
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFEAF0FF),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Switch(checked = isDarkMode, onCheckedChange = onDarkModeChange)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = "앱 정보",
                            tint = Color(0xFFFFB02E),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "앱 정보",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoActionRow(
                        title = "이용약관",
                        onClick = { bannerMessage = "이용약관 화면은 연동 준비 중입니다" },
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    InfoActionRow(
                        title = "개인정보처리방침",
                        onClick = { bannerMessage = "개인정보처리방침 화면은 연동 준비 중입니다" },
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Logout,
                            contentDescription = "계정 관리",
                            tint = Color(0xFFFFB02E),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "계정 관리",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    if (showLogoutConfirm) {
                        ConfirmBox(
                            title = "로그아웃 하시겠습니까?",
                            description = "연결된 보호자 정보는 유지됩니다.",
                            actionLabel = "로그아웃",
                            actionColor = Color(0xFFFFB02E),
                            onConfirm = {
                                showLogoutConfirm = false
                                bannerMessage = "로그아웃 되었습니다"
                            },
                            onCancel = { showLogoutConfirm = false },
                        )
                    } else {
                        ActionRow("로그아웃") { showLogoutConfirm = true }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (showWithdrawConfirm) {
                        ConfirmBox(
                            title = "정말 탈퇴하시겠습니까?",
                            description = "모든 데이터가 삭제되며 되돌릴 수 없습니다.",
                            actionLabel = "탈퇴하기",
                            actionColor = Color(0xFFFF5A67),
                            onConfirm = {
                                showWithdrawConfirm = false
                                bannerMessage = "회원탈퇴가 완료되었습니다"
                            },
                            onCancel = { showWithdrawConfirm = false },
                        )
                    } else {
                        ActionRow("회원탈퇴", highlightColor = Color(0xFFFF8C99)) { showWithdrawConfirm = true }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ToggleRow(
    label: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, color = Color(0xFFEAF0FF), fontWeight = FontWeight.SemiBold)
            Text(text = description, color = Color(0xFF8F99C7), style = MaterialTheme.typography.bodySmall)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun InfoActionRow(
    title: String,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = title, modifier = Modifier.weight(1f), color = Color(0xFFEAF0FF))
            Text(text = ">", color = Color(0xFF9AA4D1), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ActionRow(
    label: String,
    highlightColor: Color = Color(0xFFEAF0FF),
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = label, modifier = Modifier.weight(1f), color = highlightColor)
            Text(text = ">", color = Color(0xFF9AA4D1), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ConfirmBox(
    title: String,
    description: String,
    actionLabel: String,
    actionColor: Color,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = title, color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = description, color = Color(0xFF9AA4D1), style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onConfirm),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = actionColor.copy(alpha = 0.22f)),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                        Text(text = actionLabel, color = actionColor, fontWeight = FontWeight.Bold)
                    }
                }
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onCancel),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A3161)),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                        Text(text = "취소", color = Color(0xFFDCE2FF), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
