package com.example.myshop.ui.screens.kids

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myshop.ui.data.KidsItem
import com.example.myshop.ui.data.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KidsItemsScreen(
    onBackClick: () -> Unit = {},
    viewModel: ProductViewModel = viewModel(),
) {
    KidsItemsContent(
        selectedCategory = viewModel.selectedCategory,
        categories = viewModel.categories,
        filteredList = viewModel.filteredProducts,
        onBackClick = onBackClick,
        onCategorySelect = { viewModel.selectCategory(it) },
        onAddToCart = { viewModel.addToCart(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KidsItemsContent(
    selectedCategory: String,
    categories: List<String>,
    filteredList: List<KidsItem>,
    onBackClick: () -> Unit,
    onCategorySelect: (String) -> Unit,
    onAddToCart: (KidsItem) -> Unit
) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(if (selectedCategory == "Toys") "Kids Toys" else "Kids Collection") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (selectedCategory != "Toys") {
                        TextButton(onClick = { onCategorySelect("Toys") }) {
                            Text("Toys Only")
                        }
                    } else {
                        TextButton(onClick = { onCategorySelect("All") }) {
                            Text("Show All")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFF3E5F5),
                            Color(0xFFFFFFFF)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                ScrollableTabRow(
                    selectedTabIndex = categories.indexOf(selectedCategory).coerceAtLeast(0),
                    edgePadding = 16.dp,
                    containerColor = Color.Transparent,
                    divider = {}
                ) {
                    categories.forEach { category ->
                        Tab(
                            selected = selectedCategory == category,
                            onClick = { onCategorySelect(category) },
                            text = { Text(category) }
                        )
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(filteredList) { item ->
                        KidsProductCard(item) {
                            onAddToCart(item)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun KidsProductCard(item: KidsItem, onAddToCart: () -> Unit) {
    // ... (rest of the code remains the same)
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                if (item.imageRes != null) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = item.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(item.category, color = Color.Gray, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                maxLines = 1
            )

            Text(
                text = item.price,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.description,
                fontSize = 12.sp,
                color = Color.Gray,
                maxLines = 2,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            IconButton(
                onClick = onAddToCart,
                modifier = Modifier
                    .align(Alignment.End)
                    .size(32.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Add to cart",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KidsItemsScreenPreview() {
    KidsItemsContent(
        selectedCategory = "All",
        categories = listOf("All", "Toys", "Clothing"),
        filteredList = listOf(
            KidsItem(1, "Sample Item", "$10.00", "Description", "Category", null)
        ),
        onBackClick = {},
        onCategorySelect = {},
        onAddToCart = {}
    )
}
