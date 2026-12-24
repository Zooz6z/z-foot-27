package com.zeyad.zfoot27.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zeyad.zfoot27.data.ApiMeta
import com.zeyad.zfoot27.ui.theme.*
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass

data class DockTabItem<T>(
    val id: T,
    val label: String,
    val icon: ImageVector
)

@Composable
fun GlassHeaderBar(
    meta: ApiMeta,
    isLoading: Boolean,
    onRefresh: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Z-Foot 27",
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.width(8.dp))
                GlassPillBadge(text = "v${meta.gameVersion}", accent = TurfEmerald)
            }
            Spacer(Modifier.height(2.dp))
            Text(
                text = "${meta.totalPlayers} لاعب • ${meta.totalPacks} باكدج • API حقيقي",
                color = TextSecondary,
                fontSize = 12.sp
            )
        }
        IconButton(onClick = onRefresh, enabled = !isLoading) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = "تحديث البيانات",
                tint = if (isLoading) EpicGold else TextPrimary
            )
        }
    }
}

@Composable
fun GlassPillBadge(
    text: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(accent.copy(alpha = 0.18f))
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            color = accent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun <T> FloatingGlassDock(
    hazeState: HazeState,
    tabs: List<DockTabItem<T>>,
    activeTab: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    val dockShape = RoundedCornerShape(28.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(68.dp)
            .clip(dockShape)
            .hazeGlass(
                input = HazeInput.Backdrop(hazeState),
                style = GlassStyle.regular.then {
                    tint(GlassTintDark.copy(alpha = 0.48f))
                    shape(dockShape)
                }
            )
            .border(1.dp, GlassRim, dockShape)
            .padding(horizontal = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEach { tab ->
            val selected = tab.id == activeTab
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (selected) TurfEmerald.copy(alpha = 0.22f) else Color.Transparent)
                    .clickable { onSelect(tab.id) }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = tab.icon,
                    contentDescription = tab.label,
                    tint = if (selected) TurfEmerald else TextPrimary.copy(alpha = 0.68f),
                    modifier = Modifier.size(21.dp)
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = tab.label,
                    color = if (selected) TextPrimary else TextSecondary,
                    fontSize = 10.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
    }
}
