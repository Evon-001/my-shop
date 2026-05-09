package com.example.myshop.ui.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myshop.R

data class KidsItem(
    val id: Int,
    val name: String,
    val price: String,
    val description: String,
    val category: String,
    val imageRes: Int? = null
)

class ProductViewModel : ViewModel() {
    private val kidsItemList = listOf(
        // Clothing
        KidsItem(1, "Cotton T-Shirt", "$12.00", "Soft cotton everyday wear", "Clothing", R.drawable.img),
        KidsItem(2, "Denim Overalls", "$25.00", "Durable denim for playtime", "Denim", R.drawable.img_6),
        KidsItem(3, "Summer Dress", "$18.50", "Light and breezy floral dress", "Summer Dress", R.drawable.img_4),
        KidsItem(4, "Cozy Hoodie", "$22.00", "Warm fleece for chilly days", "Cozy Hoodie", R.drawable.img_2),
        KidsItem(6, "Pajama Set", "$15.00", "Cute patterns for a good night sleep", "Pajama Set", R.drawable.img_1),
        
        // Toys
        KidsItem(7, "LEGO Classic Set", "$29.99", "Building blocks for creative play", "Toys", R.drawable.img_5),
        KidsItem(8, "Plush Teddy Bear", "$14.50", "Soft and cuddly companion", "Plush Teddy Bear", R.drawable.img_3),
        KidsItem(9, "Remote Control Car", "$39.00", "High-speed racing fun", "Toys", R.drawable.img_5),
        KidsItem(12, "Educational Tablet", "$55.00", "Learning games for curious minds", "Toys", R.drawable.img_5),
        KidsItem(14, "Action Figure", "$9.99", "Heroic adventures await", "Toys", R.drawable.img_6),
        KidsItem(15, "Wooden Train Set", "$32.50", "Classic tracks and locomotives", "Toys", R.drawable.img_5),
        KidsItem(16, "Barbie Dreamhouse", "$120.00", "Iconic dollhouse with accessories", "Toys", R.drawable.img_6),
        KidsItem(17, "Puzzle Set (50 pcs)", "$10.00", "Colorful puzzles for problem solving", "Toys", R.drawable.img_5),
        
        // Footwear
        KidsItem(5, "Running Shoes", "$35.00", "Comfortable sneakers for active kids", "Footwear", R.drawable.img_4),
        KidsItem(18, "Rain Boots", "$20.00", "Waterproof boots for puddle jumping", "Footwear", R.drawable.img_4),
        
        // Gear & Furniture
        KidsItem(11, "Baby Walker", "$45.00", "Help your little one take their first steps", "Gear", R.drawable.img_2),
        KidsItem(19, "Lightweight Stroller", "$89.00", "Easy to fold for travel", "Gear", R.drawable.img_2),
        KidsItem(20, "Convertible Car Seat", "$150.00", "Safety first for every journey", "Gear", R.drawable.img_2),
        KidsItem(21, "Kids Study Desk", "$75.00", "Perfect spot for homework and drawing", "Furniture", R.drawable.img_2),
        KidsItem(22, "Colorful Bean Bag", "$35.00", "Comfy seating for the playroom", "Furniture", R.drawable.img_2),
        
        // Activities & School
        KidsItem(10, "Kids Art Kit", "$19.99", "Includes paints, markers and crayons", "Activities", R.drawable.img_8),
        KidsItem(13, "Storybook Collection", "$12.99", "Bedtime stories for every night", "Activities", R.drawable.img_8),
        KidsItem(23, "School Backpack", "$25.00", "Spacious and ergonomic design", "School", R.drawable.img_8),
        KidsItem(24, "Lunch Box Set", "$15.00", "BPA-free containers for school meals", "School", R.drawable.img_8),
        
        // Baby Essentials
        KidsItem(25, "Feeding Bottle Set", "$18.00", "Anti-colic bottles for babies", "Feeding", R.drawable.img_2),
        KidsItem(26, "Soft Baby Blanket", "$12.50", "Gentle on sensitive skin", "Bedding", R.drawable.img_2)
    )

    // Current product list
    var products by mutableStateOf(kidsItemList)
        private set

    // Selected category for filtering
    var selectedCategory by mutableStateOf("All")
        private set

    // List of available categories
    val categories = listOf("All", "Clothing", "Denim", "Summer Dress", "Cozy Hoodie", "Pajama Set", "Plush Teddy Bear", "Toys", "Gear", "Furniture", "Activities", "School", "Footwear", "Feeding", "Bedding")

    // Filtered products based on the selected category
    val filteredProducts: List<KidsItem>
        get() = if (selectedCategory == "All") {
            products
        } else {
            products.filter { it.category == selectedCategory }
        }

    /**
     * Updates the selected category for filtering products.
     */
    fun selectCategory(category: String) {
        selectedCategory = category
    }

    fun addProduct(product: KidsItem) {
        products = products + product
    }

    fun updateProduct(updatedProduct: KidsItem) {
        products = products.map { 
            if (it.id == updatedProduct.id) updatedProduct else it 
        }
    }

    fun deleteProduct(productId: Int) {
        products = products.filter { it.id != productId }
    }

    /**
     * Placeholder for adding a product to the cart.
     */
    fun addToCart(product: KidsItem) {
        // TODO: Implement cart logic
        println("Added to cart: ${product.name}")
    }
}
