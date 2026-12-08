package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val HamzaDarkRedGoldColorScheme = darkColorScheme(
    primary = RadiantGold,
    onPrimary = VelvetBackground,
    primaryContainer = DeepGoldContainer,
    onPrimaryContainer = ChampagneGold,
    secondary = CrimsonAccent,
    onSecondary = IvoryText,
    secondaryContainer = BurgundyElevated,
    onSecondaryContainer = ChampagneGold,
    tertiary = BurnishedGold,
    onTertiary = VelvetBackground,
    background = VelvetBackground,
    onBackground = IvoryText,
    surface = DeepOxblood,
    onSurface = IvoryText,
    surfaceVariant = GarnetSurface,
    onSurfaceVariant = WarmSandText,
    surfaceContainerLow = DeepOxblood,
    surfaceContainer = GarnetSurface,
    surfaceContainerHigh = BurgundyElevated,
    outline = OutlineCrimson,
    outlineVariant = GoldBorderSubtle,
    error = SpiceRed,
    onError = IvoryText
)

private val HamzaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HamzaFreshChickenTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HamzaDarkRedGoldColorScheme,
        typography = HamzaTypography,
        shapes = HamzaShapes,
        content = content
    )
}
