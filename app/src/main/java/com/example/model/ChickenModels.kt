package com.example.model

import androidx.annotation.DrawableRes

enum class CutCategory(val label: String) {
    ALL("All Cuts"),
    CURRY_CUT("Curry Cut"),
    BIRYANI_CUT("Biryani Cut"),
    BONELESS("Boneless"),
    MARINATED("Marinated")
}

enum class MarinatedSubFilter(val label: String) {
    ALL("All Marinades"),
    TANDOORI("Tandoori"),
    AFGHANI("Afghani"),
    TIKKA("Tikka")
}

enum class WeightOption(val label: String, val grams: Int) {
    HALF_KG("500g", 500),
    ONE_KG("1 Kg", 1000)
}

enum class DeliverySlot(
    val shortTitle: String,
    val timeWindow: String,
    val description: String
) {
    MORNING(
        shortTitle = "Morning",
        timeWindow = "8:00 AM – 11:00 AM",
        description = "Fresh early-morning batch"
    ),
    EVENING(
        shortTitle = "Evening",
        timeWindow = "5:00 PM – 8:00 PM",
        description = "Dinner-ready evening batch"
    )
}

enum class PatnaArea(
    val areaName: String,
    val eta: String,
    val landmarkSample: String
) {
    BAKARGANJ("Bakarganj", "25–35 mins", "Near Bakarganj More / Hathwa Market"),
    BORING_ROAD("Boring Road", "30–40 mins", "Near Boring Road Crossing / Anandpuri"),
    KANKARBAGH("Kankarbagh", "35–45 mins", "Near Kankarbagh Main Road / Kendriya Vidyalaya"),
    FRASER_ROAD("Fraser Road", "25–35 mins", "Near Dakbungalow Chauraha"),
    PATLIPUTRA("Patliputra Colony", "35–45 mins", "Near Patliputra Golambar"),
    BAILEY_ROAD("Bailey Road", "35–50 mins", "Near Sheikhpura More / Raja Bazar"),
    RAJENDRA_NAGAR("Rajendra Nagar", "30–40 mins", "Near Rajendra Nagar Terminal")
}

data class ChickenProduct(
    val id: String,
    val name: String,
    val category: CutCategory,
    val marinadeStyle: MarinatedSubFilter? = null,
    val description: String,
    val price500g: Int,
    val price1Kg: Int,
    val pieces500g: String,
    val pieces1Kg: String,
    val prepHighlight: String,
    @DrawableRes val imageRes: Int,
    val isBestseller: Boolean = false
) {
    fun priceFor(weight: WeightOption): Int = when (weight) {
        WeightOption.HALF_KG -> price500g
        WeightOption.ONE_KG -> price1Kg
    }

    fun piecesFor(weight: WeightOption): String = when (weight) {
        WeightOption.HALF_KG -> pieces500g
        WeightOption.ONE_KG -> pieces1Kg
    }
}

data class CartItem(
    val product: ChickenProduct,
    val weight: WeightOption,
    val quantity: Int
) {
    val unitPrice: Int get() = product.priceFor(weight)
    val lineTotal: Int get() = unitPrice * quantity
    val key: String get() = "${product.id}_${weight.name}"
}

data class OrderUiState(
    val products: List<ChickenProduct> = emptyList(),
    val selectedCategory: CutCategory = CutCategory.ALL,
    val selectedMarinatedFilter: MarinatedSubFilter = MarinatedSubFilter.ALL,
    val searchQuery: String = "",
    val selectedWeights: Map<String, WeightOption> = emptyMap(),
    val cartItems: List<CartItem> = emptyList(),
    val selectedSlot: DeliverySlot = DeliverySlot.MORNING,
    val selectedArea: PatnaArea = PatnaArea.BAKARGANJ,
    val customerName: String = "",
    val customerAddress: String = "",
    val isCouponApplied: Boolean = true,
    val isCheckoutSheetOpen: Boolean = false
) {
    val totalItemCount: Int
        get() = cartItems.sumOf { it.quantity }

    val subtotal: Int
        get() = cartItems.sumOf { it.lineTotal }

    val couponDiscount: Int
        get() = if (isCouponApplied && subtotal > 0) minOf(20, subtotal) else 0

    val deliveryFee: Int
        get() = 0

    val finalTotal: Int
        get() = (subtotal - couponDiscount + deliveryFee).coerceAtLeast(0)

    val filteredProducts: List<ChickenProduct>
        get() = products.filter { product ->
            val matchesCategory = selectedCategory == CutCategory.ALL || product.category == selectedCategory
            val matchesMarinade = if (selectedCategory == CutCategory.MARINATED &&
                selectedMarinatedFilter != MarinatedSubFilter.ALL
            ) {
                product.marinadeStyle == selectedMarinatedFilter
            } else {
                true
            }
            val query = searchQuery.trim()
            val matchesSearch = query.isEmpty() ||
                product.name.contains(query, ignoreCase = true) ||
                product.description.contains(query, ignoreCase = true) ||
                product.category.label.contains(query, ignoreCase = true) ||
                (product.marinadeStyle?.label?.contains(query, ignoreCase = true) == true)

            matchesCategory && matchesMarinade && matchesSearch
        }
}
