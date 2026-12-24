package com.zeyad.zfoot27.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zeyad.zfoot27.data.EventsGuideData
import com.zeyad.zfoot27.ui.components.GlassPillBadge
import com.zeyad.zfoot27.ui.theme.*

private enum class GuideSection(val title: String) {
    PACK_EVENTS("الباكدجات والأحداث"),
    NEW_FEATURES("الإضافات الجديدة"),
    GAME_MESSAGES("رسائل اللعبة")
}

@Composable
fun GuideScreen() {
    var activeSection by remember { mutableStateOf(GuideSection.PACK_EVENTS) }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GuideSection.entries.forEach { section ->
                val selected = section == activeSection
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) TurfEmerald else CardSurface)
                        .border(1.dp, if (selected) TurfEmerald else GlassRim, RoundedCornerShape(14.dp))
                        .clickable { activeSection = section }
                        .padding(vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = section.title,
                        color = if (selected) Color.Black else TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        maxLines = 1
                    )
                }
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (activeSection) {
                GuideSection.PACK_EVENTS -> {
                    items(EventsGuideData.packUnlockGuides, key = { it.id }) { item ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(CardSurface)
                                .border(1.dp, GlassRim, RoundedCornerShape(20.dp))
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.packType,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(Modifier.width(8.dp))
                                GlassPillBadge(text = item.badge, accent = EpicGold)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "التكلفة: ${item.costSummary}",
                                color = TurfEmerald,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            item.requiredEvents.forEach { step ->
                                Text(
                                    text = "• $step",
                                    color = TextPrimary.copy(alpha = 0.9f),
                                    fontSize = 12.sp,
                                    lineHeight = 19.sp
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(CardElevated)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = "نصيحة: ${item.proTip}",
                                    color = ShowTimeCyan,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                GuideSection.NEW_FEATURES -> {
                    items(EventsGuideData.featureExplainers, key = { it.id }) { feat ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(CardSurface)
                                .border(1.dp, GlassRim, RoundedCornerShape(20.dp))
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = feat.title,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                GlassPillBadge(text = feat.tag, accent = TurfEmerald)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = feat.summary,
                                color = TextPrimary.copy(alpha = 0.9f),
                                fontSize = 13.sp,
                                lineHeight = 20.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(CardElevated)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = "إزاي تستخدمها: ${feat.howToUse}",
                                    color = EpicGold,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                GuideSection.GAME_MESSAGES -> {
                    items(EventsGuideData.gameMessagesGuide, key = { it.id }) { msg ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(CardSurface)
                                .border(1.dp, GlassRim, RoundedCornerShape(20.dp))
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = msg.title,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                GlassPillBadge(text = msg.category, accent = ShowTimeCyan)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = msg.meaning,
                                color = TextPrimary.copy(alpha = 0.9f),
                                fontSize = 13.sp,
                                lineHeight = 20.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "تعمل إيه: ${msg.actionToTake}",
                                color = TurfEmerald,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
