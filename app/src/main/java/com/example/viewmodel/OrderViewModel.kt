package com.example.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.data.ChickenCatalog
import com.example.model.CartItem
import com.example.model.ChickenProduct
import com.example.model.CutCategory
import com.example.model.DeliverySlot
import com.example.model.MarinatedSubFilter
import com.example.model.OrderUiState
import com.example.model.PatnaArea
import com.example.model.WeightOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        OrderUiState(
            products = ChickenCatalog.items,
            selectedWeights = ChickenCatalog.items.associate { it.id to WeightOption.HALF_KG }
        )
    )
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun selectCategory(category: CutCategory) {
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                selectedMarinatedFilter = if (category == CutCategory.MARINATED) {
                    state.selectedMarinatedFilter
                } else {
                    MarinatedSubFilter.ALL
                }
            )
        }
    }

    fun selectMarinatedFilter(filter: MarinatedSubFilter) {
        _uiState.update { it.copy(selectedMarinatedFilter = filter) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectProductWeight(productId: String, weight: WeightOption) {
        _uiState.update { state ->
            val updatedWeights = state.selectedWeights.toMutableMap().apply {
                put(productId, weight)
            }
            state.copy(selectedWeights = updatedWeights)
        }
    }

    fun addToCart(product: ChickenProduct, weight: WeightOption) {
        _uiState.update { state ->
            val currentList = state.cartItems.toMutableList()
            val index = currentList.indexOfFirst {
                it.product.id == product.id && it.weight == weight
            }
            if (index >= 0) {
                val existing = currentList[index]
                currentList[index] = existing.copy(quantity = existing.quantity + 1)
            } else {
                currentList.add(CartItem(product = product, weight = weight, quantity = 1))
            }
            state.copy(cartItems = currentList)
        }
    }

    fun incrementCartItem(productId: String, weight: WeightOption) {
        val product = _uiState.value.products.firstOrNull { it.id == productId } ?: return
        addToCart(product, weight)
    }

    fun decrementFromCart(productId: String, weight: WeightOption) {
        _uiState.update { state ->
            val currentList = state.cartItems.toMutableList()
            val index = currentList.indexOfFirst {
                it.product.id == productId && it.weight == weight
            }
            if (index >= 0) {
                val existing = currentList[index]
                if (existing.quantity > 1) {
                    currentList[index] = existing.copy(quantity = existing.quantity - 1)
                } else {
                    currentList.removeAt(index)
                }
            }
            state.copy(cartItems = currentList)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList(), isCheckoutSheetOpen = false) }
    }

    fun selectDeliverySlot(slot: DeliverySlot) {
        _uiState.update { it.copy(selectedSlot = slot) }
    }

    fun selectPatnaArea(area: PatnaArea) {
        _uiState.update { it.copy(selectedArea = area) }
    }

    fun updateCustomerName(name: String) {
        _uiState.update { it.copy(customerName = name) }
    }

    fun updateCustomerAddress(address: String) {
        _uiState.update { it.copy(customerAddress = address) }
    }

    fun toggleCoupon() {
        _uiState.update { it.copy(isCouponApplied = !it.isCouponApplied) }
    }

    fun applyCoupon() {
        _uiState.update { it.copy(isCouponApplied = true) }
    }

    fun openCheckoutSheet() {
        _uiState.update { it.copy(isCheckoutSheetOpen = true) }
    }

    fun closeCheckoutSheet() {
        _uiState.update { it.copy(isCheckoutSheetOpen = false) }
    }

    fun buildWhatsAppOrderMessage(): String {
        val state = _uiState.value
        return buildString {
            appendLine("*HAMZA Fresh Chicken — New Order*")
            appendLine("--------------------------------")
            appendLine("*Order Items:*")
            state.cartItems.forEach { item ->
                appendLine("• ${item.quantity}x ${item.product.name} (${item.weight.label}) — ₹${item.lineTotal}")
            }
            appendLine()
            appendLine("*Delivery Slot:* ${state.selectedSlot.shortTitle} (${state.selectedSlot.timeWindow})")
            appendLine("*Patna Area:* ${state.selectedArea.areaName}, Patna")
            if (state.customerName.isNotBlank()) {
                appendLine("*Customer:* ${state.customerName.trim()}")
            }
            if (state.customerAddress.isNotBlank()) {
                appendLine("*Address / Landmark:* ${state.customerAddress.trim()}")
            }
            appendLine("--------------------------------")
            appendLine("Subtotal: ₹${state.subtotal}")
            if (state.couponDiscount > 0) {
                appendLine("First-Order Coupon (${ChickenCatalog.COUPON_CODE}): -₹${state.couponDiscount}")
            }
            appendLine("Patna Local Delivery: FREE")
            appendLine("*Total Payable: ₹${state.finalTotal}*")
            append("Please confirm my fresh order!")
        }
    }

    fun buildWhatsAppCheckoutUri(): Uri {
        val encoded = Uri.encode(buildWhatsAppOrderMessage())
        return Uri.parse("https://wa.me/${ChickenCatalog.WHATSAPP_PHONE_E164}?text=$encoded")
    }
}
