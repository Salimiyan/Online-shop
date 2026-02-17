package com.amir.fakestoreapi

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.amir.fakestoreapi.adapter.CategoryAdapter
import com.amir.fakestoreapi.adapter.ProductAdapter
import com.amir.fakestoreapi.remote.RetrofitHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var productList: RecyclerView
    private lateinit var categoryList: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        productList = findViewById(R.id.productInCatList)
        categoryList = findViewById(R.id.categoryList)
        progressBar = findViewById(R.id.progressBar)

        GlobalScope.launch {

            try {
                val productResponse = RetrofitHelper.storeApi.getAllProduct()
                val productAdapter = ProductAdapter(productResponse) {
                    val intent = Intent(this@MainActivity, ProductActivity::class.java)
                    intent.putExtra("ID", it.id.toString())
                    startActivity(intent)
                }
                withContext(Dispatchers.Main) {
                    productList.adapter = productAdapter
                    progressBar.visibility = View.GONE
                }

                val categoryResponse = RetrofitHelper.storeApi.getAllCategories()
                val categoryAdapter = CategoryAdapter(categoryResponse) {
                    val intent = Intent(this@MainActivity, ProductInCategoryActivity::class.java)
                    intent.putExtra("NAME", it)
                    startActivity(intent)
                }
                withContext(Dispatchers.Main) {
                    categoryList.adapter = categoryAdapter
                    progressBar.visibility = View.GONE
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, e.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}