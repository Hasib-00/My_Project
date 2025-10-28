package com.example.restapi
import android.view.*
import androidx.recyclerview.widget.RecyclerView
import com.example.restapi.databinding.ItemNoteBinding

class TextAdapter(private val data: List<String>) :
    RecyclerView.Adapter<TextAdapter.VH>() {
    inner class VH(val b: ItemNoteBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemNoteBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun onBindViewHolder(h: VH, i: Int) { h.b.textItem.text = data[i] }
    override fun getItemCount() = data.size
}
