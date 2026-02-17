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

class ProductAdapter(
    private val productList: List<Product>,
    val listener: (Product) -> Unit
) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val productImage: ImageView = item.findViewById(R.id.productImage)
        val productPrice: TextView = item.findViewById(R.id.productPrice)
        val productTitle: TextView = item.findViewById(R.id.productTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return productList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = productList[position]
        Picasso.get()
            .load(product.image)
            .placeholder(R.drawable.ic_place_holder)
            .error(R.drawable.ic_place_holder)
            .into(holder.productImage)

        holder.productTitle.text = product.title
        holder.productPrice.text = product.price.toString()

        holder.productImage.setOnClickListener {
            listener(product)
        }
    }
}