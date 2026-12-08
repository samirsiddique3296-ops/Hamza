package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.DeliverySlot
import com.example.model.PatnaArea
import com.example.ui.theme.BurgundyElevated
import com.example.ui.theme.BurnishedGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepOxblood
import com.example.ui.theme.GarnetSurface
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.IvoryText
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.VelvetBackground
import com.example.ui.theme.WarmSandText

@Composable
fun TopBrandHeader(
    selectedArea: PatnaArea,
    selectedSlot: DeliverySlot,
    cartCount: Int,
    showCartButton: Boolean,
    onAreaSelected: (PatnaArea) -> Unit,
    onCartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var areaMenuExpanded by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = DeepOxblood
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(VelvetBackground, DeepOxblood)
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            val isWideHeader = maxWidth >= 600.dp

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, BurnishedGold, CircleShape)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.hamza_icon_fg_1796697140021),
                            contentDescription = "HAMZA Fresh Chicken Crest",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "HAMZA",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = if (isWideHeader) 22.sp else 20.sp,
                                letterSpacing = 1.6.sp
                            ),
                            color = RadiantGold,
                            maxLines = 1
                        )
                        Text(
                            text = "FRESH CHICKEN • PATNA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                letterSpacing = 1.1.sp
                            ),
                            color = ChampagneGold,
                            maxLines = 1
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (isWideHeader) {
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = GarnetSurface,
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldBorderSubtle)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Schedule,
                                    contentDescription = "Selected delivery slot",
                                    tint = RadiantGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${selectedSlot.shortTitle}: ${selectedSlot.timeWindow}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ChampagneGold,
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    Box {
                        Row(
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .background(GarnetSurface)
                                .border(1.dp, GoldBorderSubtle, RoundedCornerShape(24.dp))
                                .clickable { areaMenuExpanded = true }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                .testTag("header_area_selector"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "Delivery area",
                                tint = RadiantGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = selectedArea.areaName,
                                style = MaterialTheme.typography.labelMedium,
                                color = IvoryText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Icon(
                                imageVector = Icons.Filled.KeyboardArrowDown,
                                contentDescription = "Change Patna area",
                                tint = WarmSandText,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        DropdownMenu(
                            expanded = areaMenuExpanded,
                            onDismissRequest = { areaMenuExpanded = false },
                            modifier = Modifier.background(BurgundyElevated)
                        ) {
                            PatnaArea.entries.forEach { area ->
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text(
                                                text = "${area.areaName}, Patna",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = if (area == selectedArea) RadiantGold else IvoryText
                                            )
                                            Text(
                                                text = "ETA ${area.eta} • ${area.landmarkSample}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = WarmSandText
                                            )
                                        }
                                    },
                                    onClick = {
                                        onAreaSelected(area)
                                        areaMenuExpanded = false
                                    },
                                    modifier = Modifier.testTag("area_dropdown_${area.name.lowercase()}")
                                )
                            }
                        }
                    }

                    if (showCartButton) {
                        IconButton(
                            onClick = onCartClick,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(GarnetSurface)
                                .border(1.dp, GoldBorderSubtle, CircleShape)
                                .testTag("header_cart_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (cartCount > 0) {
                                        Badge(
                                            containerColor = RadiantGold,
                                            contentColor = VelvetBackground
                                        ) {
                                            Text(
                                                text = cartCount.toString(),
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ShoppingBag,
                                    contentDescription = "Open order cart",
                                    tint = ChampagneGold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
