package com.hardwareshop.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.hardwareshop.app.databinding.ActivityAddProductBinding
import com.hardwareshop.app.viewmodels.MainViewModel

class AddProductActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAddProductBinding
    private lateinit var viewModel: MainViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProductBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Add New Product"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        setupViewModel()
        setupForm()
    }
    
    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
            binding.btnSave.isEnabled = !isLoading
        }
        
        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
            }
        }
    }
    
    private fun setupForm() {
        binding.btnSave.setOnClickListener {
            if (validateForm()) {
                saveProduct()
            }
        }
        
        // Set up category spinner
        val categories = arrayOf("General", "Tools", "Electrical", "Plumbing", "Hardware", "Paint", "Garden", "Other")
        val adapter = android.widget.ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }
    
    private fun validateForm(): Boolean {
        val name = binding.etProductName.text.toString().trim()
        val priceText = binding.etPrice.text.toString().trim()
        val quantityText = binding.etQuantity.text.toString().trim()
        
        if (name.isEmpty()) {
            binding.etProductName.error = "Product name is required"
            return false
        }
        
        if (priceText.isEmpty()) {
            binding.etPrice.error = "Price is required"
            return false
        }
        
        val price = priceText.toDoubleOrNull()
        if (price == null || price <= 0) {
            binding.etPrice.error = "Please enter a valid price"
            return false
        }
        
        val quantity = quantityText.toIntOrNull() ?: 0
        if (quantity < 0) {
            binding.etQuantity.error = "Quantity cannot be negative"
            return false
        }
        
        return true
    }
    
    private fun saveProduct() {
        val name = binding.etProductName.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val price = binding.etPrice.text.toString().toDouble()
        val quantity = binding.etQuantity.text.toString().toIntOrNull() ?: 0
        val category = binding.spinnerCategory.selectedItem.toString()
        
        viewModel.addProduct(name, description, price, quantity, category)
        
        // Observe success and close activity
        viewModel.products.observe(this) {
            if (it.isNotEmpty()) {
                Toast.makeText(this, "Product added successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
