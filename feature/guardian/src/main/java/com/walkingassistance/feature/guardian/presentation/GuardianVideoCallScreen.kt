package com.walkingassistance.feature.guardian.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CallEnd
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MicOff
import androidx.compose.material.icons.outlined.RemoveRedEye
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun GuardianVideoCallScreen(
    onBackClick: () -> Unit,
) {
    val muted = remember { mutableStateOf(false) }
    val speaker = remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF070B1F), Color(0xFF13183C), Color(0xFF090C21)),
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
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(Color(0xFF00D49B), CircleShape),
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("보행자 영상 수신 중", color = Color(0xFF9DA6CF))
                }
                Text("00:23", color = Color(0xFFBFC7EE), style = androidx.compose.material3.MaterialTheme.typography.labelLarge)
            }

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Outlined.RemoveRedEye,
                        contentDescription = "보행자 영상",
                        tint = Color(0xFF6E79A8),
                        modifier = Modifier.size(96.dp),
                    )
                    Spacer(modifier = Modifier.size(10.dp))
                    Text("보행자 카메라 영상", color = Color(0xFFDCE2FF), fontWeight = FontWeight.Bold)
                    Text("데모 모드", color = Color(0xFF8E98C8))
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 18.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ActionCircle(
                    icon = if (speaker.value) Icons.Outlined.VolumeUp else Icons.Outlined.MicOff,
                    color = Color(0xFF171D42),
                    onClick = { speaker.value = !speaker.value },
                )
                ActionCircle(
                    icon = Icons.Outlined.CallEnd,
                    color = Color(0xFFFF3347),
                    onClick = onBackClick,
                    size = 84.dp,
                )
                ActionCircle(
                    icon = if (muted.value) Icons.Outlined.MicOff else Icons.Outlined.Mic,
                    color = Color(0xFF171D42),
                    onClick = { muted.value = !muted.value },
                )
            }
        }
    }
}

@Composable
private fun ActionCircle(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    onClick: () -> Unit,
    size: androidx.compose.ui.unit.Dp = 64.dp,
) {
    Surface(
        modifier = Modifier.size(size),
        shape = CircleShape,
        color = color,
        onClick = onClick,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(30.dp),
            )
        }
    }
}
