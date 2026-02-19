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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Navigation
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun WalkerHomeScreen(
    onGuidanceClick: () -> Unit,
    onVideoCallClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onGuideClick: () -> Unit,
) {
    val background = Brush.verticalGradient(
        colors = listOf(Color(0xFF050917), Color(0xFF0B1030), Color(0xFF040714)),
    )

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(background),
        color = Color.Transparent,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 14.dp, vertical = 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "보행자 모드",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                Surface(
                    shape = CircleShape,
                    color = Color(0x33FF3347),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.NotificationsActive,
                        contentDescription = "SOS",
                        tint = Color(0xFFFF3347),
                        modifier = Modifier.padding(10.dp),
                    )
                }
            }

            Text(
                text = "보행자 모드입니다. 원하는 기능을 선택해 주세요.",
                modifier = Modifier.padding(start = 12.dp, top = 2.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF8F9ACA),
            )

            Spacer(modifier = Modifier.height(18.dp))

            WalkerActionCard(
                title = "AI 보행 안내",
                subtitle = "카메라 기반 장애물 감지 & 음성·진동 안내",
                icon = Icons.Outlined.Navigation,
                iconColor = Color(0xFFFFA20A),
                iconBackground = Color(0xFF3A2A2A),
                onClick = onGuidanceClick,
            )

            Spacer(modifier = Modifier.height(12.dp))

            WalkerActionCard(
                title = "화상통화 연결",
                subtitle = "보호자에게 실시간 영상 공유 & 음성 안내",
                icon = Icons.Outlined.Videocam,
                iconColor = Color(0xFF00D49B),
                iconBackground = Color(0xFF10333B),
                onClick = onVideoCallClick,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                BottomMenuButton(
                    modifier = Modifier.weight(1f),
                    label = "설정",
                    icon = Icons.Outlined.Settings,
                    onClick = onSettingsClick,
                )
                BottomMenuButton(
                    modifier = Modifier.weight(1f),
                    label = "사용 가이드",
                    icon = Icons.AutoMirrored.Outlined.MenuBook,
                    onClick = onGuideClick,
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "음성 안내와 진동 피드백으로 안전한 보행을 지원합니다",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF6F79A8),
            )
        }
    }
}

@Composable
private fun WalkerActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    iconBackground: Color,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(258.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF171C42)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = iconBackground,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier
                        .padding(18.dp)
                        .size(56.dp),
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF94A0CD),
            )
        }
    }
}

@Composable
private fun BottomMenuButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
) {
    Card(
        modifier = modifier
            .height(50.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131838)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color(0xFFA9B3DA),
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.size(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = Color(0xFFDCE2FF),
            )
        }
    }
}
