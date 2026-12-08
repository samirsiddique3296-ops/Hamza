package com.example

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ChickenCatalog
import com.example.ui.screens.StorefrontScreen
import com.example.ui.theme.HamzaFreshChickenTheme
import com.example.viewmodel.OrderViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            HamzaFreshChickenTheme {
                val orderViewModel: OrderViewModel = viewModel()
                val uiState by orderViewModel.uiState.collectAsStateWithLifecycle()
                val snackbarHostState = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                val copySummary: () -> Unit = {
                    val summary = orderViewModel.buildWhatsAppOrderMessage()
                    copyTextToClipboard(summary)
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Order summary copied! Send to ${ChickenCatalog.WHATSAPP_DISPLAY}"
                        )
                    }
                }

                val launchWhatsAppCheckout: () -> Unit = {
                    val summary = orderViewModel.buildWhatsAppOrderMessage()
                    val intent = Intent(Intent.ACTION_VIEW, orderViewModel.buildWhatsAppCheckoutUri())
                    try {
                        startActivity(intent)
                    } catch (_: ActivityNotFoundException) {
                        copyTextToClipboard(summary)
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "WhatsApp not found — order copied for ${ChickenCatalog.WHATSAPP_DISPLAY}"
                            )
                        }
                    }
                }

                StorefrontScreen(
                    uiState = uiState,
                    snackbarHostState = snackbarHostState,
                    onSelectCategory = orderViewModel::selectCategory,
                    onSelectMarinatedFilter = orderViewModel::selectMarinatedFilter,
                    onSearchQueryChange = orderViewModel::updateSearchQuery,
                    onSelectWeight = orderViewModel::selectProductWeight,
                    onAddToCart = orderViewModel::addToCart,
                    onIncrementCartItem = orderViewModel::incrementCartItem,
                    onDecrementCartItem = orderViewModel::decrementFromCart,
                    onClearCart = orderViewModel::clearCart,
                    onSelectSlot = orderViewModel::selectDeliverySlot,
                    onSelectArea = orderViewModel::selectPatnaArea,
                    onCustomerNameChange = orderViewModel::updateCustomerName,
                    onCustomerAddressChange = orderViewModel::updateCustomerAddress,
                    onToggleCoupon = orderViewModel::toggleCoupon,
                    onOpenCheckout = orderViewModel::openCheckoutSheet,
                    onCloseCheckout = orderViewModel::closeCheckoutSheet,
                    onWhatsAppCheckout = launchWhatsAppCheckout,
                    onCopyOrderSummary = copySummary
                )
            }
        }
    }

    private fun copyTextToClipboard(text: String) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText("HAMZA Fresh Chicken Order", text))
    }
}
