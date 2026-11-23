package com.ivor.ivormusic.ui.settings

import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ivor.ivormusic.R
import com.ivor.ivormusic.data.ThemePreferences

@Composable
internal fun VideoListLayoutChooser() {
    val context = LocalContext.current
    val prefs = remember { ThemePreferences(context) }
    val homeSelected by prefs.homeVideoListLayout.collectAsState()
    val otherSelected by prefs.videoListLayout.collectAsState()

    Column(modifier = Modifier.fillMaxWidth()) {
        SingleLayoutChooserSection(
            title = stringResource(R.string.sp_home_video_layout),
            subtitle = stringResource(R.string.sp_home_video_layout_sub),
            selected = homeSelected,
            onSelect = { prefs.setHomeVideoListLayout(it) }
        )

        SettingsDivider()

        SingleLayoutChooserSection(
            title = stringResource(R.string.sp_video_layout),
            subtitle = stringResource(R.string.sp_video_layout_sub),
            selected = otherSelected,
            onSelect = { prefs.setVideoListLayout(it) }
        )
    }
}

@Composable
private fun SingleLayoutChooserSection(
    title: String,
    subtitle: String,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf(
                ThemePreferences.VIDEO_LAYOUT_CARDS to R.string.sp_video_layout_cards,
                ThemePreferences.VIDEO_LAYOUT_COMPACT to R.string.sp_video_layout_compact,
                ThemePreferences.VIDEO_LAYOUT_GRID to R.string.sp_video_layout_grid,
            ).forEach { (id, label) ->
                LayoutTile(id, stringResource(label), id == selected) { onSelect(id) }
            }
        }
    }
}

@Composable
private fun LayoutPreview(id: String) {
    val block = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
    val line = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
    Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        when (id) {
            ThemePreferences.VIDEO_LAYOUT_CARDS -> repeat(2) {
                Box(Modifier.fillMaxWidth().aspectRatio(16f / 9f).clip(RoundedCornerShape(6.dp)).background(block))
                Box(Modifier.fillMaxWidth(0.8f).height(4.dp).clip(RoundedCornerShape(2.dp)).background(line))
            }
            ThemePreferences.VIDEO_LAYOUT_COMPACT -> repeat(4) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.width(26.dp).height(16.dp).clip(RoundedCornerShape(4.dp)).background(block))
                    Box(Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)).background(line))
                }
            }
            else -> repeat(3) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(2) {
                        Box(Modifier.weight(1f).aspectRatio(16f / 11f).clip(RoundedCornerShape(5.dp)).background(block))
                    }
                }
            }
        }
    }
}
