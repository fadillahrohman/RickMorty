package com.apps.rickmorty.favorite

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.apps.rickmorty.favorite.databinding.ItemFavoriteBinding
import com.apps.rickmorty.core.domain.model.RmCharacter
import com.bumptech.glide.Glide

class FavoriteAdapter(
    private val onClick: (RmCharacter) -> Unit
) : ListAdapter<RmCharacter, FavoriteAdapter.VH>(DIFF) {

    inner class VH(private val b: ItemFavoriteBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: RmCharacter) {
            b.tvName.text = item.name
            b.tvInfo.text = "${item.species} • ${item.status}"
            Glide.with(b.root).load(item.image).into(b.ivImage)
            b.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemFavoriteBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<RmCharacter>() {
            override fun areItemsTheSame(a: RmCharacter, b: RmCharacter) = a.id == b.id
            override fun areContentsTheSame(a: RmCharacter, b: RmCharacter) = a == b
        }
    }
}
