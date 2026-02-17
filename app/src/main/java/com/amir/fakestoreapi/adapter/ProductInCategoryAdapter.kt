package com.amir.fakestoreapi.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amir.fakestoreapi.R
import com.amir.fakestoreapi.model.Product
import com.squareup.picasso.Picasso

class ProductInCategoryAdapter(
    private val productList: List<Product>?,
    val listener: (Product) -> Unit
) :
    RecyclerView.Adapter<ProductInCategoryAdapter.ViewHolder>() {

    class ViewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val productImage: ImageView = item.findViewById(R.id.productImage)
        val productTitle: TextView = item.findViewById(R.id.productTitle)
        val productPrice: TextView = item.findViewById(R.id.productPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return productList?.size ?: 0
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = productList?.get(position)
        Picasso.get()
            .load(product?.image)
            .placeholder(R.drawable.ic_place_holder)
            .error(R.drawable.ic_place_holder)
            .into(holder.productImage)
        holder.productTitle.text = product?.title
        holder.productPrice.text = product?.price.toString()

        holder.productImage.setOnClickListener {
            if (product != null) {
                listener(product)
            }
        }
    }
}