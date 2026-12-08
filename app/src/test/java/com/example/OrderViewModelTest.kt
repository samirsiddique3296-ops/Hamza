package com.example

import com.example.data.ChickenCatalog
import com.example.model.CutCategory
import com.example.model.DeliverySlot
import com.example.model.MarinatedSubFilter
import com.example.model.PatnaArea
import com.example.model.WeightOption
import com.example.viewmodel.OrderViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderViewModelTest {

    @Test
    fun cartPricingAndCouponDiscountCalculateCorrectly() {
        val vm = OrderViewModel()
        val curryCut = ChickenCatalog.items.first { it.id == "curry_classic" }
        val tandoori = ChickenCatalog.items.first { it.id == "marinated_tandoori" }

        vm.addToCart(curryCut, WeightOption.HALF_KG) // ₹145
        vm.addToCart(tandoori, WeightOption.ONE_KG) // ₹420

        val state = vm.uiState.value
        assertEquals(2, state.totalItemCount)
        assertEquals(565, state.subtotal)
        assertEquals(20, state.couponDiscount)
        assertEquals(545, state.finalTotal)

        vm.toggleCoupon()
        assertEquals(0, vm.uiState.value.couponDiscount)
        assertEquals(565, vm.uiState.value.finalTotal)
    }

    @Test
    fun marinatedCategoryFiltersAllThreeMarinades() {
        val vm = OrderViewModel()
        vm.selectCategory(CutCategory.MARINATED)

        val allMarinated = vm.uiState.value.filteredProducts
        assertEquals(3, allMarinated.size)
        assertTrue(allMarinated.any { it.marinadeStyle == MarinatedSubFilter.TANDOORI })
        assertTrue(allMarinated.any { it.marinadeStyle == MarinatedSubFilter.AFGHANI })
        assertTrue(allMarinated.any { it.marinadeStyle == MarinatedSubFilter.TIKKA })

        vm.selectMarinatedFilter(MarinatedSubFilter.AFGHANI)
        assertEquals(1, vm.uiState.value.filteredProducts.size)
        assertEquals("marinated_afghani", vm.uiState.value.filteredProducts.first().id)
    }

    @Test
    fun whatsAppOrderMessageContainsPhoneSlotAreaAndCoupon() {
        val vm = OrderViewModel()
        val biryaniCut = ChickenCatalog.items.first { it.id == "biryani_royal" }

        vm.selectPatnaArea(PatnaArea.BORING_ROAD)
        vm.selectDeliverySlot(DeliverySlot.EVENING)
        vm.addToCart(biryaniCut, WeightOption.ONE_KG)

        val message = vm.buildWhatsAppOrderMessage()
        assertTrue(message.contains("HAMZA Fresh Chicken"))
        assertTrue(message.contains("Royal Patna Biryani Cut (1 Kg)"))
        assertTrue(message.contains("Evening (5:00 PM – 8:00 PM)"))
        assertTrue(message.contains("Boring Road, Patna"))
        assertTrue(message.contains("HAMZA20"))
        assertEquals("918709065334", ChickenCatalog.WHATSAPP_PHONE_E164)
    }
}
