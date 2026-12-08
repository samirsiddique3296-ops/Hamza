package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ChickenCatalog
import com.example.model.DeliverySlot
import com.example.model.PatnaArea
import com.example.ui.theme.BurgundyElevated
import com.example.ui.theme.BurnishedGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CrimsonAccent
import com.example.ui.theme.DeepGoldContainer
import com.example.ui.theme.DeepOxblood
import com.example.ui.theme.FreshBadgeGreen
import com.example.ui.theme.GarnetSurface
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.IvoryText
import com.example.ui.theme.OutlineCrimson
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.VelvetBackground
import com.example.ui.theme.WarmSandText

@Composable
fun HeroBannerSection(
    selectedArea: PatnaArea,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(196.dp)
            .clip(RoundedCornerShape(22.dp))
            .border(1.dp, GoldBorderSubtle, RoundedCornerShape(22.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_banner_1796697143575),
            contentDescription = "HAMZA Fresh Chicken Royal Cuts Banner",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            VelvetBackground.copy(alpha = 0.94f),
                            DeepOxblood.copy(alpha = 0.78f),
                            Color.Transparent
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            VelvetBackground.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = CrimsonAccent.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, BurnishedGold)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = RadiantGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(id = R.string.hero_badge),
                        style = MaterialTheme.typography.labelSmall,
                        color = ChampagneGold
                    )
                }
            }

            Column {
                Text(
                    text = stringResource(id = R.string.hero_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = IvoryText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Delivering in ${selectedArea.eta} to ${selectedArea.areaName}, Boring Road & Bakarganj",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmSandText
                )
            }
        }
    }
}

@Composable
fun FirstOrderCouponCard(
    isCouponApplied: Boolean,
    onToggleCoupon: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCouponApplied) DeepGoldContainer.copy(alpha = 0.75f) else GarnetSurface
        ),
        border = BorderStroke(
            width = 1.2.dp,
            color = if (isCouponApplied) RadiantGold else GoldBorderSubtle
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(RadiantGold, BurnishedGold)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocalOffer,
                        contentDescription = "First order coupon",
                        tint = VelvetBackground,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "₹20 OFF First Order",
                            style = MaterialTheme.typography.titleSmall,
                            color = RadiantGold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = VelvetBackground.copy(alpha = 0.6f),
                            border = BorderStroke(1.dp, BurnishedGold)
                        ) {
                            Text(
                                text = ChickenCatalog.COUPON_CODE,
                                style = MaterialTheme.typography.labelSmall,
                                color = ChampagneGold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isCouponApplied) {
                            "Coupon applied! ₹20 instant discount in your bill."
                        } else {
                            "Tap Apply to save ₹20 on your first Patna order."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmSandText
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(
                onClick = onToggleCoupon,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCouponApplied) FreshBadgeGreen else RadiantGold,
                    contentColor = if (isCouponApplied) IvoryText else VelvetBackground
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("coupon_toggle_button")
            ) {
                if (isCouponApplied) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Applied",
                        style = MaterialTheme.typography.labelMedium
                    )
                } else {
                    Text(
                        text = "Apply",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DeliverySlotAndAreaStrip(
    selectedSlot: DeliverySlot,
    selectedArea: PatnaArea,
    useWrappedAreaChips: Boolean,
    onSlotSelected: (DeliverySlot) -> Unit,
    onAreaSelected: (PatnaArea) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Choose Delivery Slot",
            style = MaterialTheme.typography.titleMedium,
            color = ChampagneGold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DeliverySlot.entries.forEach { slot ->
                val isSelected = slot == selectedSlot
                val containerColor by animateColorAsState(
                    targetValue = if (isSelected) CrimsonAccent else GarnetSurface,
                    label = "slotColor"
                )
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 64.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onSlotSelected(slot) }
                        .testTag("slot_card_${slot.name.lowercase()}"),
                    shape = RoundedCornerShape(16.dp),
                    color = containerColor,
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) RadiantGold else OutlineCrimson
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (slot == DeliverySlot.MORNING) {
                                Icons.Filled.WbSunny
                            } else {
                                Icons.Filled.NightsStay
                            },
                            contentDescription = slot.shortTitle,
                            tint = if (isSelected) RadiantGold else WarmSandText,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = slot.shortTitle,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) ChampagneGold else IvoryText
                            )
                            Text(
                                text = slot.timeWindow,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isSelected) IvoryText else WarmSandText,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Patna Delivery Zone",
                style = MaterialTheme.typography.titleSmall,
                color = WarmSandText
            )
            Text(
                text = "FREE Delivery • ${selectedArea.eta}",
                style = MaterialTheme.typography.labelSmall,
                color = RadiantGold
            )
        }

        if (useWrappedAreaChips) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PatnaArea.entries.forEach { area ->
                    PatnaAreaChip(
                        area = area,
                        isSelected = area == selectedArea,
                        onClick = { onAreaSelected(area) }
                    )
                }
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(PatnaArea.entries) { area ->
                    PatnaAreaChip(
                        area = area,
                        isSelected = area == selectedArea,
                        onClick = { onAreaSelected(area) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PatnaAreaChip(
    area: PatnaArea,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .testTag("area_chip_${area.name.lowercase()}"),
        shape = RoundedCornerShape(24.dp),
        color = if (isSelected) RadiantGold else BurgundyElevated,
        border = BorderStroke(
            width = 1.dp,
            color = if (isSelected) RadiantGold else GoldBorderSubtle
        )
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = area.areaName,
                style = MaterialTheme.typography.labelMedium,
                color = if (isSelected) VelvetBackground else IvoryText,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}
