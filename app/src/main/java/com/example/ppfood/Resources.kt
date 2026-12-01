package com.example.ppfood

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.onConsumedWindowInsetsChanged
import androidx.compose.material3.internal.MutableWindowInsets
import androidx.compose.material3.internal.systemBarsForVisualComponents
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset

data class AssistanceResource(
    val id: String,
    val name: String,
    val type: String,
    val description: String,
    val website: String
)

val assistanceResources = mutableStateListOf(
    AssistanceResource(
        "1", "SNAP", "Benefits",
        "Monthly funds to buy groceries for eligible households.",
        "fns.usda.gov/snap"
    ),
    AssistanceResource(
        "2", "WIC", "Benefits",
        "Food, nutrition education, and support for pregnant women, infants, and young children.",
        "fns.usda.gov/wic"
    ),
    AssistanceResource(
        "3", "Local Food Bank", "Food Pantry",
        "Free groceries and meals through pantries near you.",
        "feedingamerica.org/find-your-local-foodbank"
    ),
    AssistanceResource(
        "4", "School Meals Program", "Meals",
        "Free or reduced-price breakfast and lunch for students.",
        "fns.usda.gov/nslp"
    )
)

