package com.example.memestreamquatro.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.memestreamquatro.R
import com.example.memestreamquatro.db.data.MemePost

class MemeRecyclerViewAdapter(
    private val items: List<MemePost>
) : RecyclerView.Adapter<MemeRecyclerViewAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val memeImageView: ImageView = view.findViewById(R.id.gifImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_gif, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val memeItem = items[position]

        Glide.with(holder.itemView.context)
            .load(memeItem.imageUrl)
            .into(holder.memeImageView)
    }

    override fun getItemCount() = items.size
}
