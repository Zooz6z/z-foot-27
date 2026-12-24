package com.zeyad.zfoot27.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.zeyad.zfoot27.data.*
import com.zeyad.zfoot27.ui.components.DockTabItem
import com.zeyad.zfoot27.ui.components.FloatingGlassDock
import com.zeyad.zfoot27.ui.components.GlassHeaderBar
import com.zeyad.zfoot27.ui.screens.*
import com.zeyad.zfoot27.ui.theme.*
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import kotlinx.coroutines.launch

private enum class MainTab { PLAYERS, PACKS, GUIDE, COMPARE, SQUAD }

@Composable
fun ZFoot27App() {
    val context = LocalContext.current
    val repo = remember { EFootballRepository(context) }
    val scope = rememberCoroutineScope()
    val hazeState = rememberHazeState()

    var activeTab by remember { mutableStateOf(MainTab.PLAYERS) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var meta by remember { mutableStateOf(ApiMeta()) }
    var players by remember { mutableStateOf<List<PlayerCard>>(emptyList()) }
    var packs by remember { mutableStateOf<List<PackItem>>(emptyList()) }

    var selectedPlayer by remember { mutableStateOf<PlayerCard?>(null) }
    var compareA by remember { mutableStateOf<PlayerCard?>(null) }
    var compareB by remember { mutableStateOf<PlayerCard?>(null) }
    var squadSlots by remember { mutableStateOf<Map<String, PlayerCard>>(emptyMap()) }
    var pickingSlot by remember { mutableStateOf<String?>(null) }

    val dockTabs = remember {
        listOf(
            DockTabItem(MainTab.PLAYERS, "اللاعبين", Icons.Rounded.Groups),
            DockTabItem(MainTab.PACKS, "الباكدجات", Icons.Rounded.Style),
            DockTabItem(MainTab.GUIDE, "الدليل", Icons.Rounded.MenuBook),
            DockTabItem(MainTab.COMPARE, "مقارنة", Icons.Rounded.CompareArrows),
            DockTabItem(MainTab.SQUAD, "تشكيلتي", Icons.Rounded.SportsSoccer)
        )
    }

    fun loadData(force: Boolean = false) {
        scope.launch {
            isLoading = true
            errorMsg = null
            try {
                val res = repo.syncAndLoad(force)
                meta = res.meta
                players = res.players
                packs = res.packs
                if (compareA == null && players.size >= 2) {
                    compareA = players[0]
                    compareB = players[1]
                }
            } catch (e: Exception) {
                errorMsg = e.message ?: "تعذر الاتصال بالـ API"
            } finally {
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) { loadData(false) }

    Box(modifier = Modifier.fillMaxSize().background(ObsidianBg)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(hazeState)
                .background(
                    Brush.verticalGradient(
                        listOf(StadiumTopGlow, ObsidianBg, Color(0xFF0A0D10))
                    )
                )
        ) {
            Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                GlassHeaderBar(
                    meta = meta,
                    isLoading = isLoading,
                    onRefresh = { loadData(true) }
                )

                when {
                    isLoading && players.isEmpty() && activeTab != MainTab.GUIDE -> {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = TurfEmerald)
                                Spacer(Modifier.height(12.dp))
                                Text("جاري مزامنة قاعدة بيانات eFootball 2027...", color = TextPrimary)
                            }
                        }
                    }

                    errorMsg != null && players.isEmpty() && activeTab != MainTab.GUIDE -> {
                        Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("تعذر تحميل البيانات", color = EpicGold, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                Text(errorMsg ?: "", color = TextSecondary, textAlign = TextAlign.Center)
                                Spacer(Modifier.height(16.dp))
                                Button(
                                    onClick = { loadData(true) },
                                    colors = ButtonDefaults.buttonColors(containerColor = TurfEmerald)
                                ) { Text("إعادة المحاولة", color = Color.Black, fontWeight = FontWeight.Bold) }
                            }
                        }
                    }

                    else -> {
                        when (activeTab) {
                            MainTab.PLAYERS -> PlayersScreen(players) { selectedPlayer = it }
                            MainTab.PACKS -> PacksScreen(packs) { url ->
                                runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
                            }
                            MainTab.GUIDE -> GuideScreen()
                            MainTab.COMPARE -> CompareScreen(
                                players = players,
                                playerA = compareA,
                                playerB = compareB,
                                onPickA = { compareA = it },
                                onPickB = { compareB = it }
                            )
                            MainTab.SQUAD -> SquadScreen(
                                squad = squadSlots,
                                onSlotClick = { pickingSlot = it },
                                onAutoFill = {
                                    val positions = listOf("CF", "LWF", "RWF", "AMF", "CMF", "DMF", "LB", "CB1", "CB2", "RB", "GK")
                                    val used = mutableSetOf<String>()
                                    val filled = mutableMapOf<String, PlayerCard>()
                                    for (slot in positions) {
                                        val targetPos = if (slot.startsWith("CB")) "CB" else slot
                                        val match = players.firstOrNull { it.position == targetPos && it.id !in used }
                                            ?: players.firstOrNull { it.id !in used }
                                        if (match != null) {
                                            filled[slot] = match
                                            used.add(match.id)
                                        }
                                    }
                                    squadSlots = filled
                                },
                                onClear = { squadSlots = emptyMap() }
                            )
                        }
                    }
                }
            }
        }

        FloatingGlassDock(
            hazeState = hazeState,
            tabs = dockTabs,
            activeTab = activeTab,
            onSelect = { activeTab = it },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        )

        selectedPlayer?.let { player ->
            PlayerDetailDialog(
                player = player,
                onDismiss = { selectedPlayer = null },
                onCompare = {
                    compareA = player
                    activeTab = MainTab.COMPARE
                    selectedPlayer = null
                },
                onOpenSource = {
                    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(player.sourceUrl))) }
                }
            )
        }

        pickingSlot?.let { slot ->
            PlayerPickerDialog(
                slotTitle = "اختر لاعب لمركز ${slot.replace("1", "").replace("2", "")}",
                players = players,
                onPick = { picked ->
                    squadSlots = squadSlots + (slot to picked)
                    pickingSlot = null
                },
                onDismiss = { pickingSlot = null }
            )
        }
    }
}
