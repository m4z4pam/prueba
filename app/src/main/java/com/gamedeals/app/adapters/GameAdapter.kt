package com.gamedeals.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.gamedeals.app.databinding.ItemGameBinding
import com.gamedeals.app.models.Game

class GameAdapter(
    private var games: List<Game>,
    private val onClick: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.Holder>() {

    inner class Holder(val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemGameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val g = games[position]
        with(holder.binding) {
            tvGameTitle.text = g.title
            tvNormalPrice.text = "$${g.normalPrice}"
            tvSalePrice.text = "$${g.salePrice}"
            tvDiscount.text = "-${g.savings.toFloatOrNull()?.toInt() ?: 0}%"
            tvCompatibility.text = if (g.isCompatible) "Compatible" else "No compatible"
            Glide.with(root.context).load(g.thumb).placeholder(android.R.drawable.ic_menu_gallery).into(ivGameThumb)
            root.setOnClickListener { onClick(g) }
        }
    }

    override fun getItemCount(): Int = games.size

    fun update(items: List<Game>) {
        games = items
        notifyDataSetChanged()
    }
}
