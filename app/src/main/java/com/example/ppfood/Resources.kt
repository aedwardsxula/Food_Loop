package com.example.ppfood

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class AssistanceResource(
    val id: String,
    val name: String,
    val type: String,
    val description: String,
    val website: String,
    val phone: String = ""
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

@Composable
private fun ResourceCard(resource: AssistanceResource) {
    val uriHandler = LocalUriHandler.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = resource.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = resource.type,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = resource.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = resource.website,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable {
                    uriHandler.openUri(
                        if (resource.website.startsWith("http")) resource.website else "https://${resource.website}"
                    )
                }
            )
            if (resource.phone.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = resource.phone,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { uriHandler.openUri("tel:${resource.phone}") }
                )
            }
        }
    }
}

@Composable
fun ResourcesScreen() {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Assistance Resources",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(assistanceResources, key = { it.id }) { resource ->
                    ResourceCard(resource)
                }
            }
        }
    }
}