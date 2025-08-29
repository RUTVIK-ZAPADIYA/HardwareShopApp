package com.hardwareshop.app

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.hardwareshop.app.adapters.ProductAdapter
import com.hardwareshop.app.databinding.ActivityMainBinding
import com.hardwareshop.app.models.Product
import com.hardwareshop.app.viewmodels.MainViewModel

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var productAdapter: ProductAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Hardware Shop Inventory"
        
        setupRecyclerView()
        setupViewModel()
        setupFab()
        setupSwipeRefresh()
        
        // Load products when activity starts
        viewModel.loadProducts()
    }
    
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(
            onProductClick = { product -> openProductDetail(product) },
            onProductLongClick = { product -> showDeleteDialog(product) }
        )
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = productAdapter
        }
    }
    
    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        
        viewModel.products.observe(this) { products ->
            productAdapter.submitList(products)
            updateEmptyState(products.isEmpty())
        }
        
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
            }
        }
        
        viewModel.stats.observe(this) { stats ->
            stats?.let {
                updateStats(it)
            }
        }
    }
    
    private fun setupFab() {
        binding.fabAddProduct.setOnClickListener {
            val intent = Intent(this, AddProductActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadProducts()
            binding.swipeRefresh.isRefreshing = false
        }
    }
    
    private fun updateEmptyState(isEmpty: Boolean) {
        binding.emptyState.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.recyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }
    
    private fun updateStats(stats: com.hardwareshop.app.network.StatsResponse) {
        binding.statsCard.apply {
            totalProducts.text = stats.total_products.toString()
            totalValue.text = "₹${stats.total_inventory_value}"
            categoryCount.text = "${stats.categories.size} categories"
        }
    }
    
    private fun openProductDetail(product: Product) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("product_id", product.id)
        startActivity(intent)
    }
    
    private fun showDeleteDialog(product: Product) {
        // Show confirmation dialog for deletion
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete Product")
            .setMessage("Are you sure you want to delete '${product.name}'?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteProduct(product.id)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_refresh -> {
                viewModel.loadProducts()
                true
            }
            R.id.action_search -> {
                // Implement search functionality
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh products when returning to the activity
        viewModel.loadProducts()
    }
}
