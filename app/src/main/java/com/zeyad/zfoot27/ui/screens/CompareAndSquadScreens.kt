package com.zeyad.zfoot27.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.zeyad.zfoot27.data.PlayerCard
import com.zeyad.zfoot27.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun CompareScreen(
    players: List<PlayerCard>,
    playerA: PlayerCard?,
    playerB: PlayerCard?,
    onPickA: (PlayerCard) -> Unit,
    onPickB: (PlayerCard) -> Unit
) {
    var pickSide by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CompareSlotCard("لاعب 1", playerA, TurfEmerald, Modifier.weight(1f)) { pickSide = "A" }
            CompareSlotCard("لاعب 2", playerB, EpicGold, Modifier.weight(1f)) { pickSide = "B" }
        }
        Spacer(Modifier.height(16.dp))
        if (playerA != null && playerB != null) {
            StatCompareRow("Base OVR", playerA.overall, playerB.overall, 105)
            StatCompareRow("Max OVR", playerA.maxOverall, playerB.maxOverall, 110)
            StatCompareRow(
                "التطور (+Pts)",
                (playerA.maxOverall - playerA.overall).coerceAtLeast(0),
                (playerB.maxOverall - playerB.overall).coerceAtLeast(0),
                20
            )
        }
    }

    pickSide?.let { side ->
        PlayerPickerDialog(
            slotTitle = if (side == "A") "اختر اللاعب الأول" else "اختر اللاعب الثاني",
            players = players,
            onPick = { p ->
                if (side == "A") onPickA(p) else onPickB(p)
                pickSide = null
            },
            onDismiss = { pickSide = null }
        )
    }
}

@Composable
private fun CompareSlotCard(
    label: String,
    player: PlayerCard?,
    accent: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(CardSurface)
            .border(1.dp, accent.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, color = accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        if (player != null) {
            AsyncImage(model = player.imageUrl, contentDescription = player.name, modifier = Modifier.height(98.dp))
            Spacer(Modifier.height(6.dp))
            Text(player.name, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("${player.position} • MAX ${player.maxOverall}", color = TextSecondary, fontSize = 11.sp)
        } else {
            Text("اضغط للاختيار", color = TextSecondary, modifier = Modifier.padding(vertical = 36.dp))
        }
    }
}

@Composable
private fun StatCompareRow(label: String, valA: Int, valB: Int, maxVal: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(CardSurface)
            .border(1.dp, GlassRim, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("$valA", color = TurfEmerald, fontWeight = FontWeight.ExtraBold)
            Text(label, color = TextPrimary, fontSize = 12.sp)
            Text("$valB", color = EpicGold, fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LinearProgressIndicator(
                progress = { (valA.toFloat() / maxVal).coerceIn(0f, 1f) },
                color = TurfEmerald,
                trackColor = Color.White.copy(alpha = 0.1f),
                modifier = Modifier.weight(1f).height(6.dp).clip(CircleShape)
            )
            LinearProgressIndicator(
                progress = { (valB.toFloat() / maxVal).coerceIn(0f, 1f) },
                color = EpicGold,
                trackColor = Color.White.copy(alpha = 0.1f),
                modifier = Modifier.weight(1f).height(6.dp).clip(CircleShape)
            )
        }
    }
}

@Composable
fun SquadScreen(
    squad: Map<String, PlayerCard>,
    onSlotClick: (String) -> Unit,
    onAutoFill: () -> Unit,
    onClear: () -> Unit
) {
    val avgMax = if (squad.isEmpty()) 0 else squad.values.map { it.maxOverall }.average().roundToInt()
    val rows = listOf(
        listOf("LWF", "CF", "RWF"),
        listOf("AMF", "DMF", "CMF"),
        listOf("LB", "CB1", "CB2", "RB"),
        listOf("GK")
    )

    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("4-3-3 • متوسط التشكيلة: $avgMax", color = EpicGold, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                TextButton(onClick = onClear) { Text("مسح", color = TextSecondary) }
                Button(
                    onClick = onAutoFill,
                    colors = ButtonDefaults.buttonColors(containerColor = TurfEmerald),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("أقوى 11 لاعب", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(bottom = 108.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF0A2E1E), Color(0xFF061E14))))
                .border(1.dp, TurfEmerald.copy(alpha = 0.45f), RoundedCornerShape(24.dp))
                .padding(vertical = 14.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            rows.forEach { line ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    line.forEach { slot ->
                        val p = squad[slot]
                        Column(
                            modifier = Modifier
                                .width(76.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.Black.copy(alpha = 0.36f))
                                .border(1.dp, if (p != null) EpicGold.copy(0.65f) else GlassRim, RoundedCornerShape(14.dp))
                                .clickable { onSlotClick(slot) }
                                .padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = slot.replace("1", "").replace("2", ""),
                                color = TurfEmerald,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (p != null) {
                                Text("${p.maxOverall}", color = EpicGold, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
                                Text(
                                    text = p.name.substringAfterLast(" "),
                                    color = TextPrimary,
                                    fontSize = 10.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            } else {
                                Icon(Icons.Rounded.Add, null, tint = TextSecondary, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlayerPickerDialog(
    slotTitle: String,
    players: List<PlayerCard>,
    onPick: (PlayerCard) -> Unit,
    onDismiss: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(players, query) {
        players.filter {
            query.isBlank() ||
                it.name.contains(query, ignoreCase = true) ||
                it.position.contains(query, ignoreCase = true)
        }.take(40)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        title = { Text(slotTitle, color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.heightIn(max = 360.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("ابحث بالاسم أو المركز...", color = TextSecondary) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedBorderColor = TurfEmerald,
                        unfocusedBorderColor = GlassRim
                    )
                )
                Spacer(Modifier.height(8.dp))
                LazyColumn {
                    items(filtered, key = { it.id }) { p ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onPick(p) }
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${p.position} • ${p.name}",
                                color = TextPrimary,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text("${p.maxOverall}", color = EpicGold, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("إغلاق", color = TurfEmerald) }
        }
    )
}
