package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ChickenCatalog
import com.example.model.CartItem
import com.example.model.DeliverySlot
import com.example.model.OrderUiState
import com.example.model.PatnaArea
import com.example.ui.theme.BurgundyElevated
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CrimsonAccent
import com.example.ui.theme.DeepGoldContainer
import com.example.ui.theme.DeepOxblood
import com.example.ui.theme.FreshBadgeGreen
import com.example.ui.theme.GarnetSurface
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedRoseText
import com.example.ui.theme.OutlineCrimson
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.VelvetBackground
import com.example.ui.theme.WarmSandText
import com.example.ui.theme.WhatsAppDark
import com.example.ui.theme.WhatsAppEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutBottomSheet(
    uiState: OrderUiState,
    onDismiss: () -> Unit,
    onIncrementItem: (CartItem) -> Unit,
    onDecrementItem: (CartItem) -> Unit,
    onClearCart: () -> Unit,
    onSelectSlot: (DeliverySlot) -> Unit,
    onSelectArea: (PatnaArea) -> Unit,
    onNameChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onToggleCoupon: () -> Unit,
    onWhatsAppCheckout: () -> Unit,
    onCopySummary: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = DeepOxblood,
        contentColor = IvoryText
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            CheckoutOrderContent(
                uiState = uiState,
                isDesktopSidePanel = false,
                onIncrementItem = onIncrementItem,
                onDecrementItem = onDecrementItem,
                onClearCart = onClearCart,
                onSelectSlot = onSelectSlot,
                onSelectArea = onSelectArea,
                onNameChange = onNameChange,
                onAddressChange = onAddressChange,
                onToggleCoupon = onToggleCoupon,
                onWhatsAppCheckout = onWhatsAppCheckout,
                onCopySummary = onCopySummary,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .navigationBarsPadding()
                    .padding(bottom = 20.dp)
            )
        }
    }
}

@Composable
fun DesktopCheckoutSidePanel(
    uiState: OrderUiState,
    onIncrementItem: (CartItem) -> Unit,
    onDecrementItem: (CartItem) -> Unit,
    onClearCart: () -> Unit,
    onSelectSlot: (DeliverySlot) -> Unit,
    onSelectArea: (PatnaArea) -> Unit,
    onNameChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onToggleCoupon: () -> Unit,
    onWhatsAppCheckout: () -> Unit,
    onCopySummary: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxHeight()
            .padding(top = 12.dp, end = 16.dp, bottom = 16.dp)
            .testTag("desktop_checkout_side_panel"),
        shape = RoundedCornerShape(22.dp),
        color = DeepOxblood,
        border = BorderStroke(1.dp, GoldBorderSubtle),
        shadowElevation = 6.dp
    ) {
        CheckoutOrderContent(
            uiState = uiState,
            isDesktopSidePanel = true,
            onIncrementItem = onIncrementItem,
            onDecrementItem = onDecrementItem,
            onClearCart = onClearCart,
            onSelectSlot = onSelectSlot,
            onSelectArea = onSelectArea,
            onNameChange = onNameChange,
            onAddressChange = onAddressChange,
            onToggleCoupon = onToggleCoupon,
            onWhatsAppCheckout = onWhatsAppCheckout,
            onCopySummary = onCopySummary,
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(18.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CheckoutOrderContent(
    uiState: OrderUiState,
    isDesktopSidePanel: Boolean,
    onIncrementItem: (CartItem) -> Unit,
    onDecrementItem: (CartItem) -> Unit,
    onClearCart: () -> Unit,
    onSelectSlot: (DeliverySlot) -> Unit,
    onSelectArea: (PatnaArea) -> Unit,
    onNameChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onToggleCoupon: () -> Unit,
    onWhatsAppCheckout: () -> Unit,
    onCopySummary: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Your Fresh Order",
                    style = MaterialTheme.typography.headlineSmall,
                    color = RadiantGold
                )
                Text(
                    text = if (uiState.totalItemCount > 0) {
                        "${uiState.totalItemCount} pack(s) • Direct WhatsApp checkout"
                    } else {
                        "Select fresh cuts to order on WhatsApp"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = WarmSandText
                )
            }

            if (uiState.cartItems.isNotEmpty()) {
                TextButton(
                    onClick = onClearCart,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("clear_cart_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Clear cart",
                        tint = MutedRoseText,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear", color = MutedRoseText)
                }
            }
        }

        if (uiState.cartItems.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = GarnetSurface,
                border = BorderStroke(1.dp, OutlineCrimson)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        tint = RadiantGold,
                        modifier = Modifier.size(34.dp)
                    )
                    Text(
                        text = "Your basket is empty",
                        style = MaterialTheme.typography.titleMedium,
                        color = IvoryText
                    )
                    Text(
                        text = "Choose 500g or 1 Kg packs from Curry Cut, Biryani Cut, Boneless, or Marinated cuts.",
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmSandText,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                uiState.cartItems.forEach { item ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = GarnetSurface,
                        border = BorderStroke(1.dp, OutlineCrimson)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.product.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = IvoryText
                                )
                                Text(
                                    text = "${item.weight.label} • ₹${item.unitPrice} each",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ChampagneGold
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(BurgundyElevated)
                                        .border(1.dp, GoldBorderSubtle, RoundedCornerShape(10.dp)),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = { onDecrementItem(item) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("sheet_dec_${item.key}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Remove,
                                            contentDescription = "Decrease ${item.product.name}",
                                            tint = RadiantGold
                                        )
                                    }
                                    Text(
                                        text = item.quantity.toString(),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = IvoryText
                                    )
                                    IconButton(
                                        onClick = { onIncrementItem(item) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("sheet_inc_${item.key}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Add,
                                            contentDescription = "Increase ${item.product.name}",
                                            tint = RadiantGold
                                        )
                                    }
                                }
                                Text(
                                    text = "₹${item.lineTotal}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = RadiantGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Delivery Slot Selection
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Delivery Slot",
                style = MaterialTheme.typography.titleSmall,
                color = ChampagneGold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DeliverySlot.entries.forEach { slot ->
                    val isSelected = slot == uiState.selectedSlot
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectSlot(slot) }
                            .testTag("sheet_slot_${slot.name.lowercase()}"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) CrimsonAccent else GarnetSurface,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) RadiantGold else OutlineCrimson
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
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
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = slot.shortTitle,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isSelected) ChampagneGold else IvoryText
                                )
                                Text(
                                    text = slot.timeWindow,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = WarmSandText
                                )
                            }
                        }
                    }
                }
            }
        }

        // Patna Area Selection
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Patna Area (${uiState.selectedArea.areaName})",
                style = MaterialTheme.typography.titleSmall,
                color = ChampagneGold
            )
            if (isDesktopSidePanel) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PatnaArea.entries.forEach { area ->
                        CheckoutAreaChip(
                            area = area,
                            isSelected = area == uiState.selectedArea,
                            onSelect = { onSelectArea(area) }
                        )
                    }
                }
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(PatnaArea.entries) { area ->
                        CheckoutAreaChip(
                            area = area,
                            isSelected = area == uiState.selectedArea,
                            onSelect = { onSelectArea(area) }
                        )
                    }
                }
            }
        }

        // Optional Customer Details for faster Patna delivery
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = uiState.customerName,
                onValueChange = onNameChange,
                label = { Text("Your Name (Optional)") },
                placeholder = { Text("e.g., Danish / Amit") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RadiantGold,
                    unfocusedBorderColor = OutlineCrimson,
                    focusedLabelColor = RadiantGold,
                    unfocusedLabelColor = WarmSandText,
                    focusedTextColor = IvoryText,
                    unfocusedTextColor = IvoryText
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customer_name_input")
            )

            OutlinedTextField(
                value = uiState.customerAddress,
                onValueChange = onAddressChange,
                label = { Text("House / Flat / Landmark in ${uiState.selectedArea.areaName}") },
                placeholder = { Text(uiState.selectedArea.landmarkSample) },
                singleLine = false,
                maxLines = 2,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RadiantGold,
                    unfocusedBorderColor = OutlineCrimson,
                    focusedLabelColor = RadiantGold,
                    unfocusedLabelColor = WarmSandText,
                    focusedTextColor = IvoryText,
                    unfocusedTextColor = IvoryText
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customer_address_input")
            )
        }

        // ₹20 First-Order Coupon Toggle
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable { onToggleCoupon() }
                .testTag("sheet_coupon_toggle"),
            shape = RoundedCornerShape(14.dp),
            color = if (uiState.isCouponApplied) DeepGoldContainer.copy(alpha = 0.8f) else GarnetSurface,
            border = BorderStroke(
                width = 1.dp,
                color = if (uiState.isCouponApplied) RadiantGold else GoldBorderSubtle
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (uiState.isCouponApplied) {
                            Icons.Filled.CheckCircle
                        } else {
                            Icons.Filled.LocalOffer
                        },
                        contentDescription = "First order discount",
                        tint = if (uiState.isCouponApplied) FreshBadgeGreen else RadiantGold
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "First-Order Coupon (${ChickenCatalog.COUPON_CODE})",
                            style = MaterialTheme.typography.titleSmall,
                            color = ChampagneGold
                        )
                        Text(
                            text = if (uiState.isCouponApplied) {
                                "₹20 discount applied to this order"
                            } else {
                                "Tap to apply ₹20 instant discount"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = WarmSandText
                        )
                    }
                }

                Text(
                    text = if (uiState.isCouponApplied) "-₹${uiState.couponDiscount}" else "APPLY",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (uiState.isCouponApplied) FreshBadgeGreen else RadiantGold
                )
            }
        }

        // Bill Summary
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = GarnetSurface,
            border = BorderStroke(1.dp, GoldBorderSubtle)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BillLineRow("Items Subtotal", "₹${uiState.subtotal}", IvoryText)
                if (uiState.couponDiscount > 0) {
                    BillLineRow(
                        "First-Order Coupon (${ChickenCatalog.COUPON_CODE})",
                        "-₹${uiState.couponDiscount}",
                        FreshBadgeGreen
                    )
                }
                BillLineRow(
                    "Patna Delivery (${uiState.selectedArea.areaName})",
                    "FREE",
                    ChampagneGold
                )
                HorizontalDivider(color = OutlineCrimson)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Total Payable",
                        style = MaterialTheme.typography.titleMedium,
                        color = IvoryText
                    )
                    Text(
                        text = "₹${uiState.finalTotal}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = RadiantGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Direct WhatsApp Checkout CTA + Copy Summary fallback
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onCopySummary,
                enabled = uiState.cartItems.isNotEmpty(),
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(GarnetSurface)
                    .border(1.dp, GoldBorderSubtle, RoundedCornerShape(16.dp))
                    .testTag("copy_order_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = "Copy WhatsApp order summary",
                    tint = if (uiState.cartItems.isNotEmpty()) ChampagneGold else MutedRoseText
                )
            }

            Button(
                onClick = onWhatsAppCheckout,
                enabled = uiState.cartItems.isNotEmpty(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = WhatsAppEmerald,
                    contentColor = WhatsAppDark,
                    disabledContainerColor = BurgundyElevated,
                    disabledContentColor = MutedRoseText
                ),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 54.dp)
                    .testTag("whatsapp_checkout_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Chat,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = if (uiState.cartItems.isNotEmpty()) {
                            "Order on WhatsApp • ₹${uiState.finalTotal}"
                        } else {
                            "Add items to order"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = ChickenCatalog.WHATSAPP_DISPLAY,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}

@Composable
private fun CheckoutAreaChip(
    area: PatnaArea,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Surface(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onSelect)
            .testTag("sheet_area_${area.name.lowercase()}"),
        shape = RoundedCornerShape(22.dp),
        color = if (isSelected) RadiantGold else GarnetSurface,
        border = BorderStroke(1.dp, if (isSelected) RadiantGold else OutlineCrimson)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = area.areaName,
                style = MaterialTheme.typography.labelMedium,
                color = if (isSelected) VelvetBackground else IvoryText
            )
        }
    }
}

@Composable
private fun BillLineRow(
    label: String,
    amount: String,
    valueColor: androidx.compose.ui.graphics.Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = WarmSandText
        )
        Text(
            text = amount,
            style = MaterialTheme.typography.bodyMedium,
            color = valueColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}
