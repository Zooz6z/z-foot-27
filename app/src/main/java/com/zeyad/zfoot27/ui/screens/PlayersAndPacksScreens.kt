package com.zeyad.zfoot27.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.zeyad.zfoot27.data.EventsGuideData
import com.zeyad.zfoot27.data.PackItem
import com.zeyad.zfoot27.data.PlayerCard
import com.zeyad.zfoot27.ui.components.GlassPillBadge
import com.zeyad.zfoot27.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun PlayersScreen(
    players: List<PlayerCard>,
    onPlayerClick: (PlayerCard) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var posFilter by remember { mutableStateOf("ALL") }
    val positions = listOf("ALL", "CF", "SS", "LWF", "RWF", "AMF", "CMF", "DMF", "CB", "LB", "RB", "GK")

    val filtered = remember(players, query, posFilter) {
        players.filter { p ->
            (posFilter == "ALL" || p.position.equals(posFilter, ignoreCase = true)) &&
                (query.isBlank() ||
                    p.name.contains(query, ignoreCase = true) ||
                    p.position.contains(query, ignoreCase = true) ||
                    p.cardType.contains(query, ignoreCase = true))
        }
    }

    Column(Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("ابحث في 600+ لاعب eFootball 2027...", color = TextSecondary) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = TurfEmerald) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = "مسح", tint = TextSecondary)
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TurfEmerald,
                unfocusedBorderColor = GlassRim,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                focusedContainerColor = CardSurface.copy(alpha = 0.9f),
                unfocusedContainerColor = CardSurface.copy(alpha = 0.72f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(positions) { pos ->
                val active = pos == posFilter
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (active) TurfEmerald else CardSurface)
                        .border(1.dp, if (active) TurfEmerald else GlassRim, RoundedCornerShape(14.dp))
                        .clickable { posFilter = pos }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = pos,
                        color = if (active) Color.Black else TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 112.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.id }) { player ->
                PlayerGridCard(player = player) { onPlayerClick(player) }
            }
        }
    }
}

@Composable
private fun PlayerGridCard(player: PlayerCard, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(CardSurface)
            .border(1.dp, GlassRim, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = player.position,
                color = TurfEmerald,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp
            )
            GlassPillBadge(text = "MAX ${player.maxOverall}", accent = EpicGold)
        }
        Spacer(Modifier.height(6.dp))
        AsyncImage(
            model = player.imageUrl,
            contentDescription = player.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(126.dp)
                .fillMaxWidth()
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = player.name,
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "Base ${player.overall} • ${player.cardType}",
            color = TextSecondary,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun PacksScreen(
    packs: List<PackItem>,
    onOpenUrl: (String) -> Unit
) {
    var expandedPackId by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(packs, key = { it.id }) { pack ->
            val guide = remember(pack.id) { EventsGuideData.matchUnlockGuideForPack(pack.category, pack.title) }
            val expanded = expandedPackId == pack.id

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CardSurface)
                    .border(1.dp, if (expanded) TurfEmerald.copy(alpha = 0.6f) else GlassRim, RoundedCornerShape(20.dp))
                    .clickable { expandedPackId = if (expanded) null else pack.id }
                    .padding(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            GlassPillBadge(text = pack.category, accent = EpicGold)
                            Text(pack.releaseDate, color = TextSecondary, fontSize = 11.sp)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(pack.title, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "${pack.playerCount} لاعب • اضغط لمعرفة إزاي تجيبه",
                            color = TurfEmerald,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = TextPrimary
                    )
                }

                AnimatedVisibility(visible = expanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(CardElevated)
                            .padding(12.dp)
                    ) {
                        Text("التكلفة: ${guide.costSummary}", color = EpicGold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("الأحداث المطلوبة عشان تجيبه:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(Modifier.height(4.dp))
                        guide.requiredEvents.forEach { step ->
                            Text("• $step", color = TextPrimary.copy(alpha = 0.88f), fontSize = 12.sp, lineHeight = 18.sp)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("نصيحة ذكية: ${guide.proTip}", color = ShowTimeCyan, fontSize = 12.sp, lineHeight = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        TextButton(
                            onClick = { onOpenUrl(pack.sourceUrl) },
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(Icons.Rounded.OpenInNew, null, tint = TurfEmerald, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("عرض كل لاعبي الباكدج أونلاين", color = TurfEmerald, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlayerDetailDialog(
    player: PlayerCard,
    onDismiss: () -> Unit,
    onCompare: () -> Unit,
    onOpenSource: () -> Unit
) {
    var managerBoost by remember { mutableStateOf(3f) }
    val simulatedOvr = (player.maxOverall + managerBoost.roundToInt() - 3).coerceAtMost(112)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        title = {
            Column {
                Text(player.name, color = TextPrimary, fontWeight = FontWeight.ExtraBold)
                Text("${player.position} • ${player.cardType}", color = TurfEmerald, fontSize = 12.sp)
            }
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                AsyncImage(model = player.imageUrl, contentDescription = player.name, modifier = Modifier.height(164.dp))
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GlassPillBadge("Base ${player.overall}", ShowTimeCyan)
                    GlassPillBadge("Max ${player.maxOverall}", EpicGold)
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    "محاكي المدرب + Double Booster: $simulatedOvr OVR",
                    color = EpicGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Slider(
                    value = managerBoost,
                    onValueChange = { managerBoost = it },
                    valueRange = 0f..5f,
                    steps = 4,
                    colors = SliderDefaults.colors(thumbColor = EpicGold, activeTrackColor = TurfEmerald)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onOpenSource) { Text("كل الطاقات", color = TurfEmerald, fontWeight = FontWeight.Bold) }
        },
        dismissButton = {
            TextButton(onClick = onCompare) { Text("قارن اللاعب", color = EpicGold, fontWeight = FontWeight.Bold) }
        }
    )
}
