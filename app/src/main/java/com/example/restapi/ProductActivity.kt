package com.example.restapi

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.restapi.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductBinding
    private lateinit var productAdapter: ProductAdapter
    private lateinit var productViewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)                 // <-- do this first
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        binding.refreshBtn.setOnClickListener { productViewModel.fetchProducts() }



        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        productAdapter = ProductAdapter(emptyList())
        binding.recView.layoutManager = LinearLayoutManager(this)
        binding.recView.adapter = productAdapter

        productViewModel.products.observe(this) { products ->
            Log.d("ProductActivity", "observed products: ${products?.size ?: "null"}")

            if (!products.isNullOrEmpty()) {
                productAdapter.setProducts(products)   // <-- update adapter with new data
                binding.recView.scrollToPosition(0)
            } else {
                // show empty state if no items
                productAdapter.setProducts(emptyList())
            }
        }
    }
}
