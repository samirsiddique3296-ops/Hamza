package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.RiceBowl
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SoupKitchen
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.ChickenCatalog
import com.example.model.CartItem
import com.example.model.ChickenProduct
import com.example.model.CutCategory
import com.example.model.DeliverySlot
import com.example.model.MarinatedSubFilter
import com.example.model.OrderUiState
import com.example.model.PatnaArea
import com.example.model.WeightOption
import com.example.ui.components.CheckoutBottomSheet
import com.example.ui.components.DeliverySlotAndAreaStrip
import com.example.ui.components.DesktopCheckoutSidePanel
import com.example.ui.components.FirstOrderCouponCard
import com.example.ui.components.HeroBannerSection
import com.example.ui.components.ProductCard
import com.example.ui.components.TopBrandHeader
import com.example.ui.theme.BurgundyElevated
import com.example.ui.theme.BurnishedGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CrimsonAccent
import com.example.ui.theme.DeepOxblood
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

@Composable
fun StorefrontScreen(
    uiState: OrderUiState,
    snackbarHostState: SnackbarHostState,
    onSelectCategory: (CutCategory) -> Unit,
    onSelectMarinatedFilter: (MarinatedSubFilter) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectWeight: (String, WeightOption) -> Unit,
    onAddToCart: (ChickenProduct, WeightOption) -> Unit,
    onIncrementCartItem: (String, WeightOption) -> Unit,
    onDecrementCartItem: (String, WeightOption) -> Unit,
    onClearCart: () -> Unit,
    onSelectSlot: (DeliverySlot) -> Unit,
    onSelectArea: (PatnaArea) -> Unit,
    onCustomerNameChange: (String) -> Unit,
    onCustomerAddressChange: (String) -> Unit,
    onToggleCoupon: () -> Unit,
    onOpenCheckout: () -> Unit,
    onCloseCheckout: () -> Unit,
    onWhatsAppCheckout: () -> Unit,
    onCopyOrderSummary: () -> Unit
) {
    BackHandler(enabled = uiState.isCheckoutSheetOpen || uiState.searchQuery.isNotEmpty()) {
        if (uiState.isCheckoutSheetOpen) {
            onCloseCheckout()
        } else if (uiState.searchQuery.isNotEmpty()) {
            onSearchQueryChange("")
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(VelvetBackground)
    ) {
        val isMediumOrLarger = maxWidth >= 600.dp
        val isDesktopLayout = maxWidth >= 960.dp
        val gridColumns = when {
            maxWidth >= 1340.dp -> 3
            maxWidth >= 600.dp -> 2
            else -> 1
        }
        val showStickyBottomBar = !isDesktopLayout && uiState.totalItemCount > 0

        Scaffold(
            containerColor = VelvetBackground,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.navigationBarsPadding()
                )
            },
            topBar = {
                TopBrandHeader(
                    selectedArea = uiState.selectedArea,
                    selectedSlot = uiState.selectedSlot,
                    cartCount = uiState.totalItemCount,
                    showCartButton = !isDesktopLayout,
                    onAreaSelected = onSelectArea,
                    onCartClick = {
                        if (uiState.cartItems.isNotEmpty()) {
                            onOpenCheckout()
                        }
                    }
                )
            },
            bottomBar = {
                AnimatedVisibility(
                    visible = showStickyBottomBar,
                    enter = slideInVertically { it } + fadeIn(),
                    exit = slideOutVertically { it } + fadeOut()
                ) {
                    StickyWhatsAppCartBar(
                        uiState = uiState,
                        isCompactPhone = maxWidth < 380.dp,
                        onOpenCheckout = onOpenCheckout,
                        onDirectWhatsApp = onWhatsAppCheckout
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(VelvetBackground, DeepOxblood, VelvetBackground)
                        )
                    )
                    .padding(innerPadding)
            ) {
                if (isMediumOrLarger) {
                    CategoryNavigationRail(
                        selectedCategory = uiState.selectedCategory,
                        onSelectCategory = onSelectCategory
                    )
                }

                val filteredProducts = uiState.filteredProducts
                val chunkedProducts = if (gridColumns > 1) {
                    filteredProducts.chunked(gridColumns)
                } else {
                    emptyList()
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 1040.dp),
                        contentPadding = PaddingValues(
                            top = 12.dp,
                            bottom = if (showStickyBottomBar) 110.dp else 32.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (isMediumOrLarger) {
                            item(key = "hero_and_coupon_wide") {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    HeroBannerSection(
                                        selectedArea = uiState.selectedArea,
                                        modifier = Modifier.weight(1.35f)
                                    )
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        FirstOrderCouponCard(
                                            isCouponApplied = uiState.isCouponApplied,
                                            onToggleCoupon = onToggleCoupon
                                        )
                                    }
                                }
                            }
                        } else {
                            item(key = "hero_banner") {
                                HeroBannerSection(
                                    selectedArea = uiState.selectedArea,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }

                            item(key = "coupon_card") {
                                FirstOrderCouponCard(
                                    isCouponApplied = uiState.isCouponApplied,
                                    onToggleCoupon = onToggleCoupon,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }

                        if (!isDesktopLayout) {
                            item(key = "slot_and_area") {
                                DeliverySlotAndAreaStrip(
                                    selectedSlot = uiState.selectedSlot,
                                    selectedArea = uiState.selectedArea,
                                    useWrappedAreaChips = isMediumOrLarger,
                                    onSlotSelected = onSelectSlot,
                                    onAreaSelected = onSelectArea,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }

                        item(key = "search_and_categories") {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedTextField(
                                    value = uiState.searchQuery,
                                    onValueChange = onSearchQueryChange,
                                    placeholder = {
                                        Text(
                                            text = "Search Curry Cut, Biryani, Tandoori, Afghani...",
                                            color = MutedRoseText,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.Search,
                                            contentDescription = "Search cuts",
                                            tint = RadiantGold
                                        )
                                    },
                                    trailingIcon = {
                                        if (uiState.searchQuery.isNotEmpty()) {
                                            IconButton(
                                                onClick = { onSearchQueryChange("") },
                                                modifier = Modifier.testTag("clear_search_button")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Close,
                                                    contentDescription = "Clear search",
                                                    tint = WarmSandText
                                                )
                                            }
                                        }
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = GarnetSurface,
                                        unfocusedContainerColor = GarnetSurface,
                                        focusedBorderColor = RadiantGold,
                                        unfocusedBorderColor = OutlineCrimson,
                                        focusedTextColor = IvoryText,
                                        unfocusedTextColor = IvoryText
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp)
                                        .testTag("search_input")
                                )

                                if (!isMediumOrLarger) {
                                    LazyRow(
                                        contentPadding = PaddingValues(horizontal = 16.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        items(CutCategory.entries) { category ->
                                            val isSelected = category == uiState.selectedCategory
                                            Surface(
                                                modifier = Modifier
                                                    .heightIn(min = 48.dp)
                                                    .clip(RoundedCornerShape(24.dp))
                                                    .clickable { onSelectCategory(category) }
                                                    .testTag("category_tab_${category.name.lowercase()}"),
                                                shape = RoundedCornerShape(24.dp),
                                                color = if (isSelected) CrimsonAccent else GarnetSurface,
                                                border = BorderStroke(
                                                    width = if (isSelected) 1.5.dp else 1.dp,
                                                    color = if (isSelected) RadiantGold else OutlineCrimson
                                                )
                                            ) {
                                                Box(
                                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = category.label,
                                                        style = MaterialTheme.typography.labelLarge,
                                                        color = if (isSelected) RadiantGold else IvoryText
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                AnimatedVisibility(
                                    visible = uiState.selectedCategory == CutCategory.MARINATED,
                                    enter = expandVertically() + fadeIn(),
                                    exit = shrinkVertically() + fadeOut()
                                ) {
                                    LazyRow(
                                        contentPadding = PaddingValues(horizontal = 16.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        items(MarinatedSubFilter.entries) { subFilter ->
                                            val isSelected = subFilter == uiState.selectedMarinatedFilter
                                            Surface(
                                                modifier = Modifier
                                                    .heightIn(min = 48.dp)
                                                    .clip(RoundedCornerShape(20.dp))
                                                    .clickable { onSelectMarinatedFilter(subFilter) }
                                                    .testTag("marinade_filter_${subFilter.name.lowercase()}"),
                                                shape = RoundedCornerShape(20.dp),
                                                color = if (isSelected) RadiantGold else BurgundyElevated,
                                                border = BorderStroke(1.dp, GoldBorderSubtle)
                                            ) {
                                                Box(
                                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = subFilter.label,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = if (isSelected) VelvetBackground else ChampagneGold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item(key = "section_heading") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Column {
                                    Text(
                                        text = if (uiState.selectedCategory == CutCategory.ALL) {
                                            "Fresh & Marinated Cuts"
                                        } else {
                                            uiState.selectedCategory.label
                                        },
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = ChampagneGold
                                    )
                                    Text(
                                        text = "Select 500g or 1 Kg pack • Cut fresh to order",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = WarmSandText
                                    )
                                }
                                Text(
                                    text = "${filteredProducts.size} items",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = RadiantGold
                                )
                            }
                        }

                        if (filteredProducts.isEmpty()) {
                            item(key = "empty_search") {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp),
                                    shape = RoundedCornerShape(20.dp),
                                    color = GarnetSurface,
                                    border = BorderStroke(1.dp, OutlineCrimson)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(28.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.RestaurantMenu,
                                            contentDescription = null,
                                            tint = RadiantGold,
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text(
                                            text = "No matching chicken cuts found",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = IvoryText
                                        )
                                        Text(
                                            text = "Try clearing your search or switching back to All Cuts.",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = WarmSandText
                                        )
                                        TextButton(
                                            onClick = {
                                                onSearchQueryChange("")
                                                onSelectCategory(CutCategory.ALL)
                                            },
                                            modifier = Modifier.heightIn(min = 48.dp)
                                        ) {
                                            Text("Show All Cuts", color = RadiantGold)
                                        }
                                    }
                                }
                            }
                        } else if (gridColumns > 1) {
                            items(
                                chunkedProducts,
                                key = { row -> row.joinToString("_") { it.id } }
                            ) { rowProducts ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    rowProducts.forEach { product ->
                                        val activeWeight =
                                            uiState.selectedWeights[product.id] ?: WeightOption.HALF_KG
                                        val qty = uiState.cartItems.firstOrNull {
                                            it.product.id == product.id && it.weight == activeWeight
                                        }?.quantity ?: 0

                                        ProductCard(
                                            product = product,
                                            selectedWeight = activeWeight,
                                            quantityInCart = qty,
                                            onSelectWeight = { weight -> onSelectWeight(product.id, weight) },
                                            onAddClick = { onAddToCart(product, activeWeight) },
                                            onIncrementClick = { onIncrementCartItem(product.id, activeWeight) },
                                            onDecrementClick = { onDecrementCartItem(product.id, activeWeight) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    repeat(gridColumns - rowProducts.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        } else {
                            items(filteredProducts, key = { it.id }) { product ->
                                val activeWeight =
                                    uiState.selectedWeights[product.id] ?: WeightOption.HALF_KG
                                val qty = uiState.cartItems.firstOrNull {
                                    it.product.id == product.id && it.weight == activeWeight
                                }?.quantity ?: 0

                                ProductCard(
                                    product = product,
                                    selectedWeight = activeWeight,
                                    quantityInCart = qty,
                                    onSelectWeight = { weight -> onSelectWeight(product.id, weight) },
                                    onAddClick = { onAddToCart(product, activeWeight) },
                                    onIncrementClick = { onIncrementCartItem(product.id, activeWeight) },
                                    onDecrementClick = { onDecrementCartItem(product.id, activeWeight) },
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }
                    }
                }

                if (isDesktopLayout) {
                    DesktopCheckoutSidePanel(
                        uiState = uiState,
                        onIncrementItem = { item: CartItem ->
                            onIncrementCartItem(item.product.id, item.weight)
                        },
                        onDecrementItem = { item: CartItem ->
                            onDecrementCartItem(item.product.id, item.weight)
                        },
                        onClearCart = onClearCart,
                        onSelectSlot = onSelectSlot,
                        onSelectArea = onSelectArea,
                        onNameChange = onCustomerNameChange,
                        onAddressChange = onCustomerAddressChange,
                        onToggleCoupon = onToggleCoupon,
                        onWhatsAppCheckout = onWhatsAppCheckout,
                        onCopySummary = onCopyOrderSummary,
                        modifier = Modifier.width(380.dp)
                    )
                }
            }
        }

        if (!isDesktopLayout && uiState.isCheckoutSheetOpen) {
            CheckoutBottomSheet(
                uiState = uiState,
                onDismiss = onCloseCheckout,
                onIncrementItem = { item: CartItem ->
                    onIncrementCartItem(item.product.id, item.weight)
                },
                onDecrementItem = { item: CartItem ->
                    onDecrementCartItem(item.product.id, item.weight)
                },
                onClearCart = onClearCart,
                onSelectSlot = onSelectSlot,
                onSelectArea = onSelectArea,
                onNameChange = onCustomerNameChange,
                onAddressChange = onCustomerAddressChange,
                onToggleCoupon = onToggleCoupon,
                onWhatsAppCheckout = onWhatsAppCheckout,
                onCopySummary = onCopyOrderSummary
            )
        }
    }
}

@Composable
private fun CategoryNavigationRail(
    selectedCategory: CutCategory,
    onSelectCategory: (CutCategory) -> Unit
) {
    NavigationRail(
        containerColor = DeepOxblood,
        contentColor = IvoryText,
        modifier = Modifier
            .fillMaxHeight()
            .width(92.dp)
            .testTag("category_navigation_rail")
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        CutCategory.entries.forEach { category ->
            val isSelected = category == selectedCategory
            NavigationRailItem(
                selected = isSelected,
                onClick = { onSelectCategory(category) },
                icon = {
                    Icon(
                        imageVector = categoryIcon(category),
                        contentDescription = category.label
                    )
                },
                label = {
                    Text(
                        text = category.label,
                        style = MaterialTheme.typography.labelSmall,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = VelvetBackground,
                    selectedTextColor = RadiantGold,
                    indicatorColor = RadiantGold,
                    unselectedIconColor = WarmSandText,
                    unselectedTextColor = WarmSandText
                ),
                modifier = Modifier.testTag("rail_category_${category.name.lowercase()}")
            )
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

private fun categoryIcon(category: CutCategory): ImageVector = when (category) {
    CutCategory.ALL -> Icons.Filled.GridView
    CutCategory.CURRY_CUT -> Icons.Filled.SoupKitchen
    CutCategory.BIRYANI_CUT -> Icons.Filled.RiceBowl
    CutCategory.BONELESS -> Icons.Filled.ContentCut
    CutCategory.MARINATED -> Icons.Filled.LocalFireDepartment
}

@Composable
private fun StickyWhatsAppCartBar(
    uiState: OrderUiState,
    isCompactPhone: Boolean,
    onOpenCheckout: () -> Unit,
    onDirectWhatsApp: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = DeepOxblood,
        shadowElevation = 12.dp,
        border = BorderStroke(1.dp, BurnishedGold)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 920.dp)
                    .navigationBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onOpenCheckout() }
                        .padding(vertical = 4.dp)
                        .testTag("sticky_cart_summary")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${uiState.totalItemCount} Item(s) • ₹${uiState.finalTotal}",
                            style = MaterialTheme.typography.titleMedium,
                            color = RadiantGold,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        if (uiState.couponDiscount > 0 && !isCompactPhone) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = CrimsonAccent
                            ) {
                                Text(
                                    text = "-₹${uiState.couponDiscount} ${ChickenCatalog.COUPON_CODE}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ChampagneGold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = "${uiState.selectedSlot.shortTitle} (${uiState.selectedSlot.timeWindow}) • ${uiState.selectedArea.areaName}",
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmSandText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onOpenCheckout,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RadiantGold,
                            contentColor = VelvetBackground
                        ),
                        contentPadding = PaddingValues(
                            horizontal = if (isCompactPhone) 10.dp else 12.dp,
                            vertical = 10.dp
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("sticky_review_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingBag,
                            contentDescription = "Review order",
                            modifier = Modifier.size(16.dp)
                        )
                        if (!isCompactPhone) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Review", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    Button(
                        onClick = onDirectWhatsApp,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppEmerald,
                            contentColor = WhatsAppDark
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("sticky_whatsapp_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Chat,
                            contentDescription = "Checkout on WhatsApp",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "WhatsApp",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
