package com.hardwareshop.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.hardwareshop.app.databinding.ItemProductBinding
import com.hardwareshop.app.models.Product

class ProductAdapter(
    private val onProductClick: (Product) -> Unit,
    private val onProductLongClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onProductClick(getItem(position))
                }
            }
            
            binding.root.setOnLongClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onProductLongClick(getItem(position))
                }
                true
            }
        }
        
        fun bind(product: Product) {
            binding.apply {
                tvProductName.text = product.name
                tvProductDescription.text = product.description.ifEmpty { "No description" }
                tvPrice.text = "₹${product.price}"
                tvQuantity.text = "Qty: ${product.quantity}"
                tvCategory.text = product.category
                
                // Set quantity color based on stock level
                when {
                    product.quantity == 0 -> {
                        tvQuantity.setTextColor(android.graphics.Color.RED)
                        tvQuantity.text = "Out of Stock"
                    }
                    product.quantity < 5 -> {
                        tvQuantity.setTextColor(android.graphics.Color.parseColor("#FF8C00")) // Orange
                    }
                    else -> {
                        tvQuantity.setTextColor(android.graphics.Color.GREEN)
                    }
                }
                
                // Set category background color
                val categoryColors = mapOf(
                    "Tools" to android.graphics.Color.parseColor("#4CAF50"),
                    "Electrical" to android.graphics.Color.parseColor("#2196F3"),
                    "Plumbing" to android.graphics.Color.parseColor("#FF9800"),
                    "Hardware" to android.graphics.Color.parseColor("#9C27B0"),
                    "Paint" to android.graphics.Color.parseColor("#F44336"),
                    "Garden" to android.graphics.Color.parseColor("#8BC34A"),
                    "General" to android.graphics.Color.parseColor("#607D8B")
                )
                
                val categoryColor = categoryColors[product.category] ?: android.graphics.Color.GRAY
                tvCategory.setBackgroundColor(categoryColor)
                tvCategory.setTextColor(android.graphics.Color.WHITE)
            }
        }
    }
    
    private class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}
