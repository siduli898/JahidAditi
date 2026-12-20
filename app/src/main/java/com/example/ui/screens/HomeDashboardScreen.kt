package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ScreenShare
import androidx.compose.material.icons.outlined.BatteryAlert
import androidx.compose.material.icons.outlined.BatteryChargingFull
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.util.Formatters
import com.example.data.model.ActivityEvent
import com.example.data.model.AuthSession
import com.example.data.model.ChildDevice
import com.example.data.model.ConnectionState
import com.example.data.model.LicenseInfo
import com.example.data.model.StreamMode
import com.example.ui.components.ChildAvatarBadge
import com.example.ui.components.ConnectionStatusPill
import com.example.ui.components.QuickActionTile
import com.example.ui.components.SoftSurfaceCard
import com.example.ui.components.TrialBadgePill
import com.example.ui.theme.LowBatteryAmber
import com.example.ui.theme.TabularNumericStyle

@Composable
fun HomeDashboardScreen(
    authSession: AuthSession,
    connectionState: ConnectionState,
    licenseInfo: LicenseInfo,
    devices: List<ChildDevice>,
    selectedDeviceId: String?,
    recentEvents: List<ActivityEvent>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onOpenPairing: () -> Unit,
    onOpenAccount: () -> Unit,
    onSelectDevice: (String) -> Unit,
    onStartStream: (ChildDevice, StreamMode) -> Unit,
    onOpenMap: (ChildDevice) -> Unit,
    onUnpairDevice: (String) -> Unit,
) {
    var pendingUnpair by remember { mutableStateOf<ChildDevice?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize(),
        ) {
            if (isRefreshing) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Header
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (authSession.parentName.isNotBlank()) {
                                        "Hello, ${authSession.parentName.substringBefore(" ")}"
                                    } else {
                                        stringResource(R.string.app_name)
                                    },
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = if (authSession.lastSyncAtMs > 0L) {
                                        "Last synced ${Formatters.formatRelativeTime(authSession.lastSyncAtMs)}"
                                    } else {
                                        "Ready to pair child device"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            IconButton(
                                onClick = onRefresh,
                                modifier = Modifier.testTag("refresh_devices_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Refresh,
                                    contentDescription = stringResource(R.string.cd_refresh),
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            ConnectionStatusPill(state = connectionState)
                            TrialBadgePill(license = licenseInfo, onClick = onOpenAccount)
                        }
                    }
                }

                // Empty State vs Paired Devices
                if (devices.isEmpty()) {
                    item {
                        SoftSurfaceCard {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_empty_devices),
                                    contentDescription = stringResource(R.string.cd_empty_devices),
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(170.dp)
                                        .clip(MaterialTheme.shapes.medium),
                                )
                                Text(
                                    text = stringResource(R.string.empty_devices_title),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                )
                                Text(
                                    text = stringResource(R.string.empty_devices_body),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                )
                                Spacer(Modifier.height(4.dp))
                                Button(
                                    onClick = onOpenPairing,
                                    shape = MaterialTheme.shapes.medium,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("empty_pair_button"),
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(stringResource(R.string.action_pair_device))
                                }
                            }
                        }
                    }

                    // Feature overview chips for first-run clarity
                    item {
                        SoftSurfaceCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                            Text(
                                text = "Available After Pairing",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                QuickActionTile(
                                    icon = Icons.AutoMirrored.Outlined.ScreenShare,
                                    label = "Screen",
                                    onClick = onOpenPairing,
                                    modifier = Modifier.weight(1f),
                                    containerColor = MaterialTheme.colorScheme.surface,
                                )
                                QuickActionTile(
                                    icon = Icons.Outlined.Videocam,
                                    label = "Camera",
                                    onClick = onOpenPairing,
                                    modifier = Modifier.weight(1f),
                                    containerColor = MaterialTheme.colorScheme.surface,
                                )
                                QuickActionTile(
                                    icon = Icons.Outlined.Mic,
                                    label = "Audio",
                                    onClick = onOpenPairing,
                                    modifier = Modifier.weight(1f),
                                    containerColor = MaterialTheme.colorScheme.surface,
                                )
                                QuickActionTile(
                                    icon = Icons.Outlined.LocationOn,
                                    label = "Location",
                                    onClick = onOpenPairing,
                                    modifier = Modifier.weight(1f),
                                    containerColor = MaterialTheme.colorScheme.surface,
                                )
                            }
                        }
                    }
                } else {
                    items(devices, key = { it.id }) { device ->
                        ChildDeviceCard(
                            device = device,
                            isSelected = device.id == selectedDeviceId,
                            onSelect = { onSelectDevice(device.id) },
                            onStartStream = { mode -> onStartStream(device, mode) },
                            onOpenMap = { onOpenMap(device) },
                            onRequestUnpair = { pendingUnpair = device },
                        )
                    }
                }

                // Recent activity log
                if (recentEvents.isNotEmpty()) {
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(top = 6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "Recent Activity",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    items(recentEvents.take(8), key = { it.id }) { event ->
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = event.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = event.detail,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Text(
                                    text = Formatters.formatRelativeTime(event.createdAt),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    pendingUnpair?.let { target ->
        AlertDialog(
            onDismissRequest = { pendingUnpair = null },
            title = { Text("Unpair ${target.name}?") },
            text = {
                Text("This removes the child device from your dashboard. You can re-pair it anytime with a new 6-digit code.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUnpairDevice(target.id)
                        pendingUnpair = null
                    },
                ) {
                    Text("Unpair", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingUnpair = null }) {
                    Text("Cancel")
                }
            },
        )
    }
}

@Composable
private fun ChildDeviceCard(
    device: ChildDevice,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onStartStream: (StreamMode) -> Unit,
    onOpenMap: () -> Unit,
    onRequestUnpair: () -> Unit,
) {
    val batteryTint = when {
        device.isCharging -> MaterialTheme.colorScheme.primary
        device.batteryPercent in 1..20 -> LowBatteryAmber
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val batteryIcon = when {
        device.isCharging -> Icons.Outlined.BatteryChargingFull
        device.batteryPercent in 1..20 -> Icons.Outlined.BatteryAlert
        else -> Icons.Outlined.BatteryStd
    }

    SoftSurfaceCard(
        containerColor = if (isSelected) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.surfaceContainerLow
        },
        modifier = Modifier
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onSelect)
            .testTag("device_card_${device.id}"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ChildAvatarBadge(name = device.name, isOnline = device.isOnline)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = device.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${if (device.isOnline) "Online" else "Offline"} • ${device.model} • Android ${device.androidVersion}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            IconButton(
                onClick = onRequestUnpair,
                modifier = Modifier.testTag("unpair_${device.id}"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.DeleteOutline,
                    contentDescription = "Unpair ${device.name}",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Compact status row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(batteryIcon, contentDescription = null, tint = batteryTint, modifier = Modifier.size(16.dp))
                    Text(
                        text = "${device.batteryPercent}%",
                        style = MaterialTheme.typography.labelMedium.merge(TabularNumericStyle),
                        color = batteryTint,
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(50),
                color = if (device.antiUninstallEnabled) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Shield,
                        contentDescription = null,
                        tint = if (device.antiUninstallEnabled) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        },
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = if (device.antiUninstallEnabled) "PIN Locked" else "Guard Off",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (device.antiUninstallEnabled) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        },
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = Formatters.formatRelativeTime(device.lastSeenAt),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Spacer(Modifier.height(14.dp))

        // Quick 1-tap launchers for live WebRTC & Location
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            QuickActionTile(
                icon = Icons.AutoMirrored.Outlined.ScreenShare,
                label = stringResource(R.string.action_screen),
                onClick = { onStartStream(StreamMode.SCREEN) },
                modifier = Modifier.weight(1f),
                testTag = "quick_screen_${device.id}",
            )
            QuickActionTile(
                icon = Icons.Outlined.Videocam,
                label = stringResource(R.string.action_camera),
                onClick = { onStartStream(StreamMode.CAMERA_BACK) },
                modifier = Modifier.weight(1f),
                testTag = "quick_camera_${device.id}",
            )
            QuickActionTile(
                icon = Icons.Outlined.Mic,
                label = stringResource(R.string.action_audio),
                onClick = { onStartStream(StreamMode.AUDIO) },
                modifier = Modifier.weight(1f),
                testTag = "quick_audio_${device.id}",
            )
            QuickActionTile(
                icon = Icons.Outlined.LocationOn,
                label = stringResource(R.string.action_locate),
                onClick = onOpenMap,
                modifier = Modifier.weight(1f),
                testTag = "quick_locate_${device.id}",
            )
        }
    }
}
