package com.amir.fakestoreapi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.amir.fakestoreapi.adapter.ProductInCategoryAdapter
import com.amir.fakestoreapi.remote.RetrofitHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductInCategoryActivity : AppCompatActivity() {

    private lateinit var productInCatList: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_in_category)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cat = intent.extras?.getString("NAME") ?: ""

        productInCatList = findViewById(R.id.productInCatList)

        GlobalScope.launch {
            try {
                val response = RetrofitHelper.storeApi.getInCategory(cat)
                val productInCategoryAdapter = ProductInCategoryAdapter(response) {
                    val intent = Intent(this@ProductInCategoryActivity, ProductActivity::class.java)
                    intent.putExtra("ID", it.id.toString())
                    startActivity(intent)
                }
                withContext(Dispatchers.Main) {
                    productInCatList.adapter = productInCategoryAdapter
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@ProductInCategoryActivity, e.message, Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}