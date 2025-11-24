package com.example.restapi
import Product
import android.annotation.SuppressLint
import android.view.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.restapi.databinding.ItemProductBinding

class ProductAdapter(private var list: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.VH>() {
    inner class VH(val b: ItemProductBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemProductBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun onBindViewHolder(h: VH, i: Int) {
        val p = list[i]
        Glide.with(h.b.root)
            .load(p.images?.firstOrNull())
            .placeholder(R.drawable.ic_placeholder)
            .into(h.b.productImage)
        h.b.nameTxt.text = p.title ?: "No Title"
        h.b.priceTxt.text = "$${p.price ?: 0.0}"
    }
    override fun getItemCount() = list.size
    @SuppressLint("NotifyDataSetChanged")
    fun setProducts(newList: List<Product>) { list = newList; notifyDataSetChanged() }
}
