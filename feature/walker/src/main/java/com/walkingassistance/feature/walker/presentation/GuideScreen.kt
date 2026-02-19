package com.walkingassistance.feature.walker.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.RemoveRedEye
import androidx.compose.material.icons.outlined.Vibration
import androidx.compose.material.icons.outlined.VideoCall
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class GuideSection(
    val title: String,
    val icon: ImageVector,
    val body: String,
    val items: List<String>,
)

@Composable
fun GuideScreen(
    onStartGuidanceClick: () -> Unit,
) {
    val sections = listOf(
        GuideSection(
            title = "앱 소개",
            icon = Icons.Outlined.Info,
            body = "시각장애인을 위한 보행 보조 앱입니다. AI 기술로 전방 장애물을 감지하고 음성·진동으로 안전한 보행을 돕습니다.",
            items = listOf(
                "카메라 기반 실시간 장애물 감지",
                "음성 안내 및 진동 피드백 제공",
                "보호자 화상통화 연결",
                "SOS 긴급 호출 기능",
            ),
        ),
        GuideSection(
            title = "보행자 모드 사용법",
            icon = Icons.AutoMirrored.Outlined.MenuBook,
            body = "보행자 모드에서 AI 보행 안내와 화상통화를 사용합니다.",
            items = listOf(
                "AI 보행 안내로 전방 장애물 감지 시작",
                "화상통화 연결로 보호자에게 실시간 영상 공유",
                "상단 SOS 버튼으로 긴급 알림 전송",
            ),
        ),
        GuideSection(
            title = "보호자 모드 사용법",
            icon = Icons.Outlined.RemoveRedEye,
            body = "보호자는 홈, 위치, 알림, 상태 탭으로 보행자를 확인합니다.",
            items = listOf(
                "위치 탭에서 보행자 현재 위치 확인",
                "알림 탭에서 낙상/경로이탈 내역 확인",
                "상태 탭에서 배터리/보행 기록 확인",
            ),
        ),
        GuideSection(
            title = "SOS 긴급 호출",
            icon = Icons.Outlined.NotificationsActive,
            body = "위급 상황에서 SOS 버튼으로 보호자에게 즉시 알림을 보냅니다.",
            items = listOf(
                "긴급 알림 전송 후 시각적 상태 표시",
                "보호자 알림 탭에서 즉시 확인 가능",
            ),
        ),
        GuideSection(
            title = "화상통화",
            icon = Icons.Outlined.VideoCall,
            body = "보행자의 카메라 영상을 보호자가 확인하면서 음성으로 안내할 수 있습니다.",
            items = listOf(
                "보행자 화면에서 즉시 화상통화 연결",
                "통화 중 마이크/카메라 on/off 제어",
                "보호자 화면에서 통화 상태 및 시간 확인",
            ),
        ),
        GuideSection(
            title = "보호자 연결 방법",
            icon = Icons.Outlined.Link,
            body = "보행자 설정에서 초대 링크를 생성하고 공유해 보호자를 연결합니다.",
            items = listOf(
                "카카오톡으로 초대 링크 보내기",
                "링크 1회 사용 가능, 24시간 만료",
                "설정 화면에서 연결/해제 상태 확인",
            ),
        ),
        GuideSection(
            title = "진동 피드백 이해하기",
            icon = Icons.Outlined.Vibration,
            body = "장애물과의 거리에 따라 진동 강도가 달라집니다.",
            items = listOf(
                "3m 이상: 진동 없음 (안전)",
                "2~3m: 약한 진동 (주의)",
                "1~2m: 중간 진동 (경고)",
                "1m 이하: 강한 연속 진동 (위험)",
            ),
        ),
        GuideSection(
            title = "음성 안내",
            icon = Icons.Outlined.VolumeUp,
            body = "실시간 주변 상황을 음성으로 안내합니다.",
            items = listOf(
                "장애물 거리와 상태를 실시간 안내",
                "위험 상황 시 즉각 경고 음성",
                "설정에서 음성 on/off 및 속도 조절",
            ),
        ),
        GuideSection(
            title = "안전 유의사항",
            icon = Icons.Outlined.NotificationsActive,
            body = "안전한 사용을 위한 기본 유의사항입니다.",
            items = listOf(
                "앱은 보조 수단이며 주변 주의를 유지해 주세요",
                "충분한 배터리 상태에서 사용해 주세요",
                "낯선 경로는 보호자 연결 상태에서 이용을 권장합니다",
            ),
        ),
    )

    var expandedIndex by rememberSaveable { mutableStateOf(0) }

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
                    text = "사용 가이드",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
            }

            Text(
                text = "사용 가이드 페이지입니다. 앱 사용 방법을 안내해 드립니다.",
                modifier = Modifier.padding(start = 12.dp, end = 12.dp),
                color = Color(0xFF8F9ACA),
                style = MaterialTheme.typography.bodyLarge,
            )

            Spacer(modifier = Modifier.height(12.dp))

            sections.forEachIndexed { index, section ->
                GuideAccordionCard(
                    section = section,
                    expanded = expandedIndex == index,
                    onClick = {
                        expandedIndex = if (expandedIndex == index) -1 else index
                    },
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "시작할 준비가 되셨나요?",
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        modifier = Modifier.clickable(onClick = onStartGuidanceClick),
                        shape = RoundedCornerShape(999.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0x33FFB02E)),
                    ) {
                        Text(
                            text = "보행 안내 시작하기",
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            color = Color(0xFFFFB02E),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(text = "문의사항이 있으신가요?", color = Color(0xFF9AA4D1))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "support@walkassist.com",
                        color = Color(0xFFFFB02E),
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun GuideAccordionCard(
    section: GuideSection,
    expanded: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(10.dp), color = Color(0x33FFB02E)) {
                    Icon(
                        imageVector = section.icon,
                        contentDescription = section.title,
                        tint = Color(0xFFFFB02E),
                        modifier = Modifier.padding(8.dp),
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = section.title,
                    modifier = Modifier.weight(1f),
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = if (expanded) "∧" else "∨",
                    color = Color(0xFF8F9ACA),
                    style = MaterialTheme.typography.titleLarge,
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = section.body, color = Color(0xFFAAB4DB))
                Spacer(modifier = Modifier.height(8.dp))
                section.items.forEach {
                    Text(text = "• $it", color = Color(0xFFAAB4DB))
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }
        }
    }
}
