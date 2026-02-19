package com.walkingassistance.feature.guardian.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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

private data class AlertItem(
    val id: String,
    val label: String,
    val labelColor: Color,
    val title: String,
    val content: String,
    val time: String,
    val resolved: Boolean,
)

@Composable
fun GuardianHomeScreen(
    onSettingsClick: () -> Unit,
    onVideoCallClick: () -> Unit,
) {
    var selectedTab by remember { mutableStateOf(GuardianTab.HOME) }
    val alerts = remember {
        mutableStateListOf(
            AlertItem(
                id = "1",
                label = "낙상",
                labelColor = Color(0xFFFF5A67),
                title = "보행자 1 (김영수)",
                content = "낙상 의심 감지 (급격한 가속도 변화)",
                time = "1분 전",
                resolved = false,
            ),
            AlertItem(
                id = "2",
                label = "경로이탈",
                labelColor = Color(0xFFFFC14D),
                title = "보행자 1 (김영수)",
                content = "평소 경로에서 50m 이탈 감지",
                time = "5분 전",
                resolved = false,
            ),
            AlertItem(
                id = "3",
                label = "낙상",
                labelColor = Color(0xFFFF5A67),
                title = "보행자 2 (이수진)",
                content = "낙상 의심 감지 (급격한 가속도 변화)",
                time = "25분 전",
                resolved = true,
            ),
        )
    }

    val unresolvedCount = alerts.count { !it.resolved }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF040816), Color(0xFF090D28), Color(0xFF050817)),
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
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "보호자 모드",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                Card(
                    modifier = Modifier.clickable(onClick = onSettingsClick),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Settings,
                        contentDescription = "설정",
                        tint = Color(0xFFDCE2FF),
                        modifier = Modifier.padding(10.dp),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                when (selectedTab) {
                    GuardianTab.HOME -> GuardianHomeTab(
                        unresolvedCount = unresolvedCount,
                        onVideoCallClick = onVideoCallClick,
                        onLocationClick = { selectedTab = GuardianTab.LOCATION },
                        onAlertSummaryClick = { selectedTab = GuardianTab.ALERTS },
                    )

                    GuardianTab.LOCATION -> GuardianLocationTab(onVideoCallClick = onVideoCallClick)
                    GuardianTab.ALERTS -> GuardianAlertsTab(
                        alerts = alerts,
                        onVideoCallClick = onVideoCallClick,
                        onResolveClick = { id ->
                            val index = alerts.indexOfFirst { it.id == id }
                            if (index >= 0) {
                                val item = alerts[index]
                                alerts[index] = item.copy(resolved = true)
                            }
                        },
                    )

                    GuardianTab.STATUS -> GuardianStatusTab(onVideoCallClick)
                }
            }

            GuardianBottomBar(
                selectedTab = selectedTab,
                unresolvedCount = unresolvedCount,
                onTabClick = { selectedTab = it },
            )
        }
    }
}

@Composable
private fun GuardianHomeTab(
    unresolvedCount: Int,
    onVideoCallClick: () -> Unit,
    onLocationClick: () -> Unit,
    onAlertSummaryClick: () -> Unit,
) {
    StatusCard(
        title = "보행자 1 (김영수)",
        content = "서울시 강남구 테헤란로 152\n방금 전",
        actionLabel = "화상통화",
        onAction = onVideoCallClick,
    )

    Spacer(modifier = Modifier.height(10.dp))

    StatusCard(
        title = "보행자 2 (이수진)",
        content = "서울시 송파구 올림픽로 300\n30분 전",
    )

    Spacer(modifier = Modifier.height(10.dp))

    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        ActionTile("화상통화", Icons.Outlined.Videocam, Color(0xFF00D49B), Modifier.weight(1f), onVideoCallClick)
        ActionTile("위치 보기", Icons.Outlined.LocationOn, Color(0xFF2D8CFF), Modifier.weight(1f), onLocationClick)
    }

    Spacer(modifier = Modifier.height(10.dp))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onAlertSummaryClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
    ) {
        Text(
            text = "미확인 이상감지 ${unresolvedCount}건\n탭하여 상세 내역 확인",
            modifier = Modifier.padding(14.dp),
            color = Color(0xFFFFC14D),
        )
    }
}

@Composable
private fun GuardianLocationTab(
    onVideoCallClick: () -> Unit,
) {
    val walkers = listOf(
        Triple("보행자 1 (김영수)", "서울시 강남구 테헤란로 152", Pair(0.33f, 0.42f)),
        Triple("보행자 2 (이수진)", "서울시 송파구 올림픽로 300", Pair(0.68f, 0.58f)),
    )
    var selectedIndex by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.35f)
                    .background(Color(0xFF171D3F), RoundedCornerShape(14.dp)),
            ) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceEvenly) {
                    repeat(8) {
                        Spacer(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(Color(0x22AAB4DB)),
                        )
                    }
                }
                Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    repeat(8) {
                        Spacer(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(1.dp)
                                .background(Color(0x22AAB4DB)),
                        )
                    }
                }
                walkers.forEachIndexed { index, walker ->
                    val markerColor = if (index == selectedIndex) Color(0xFF2D8CFF) else Color(0xFF4A5488)
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(
                                start = (walker.third.first * 240f).dp,
                                top = (walker.third.second * 220f).dp,
                            )
                            .clickable { selectedIndex = index },
                        shape = CircleShape,
                        color = markerColor,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = walker.first,
                            tint = Color.White,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(16.dp),
                        )
                    }
                }
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xCC0F1433),
                ) {
                    Text(
                        text = "시뮬레이션 지도",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Color(0xFFAAB4DB),
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = walkers[selectedIndex].first,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = walkers[selectedIndex].second,
                color = Color(0xFFAAB4DB),
                style = MaterialTheme.typography.bodySmall,
            )
            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onVideoCallClick),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Videocam,
                        contentDescription = "화상통화",
                        tint = Color(0xFF00D49B),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("화상통화 연결", color = Color(0xFFEAF0FF), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun GuardianAlertsTab(
    alerts: List<AlertItem>,
    onVideoCallClick: () -> Unit,
    onResolveClick: (String) -> Unit,
) {
    val unresolved = alerts.filter { !it.resolved }
    val resolved = alerts.filter { it.resolved }

    if (unresolved.isEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
        ) {
            Text(
                text = "미확인 이상감지 내역이 없습니다",
                modifier = Modifier.padding(16.dp),
                color = Color(0xFFAAB4DB),
            )
        }
    } else {
        unresolved.forEachIndexed { index, alert ->
            AlertCard(
                label = alert.label,
                labelColor = alert.labelColor,
                title = alert.title,
                content = alert.content,
                time = alert.time,
                onVideoCallClick = onVideoCallClick,
                onResolveClick = { onResolveClick(alert.id) },
            )
            if (index < unresolved.lastIndex) {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    if (resolved.isNotEmpty()) {
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "확인 완료 (${resolved.size})",
            color = Color(0xFF7D86B5),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(6.dp))
        resolved.forEachIndexed { index, alert ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0x8811173A)),
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "${alert.label} · ${alert.time}",
                        color = alert.labelColor.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.labelMedium,
                    )
                    Text(
                        text = alert.content,
                        color = Color(0x889CA7D5),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
            if (index < resolved.lastIndex) {
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

@Composable
private fun GuardianStatusTab(
    onVideoCallClick: () -> Unit,
) {
    StatusCard(
        title = "보행자 1 (김영수)",
        content = "배터리 72%\n서울시 강남구 테헤란로 152\n오늘 보행: 1.2km / 35분 / 이상감지 3",
        actionLabel = "화상통화 연결",
        onAction = onVideoCallClick,
    )

    Spacer(modifier = Modifier.height(10.dp))

    StatusCard(
        title = "보행자 2 (이수진)",
        content = "배터리 35%\n서울시 송파구 올림픽로 300\n오늘 보행: 0.4km / 12분 / 이상감지 1",
        actionLabel = "화상통화 연결",
        onAction = onVideoCallClick,
    )
}

@Composable
private fun StatusCard(
    title: String,
    content: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                color = Color(0xFFAAB4DB),
                style = MaterialTheme.typography.bodyMedium,
            )
            if (actionLabel != null && onAction != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier.clickable(onClick = onAction),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2150)),
                ) {
                    Text(
                        text = actionLabel,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        color = Color(0xFFDFE7FF),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
private fun AlertCard(
    label: String,
    labelColor: Color,
    title: String,
    content: String,
    time: String,
    onVideoCallClick: () -> Unit,
    onResolveClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF11173A)),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "$label  ·  $time",
                color = labelColor,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = title, color = Color(0xFFAAB4DB), style = MaterialTheme.typography.bodySmall)
            Text(text = content, color = Color.White, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionTile("화상통화", Icons.Outlined.Videocam, Color(0xFF00D49B), Modifier.weight(1f), onVideoCallClick)
                ActionTile("확인 완료", Icons.Outlined.Notifications, Color(0xFF7D86B5), Modifier.weight(1f), onResolveClick)
            }
        }
    }
}

@Composable
private fun ActionTile(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A214A)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = tint, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.size(6.dp))
            Text(label, color = Color(0xFFEAF0FF), style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun GuardianBottomBar(
    selectedTab: GuardianTab,
    unresolvedCount: Int,
    onTabClick: (GuardianTab) -> Unit,
) {
    val items = listOf(
        GuardianTab.HOME to Icons.Outlined.Home,
        GuardianTab.LOCATION to Icons.Outlined.LocationOn,
        GuardianTab.ALERTS to Icons.Outlined.Notifications,
        GuardianTab.STATUS to Icons.Outlined.BatteryStd,
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B102B)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            items.forEach { (tab, icon) ->
                val selected = tab == selectedTab
                Box {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { onTabClick(tab) },
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = tab.label,
                            tint = if (selected) Color(0xFF2D8CFF) else Color(0xFF6E78AA),
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tab.label,
                            color = if (selected) Color(0xFF2D8CFF) else Color(0xFF7A83AF),
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }

                    if (tab == GuardianTab.ALERTS && unresolvedCount > 0) {
                        Surface(
                            color = Color(0xFFFF3347),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(end = 2.dp),
                        ) {
                            Text(
                                text = unresolvedCount.coerceAtMost(9).toString(),
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp),
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }
        }
    }
}

private enum class GuardianTab(val label: String) {
    HOME("홈"),
    LOCATION("위치"),
    ALERTS("알림"),
    STATUS("상태"),
}
