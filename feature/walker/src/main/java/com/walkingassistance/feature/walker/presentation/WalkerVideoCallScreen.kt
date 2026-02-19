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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MicOff
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.VideocamOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
fun WalkerVideoCallScreen(
    onBackClick: () -> Unit,
) {
    val isMuted = remember { mutableStateOf(true) }
    val isVideoOff = remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF080C22), Color(0xFF141A3C), Color(0xFF070B1E)),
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
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(Color(0xFFFF5A67), CircleShape),
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("데모 모드", color = Color(0xFF9DA6CF))
                }
                Surface(shape = CircleShape, color = Color(0x33FF3347)) {
                    Icon(
                        imageVector = Icons.Outlined.NotificationsActive,
                        contentDescription = "SOS",
                        tint = Color(0xFFFF3347),
                        modifier = Modifier.padding(10.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 18.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CircleAction(
                    icon = if (isMuted.value) Icons.Outlined.MicOff else Icons.Outlined.Mic,
                    onClick = { isMuted.value = !isMuted.value },
                    size = 64.dp,
                    background = Color(0xFF181E43),
                )

                Surface(
                    modifier = Modifier.size(84.dp),
                    shape = CircleShape,
                    color = Color(0xFFFF3347),
                    onClick = onBackClick,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.MicOff,
                            contentDescription = "통화 종료",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp),
                        )
                    }
                }

                CircleAction(
                    icon = if (isVideoOff.value) Icons.Outlined.VideocamOff else Icons.Outlined.Videocam,
                    onClick = { isVideoOff.value = !isVideoOff.value },
                    size = 64.dp,
                    background = Color(0xFF181E43),
                )
            }
        }
    }
}

@Composable
private fun CircleAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    size: androidx.compose.ui.unit.Dp,
    background: Color,
) {
    Surface(
        modifier = Modifier.size(size),
        shape = CircleShape,
        color = background,
        onClick = onClick,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFFDDE4FF),
                modifier = Modifier.size(28.dp),
            )
        }
    }
}
