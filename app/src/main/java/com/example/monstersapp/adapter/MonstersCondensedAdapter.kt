package com.example.monstersapp.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.monstersapp.extension.dp
import com.example.monstersapp.model.Monster
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.monstersapp.R
import com.google.android.material.card.MaterialCardView
import javax.inject.Inject

interface OnItemClickListener {
    fun onItemClick(item: Monster?)
}

class MonstersCondensedAdapter @Inject constructor():
    ListAdapter<Monster, MonstersCondensedAdapter.ViewHolder>(MonstersCondensedAdapter) {

    var onItemClickListener: OnItemClickListener? = null
    private var selectedItem: Int? = null
        set(value) {
            val oldValue = field
            field = value
            arrayOf(oldValue, field).forEach {
                it?.let { notifyItemChanged(it) }
            }
        }

    private companion object : DiffUtil.ItemCallback<Monster>() {
        override fun areItemsTheSame(oldItem: Monster, newItem: Monster): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Monster, newItem: Monster): Boolean {
            return oldItem == newItem
        }
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val monsterCard: MaterialCardView
        val textViewMonsterName: TextView
        val imageView: ImageView

        init {
            monsterCard = view.findViewById(R.id.monster_card)
            textViewMonsterName = view.findViewById(R.id.textview_monster_name)
            imageView = view.findViewById(R.id.imageview_monster_small)
        }
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.list_item_monster_condensed, viewGroup, false)

        return ViewHolder(view)
    }

    @SuppressLint("CheckResult")
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        if (currentList.isEmpty()) {
            return
        }

        with(viewHolder) {
            monsterCard.strokeColor = itemView.resources.getColor(android.R.color.transparent)
            monsterCard.strokeWidth = 0

            if (selectedItem == position) {
                monsterCard.strokeColor = itemView.resources.getColor(R.color.black)
                monsterCard.strokeWidth = 5.dp
            }

            getItem(position)?.let { monster: Monster ->
                viewHolder.itemView.setOnClickListener {
                    selectedItem = position
                    onItemClickListener?.onItemClick(monster)
                }
                textViewMonsterName.text = monster.name

                val requestOptions =
                    RequestOptions().apply { transform(CenterCrop(), RoundedCorners(7)) }
                Glide.with(itemView.context)
                    .load(monster.imageUrl)
                    .apply(requestOptions)
                    .into(imageView)
            }
        }
    }

    fun resetSelectedItem() {
        selectedItem = null
    }
}