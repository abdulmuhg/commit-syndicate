package org.commit.syndicate.commitsyndicate.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.commit.syndicate.commitsyndicate.resources.HackyResources
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun MenuItemCard(
    name: String,
    description: String,
    price: String,
    imageUrl: String = "",
    onAddToCart: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(320.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ),
        onClick = onAddToCart,
    ) {
        Column(
            modifier = modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().aspectRatio(.9f).background(Color(0xFFF1F5F9))
            ) {
                if (imageUrl.isNotEmpty()) {
                    val validImageUrl =
                        imageUrl.lowercase()
                            .replace("%20", " ")
                            .replace(Regex("[^a-z0-9 ]"), " ")
                            .replace(Regex("\\s+"), " ")
                            .trim()
                            .replace(" ", "_")
                            .replace(Regex("\\.jpg$"), "")

                    val imageResource = HackyResources.getImageResource(validImageUrl)

                    if (imageResource != null) {
                        androidx.compose.foundation.Image(
                            painter = painterResource(imageResource),
                            contentDescription = name,
                            modifier = Modifier.fillMaxSize().padding(16.dp).clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(24.dp).clip(RoundedCornerShape(16.dp))
                                .background(Color.Gray.copy(alpha = 0.1f))
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(24.dp).clip(RoundedCornerShape(16.dp))
                            .background(Color.Gray.copy(alpha = 0.1f))
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold
                )
                if (description.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$ $price",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Button(
                        onClick = onAddToCart, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("Add to Cart")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
} 