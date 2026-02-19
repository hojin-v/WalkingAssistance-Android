package com.walkingassistance.feature.walker.presentation

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cameraswitch
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun WalkerGuidanceScreen(
    onVideoCallClick: () -> Unit,
) {
    var distance by remember { mutableStateOf(4.6f) }
    var intensity by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            val delta = (-0.4f..0.4f).random()
            distance = (distance + delta).coerceIn(0.7f, 5.0f)
            intensity = when {
                distance < 1.0f -> 100
                distance < 2.0f -> 70
                distance < 3.0f -> 35
                else -> 0
            }
            delay(700)
        }
    }

    val statusText = when {
        distance < 1.0f -> "위험 - 강한 진동"
        distance < 2.0f -> "경고 - 중간 진동"
        distance < 3.0f -> "주의 - 약한 진동"
        else -> "안전 - 진동 없음"
    }

    val statusColor = when {
        distance < 1.0f -> Color(0xFFFF3347)
        distance < 2.0f -> Color(0xFFFFA20A)
        distance < 3.0f -> Color(0xFFFFC14D)
        else -> Color(0xFF08C08B)
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF090D25), Color(0xFF1A1F45), Color(0xFF0A0E26)),
                ),
            ),
        color = Color.Transparent,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x88121636)),
                ) {
                    Text(
                        text = "보행 안내를 시작합니다. 카메라로 전방을 확인 중입니다.",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        color = Color(0xFFEAF0FF),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }

                Spacer(modifier = Modifier.size(8.dp))
                Surface(shape = CircleShape, color = Color(0x33FF3347)) {
                    Icon(
                        imageVector = Icons.Outlined.NotificationsActive,
                        contentDescription = "SOS",
                        tint = Color(0xFFFF3347),
                        modifier = Modifier.padding(10.dp),
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.End,
            ) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xCC101736)),
                    onClick = onVideoCallClick,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Videocam,
                            contentDescription = "화상통화",
                            tint = Color(0xFF00D49B),
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text("화상통화", color = Color(0xFFE1E7FF))
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Outlined.Cameraswitch,
                        contentDescription = "카메라",
                        tint = Color(0xFF69739D),
                        modifier = Modifier.size(92.dp),
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "카메라 데모 모드",
                        color = Color(0xFF8E99C8),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = "실제 환경에서는 카메라가 작동합니다",
                        color = Color(0xFF656F9E),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0A0F2A)),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("진동 강도", color = Color(0xFF9AA3CE))
                        Text("${intensity}%", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFF2A2F5E)) {
                        Box(modifier = Modifier.fillMaxWidth().height(10.dp)) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth((intensity / 100f).coerceIn(0f, 1f))
                                    .height(10.dp),
                                color = if (intensity == 0) Color(0xFF2A2F5E) else statusColor,
                                shape = RoundedCornerShape(8.dp),
                            ) {}
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("감지 거리", color = Color(0xFF9AA3CE))
                        Text(
                            "${String.format("%.1f", distance)}m",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(shape = RoundedCornerShape(14.dp), color = statusColor) {
                        Text(
                            text = statusText,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}

private fun ClosedFloatingPointRange<Float>.random(): Float {
    return start + (endInclusive - start) * kotlin.random.Random.nextFloat()
}
