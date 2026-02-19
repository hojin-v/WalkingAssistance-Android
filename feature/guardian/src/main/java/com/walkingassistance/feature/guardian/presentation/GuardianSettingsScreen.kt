package com.walkingassistance.feature.guardian.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class ConnectedWalker(
    val id: String,
    val name: String,
    val connectedAt: String,
)

@Composable
fun GuardianSettingsScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
) {
    val notifyFall = remember { mutableStateOf(true) }
    val notifyRoute = remember { mutableStateOf(true) }
    val notifySos = remember { mutableStateOf(true) }
    val notifyBattery = remember { mutableStateOf(true) }
    val notifySound = remember { mutableStateOf(true) }
    val notifyVibrate = remember { mutableStateOf(true) }

    val connectedWalkers = remember {
        mutableStateListOf(
            ConnectedWalker("1", "보행자 1 (김영수)", "2026-01-10"),
            ConnectedWalker("2", "보행자 2 (이수진)", "2026-02-01"),
        )
    }

    var guideMessage by remember { mutableStateOf("알림 및 보행자 연결을 관리합니다") }
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var showWithdrawConfirm by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF040817), Color(0xFF09102A), Color(0xFF050915)),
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
                    text = "보호자 설정",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
            }
            Text(
                text = guideMessage,
                modifier = Modifier.padding(start = 12.dp),
                color = Color(0xFF8F9ACA),
                style = MaterialTheme.typography.bodyLarge,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Header(icon = Icons.Outlined.Notifications, title = "이상감지 알림", tint = Color(0xFF2D8CFF))
                    ToggleRow("낙상 감지", "급격한 가속도 변화 감지 시 알림", notifyFall.value) { notifyFall.value = it }
                    ToggleRow("경로 이탈", "평소 경로에서 벗어날 경우 알림", notifyRoute.value) { notifyRoute.value = it }
                    ToggleRow("SOS 호출", "보행자가 긴급 호출 시 즉시 알림", notifySos.value) { notifySos.value = it }
                    ToggleRow("배터리 부족", "보행자 기기 배터리 25% 이하 시 알림", notifyBattery.value) { notifyBattery.value = it }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Header(icon = Icons.Outlined.VolumeUp, title = "알림 방식", tint = Color(0xFF2D8CFF))
                    ToggleRow("소리 알림", "알림 수신 시 소리로 알림", notifySound.value) { notifySound.value = it }
                    ToggleRow("진동 알림", "알림 수신 시 진동으로 알림", notifyVibrate.value) { notifyVibrate.value = it }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Header(icon = Icons.Outlined.Link, title = "보행자 연결 관리", tint = Color(0xFF2D8CFF))
                    Text(
                        text = "보행자가 앱에서 생성한 초대 링크를 카카오톡 등으로 받으면, 링크를 열어 연결이 완료됩니다.",
                        color = Color(0xFFAAB4DB),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("연결된 보행자 (${connectedWalkers.size})", color = Color(0xFFAAB4DB), fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    connectedWalkers.forEachIndexed { index, walker ->
                        WalkerItem(
                            name = walker.name,
                            connectedAt = "연결일: ${walker.connectedAt}",
                            onRemoveClick = {
                                connectedWalkers.remove(walker)
                                guideMessage = "${walker.name} 연결을 해제했습니다"
                            },
                        )
                        if (index < connectedWalkers.lastIndex) {
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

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

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Header(icon = Icons.Outlined.Info, title = "앱 정보", tint = Color(0xFF2D8CFF))
                    ClickRow("이용약관") { guideMessage = "이용약관 화면은 연동 준비 중입니다" }
                    Spacer(modifier = Modifier.height(6.dp))
                    ClickRow("개인정보처리방침") { guideMessage = "개인정보처리방침 화면은 연동 준비 중입니다" }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Header(icon = Icons.Outlined.Logout, title = "계정 관리", tint = Color(0xFF2D8CFF))

                    if (showLogoutConfirm) {
                        ConfirmBox(
                            title = "로그아웃 하시겠습니까?",
                            description = "연결된 보행자 정보는 유지됩니다.",
                            actionLabel = "로그아웃",
                            actionColor = Color(0xFF2D8CFF),
                            onConfirm = {
                                showLogoutConfirm = false
                                guideMessage = "로그아웃 되었습니다"
                            },
                            onCancel = { showLogoutConfirm = false },
                        )
                    } else {
                        ClickRow("로그아웃") { showLogoutConfirm = true }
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
                                guideMessage = "회원탈퇴가 완료되었습니다"
                            },
                            onCancel = { showWithdrawConfirm = false },
                        )
                    } else {
                        ClickRow("회원탈퇴", highlightColor = Color(0xFFFF8C99)) { showWithdrawConfirm = true }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun Header(
    icon: ImageVector,
    title: String,
    tint: Color,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = title, tint = tint)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
}

@Composable
private fun ToggleRow(
    label: String,
    desc: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, color = Color(0xFFEAF0FF), fontWeight = FontWeight.SemiBold)
            Text(text = desc, color = Color(0xFF8F99C7), style = MaterialTheme.typography.bodySmall)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun WalkerItem(
    name: String,
    connectedAt: String,
    onRemoveClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                Text(name, color = Color.White, fontWeight = FontWeight.Bold)
                Text(connectedAt, color = Color(0xFF9AA4D1), style = MaterialTheme.typography.bodySmall)
            }
            Text(
                text = "해제",
                color = Color(0xFFFF8C99),
                modifier = Modifier.clickable(onClick = onRemoveClick),
            )
        }
    }
}

@Composable
private fun ClickRow(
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
