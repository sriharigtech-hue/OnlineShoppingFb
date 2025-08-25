package com.example.onlineshoppingfb.adapter
import com.example.onlineshoppingfb.R
import android.content.Context
import android.content.res.ColorStateList
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.ImageViewCompat


import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.onlineshoppingfb.databinding.ViewHolderBrandBinding
import com.example.onlineshoppingfb.model.BrandModel


class BrandAdapter(val items:MutableList<BrandModel>) :
    RecyclerView.Adapter<BrandAdapter.ViewHolder>() {
        private var selectedPosition = 0
        private var lastSelectedPosition = -1
        private lateinit var context: Context


    class ViewHolder(val binding: ViewHolderBrandBinding) : RecyclerView.ViewHolder(binding.root) {


    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): BrandAdapter.ViewHolder {
         context=parent.context
        val binding = ViewHolderBrandBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)

    }

    override fun onBindViewHolder(holder: BrandAdapter.ViewHolder, position: Int) {

        val item = items[position]
        Log.d("fyhgfhfhgfhgfh", "onBindViewHolder: " + item)
        holder.binding.title.text = item.title
        Glide.with(holder.itemView.context).load(item.picUrl).into(holder.binding.pic)
        holder.binding.root.setOnClickListener {
            lastSelectedPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)
        }
        holder.binding.title.setTextColor(context.resources.getColor(R.color.white))
        Log.d("positionpositionpositionposition123", "onBindViewHoldedgdfbdfbc: " + selectedPosition +position)

        if (selectedPosition == position) {
            Log.d("positionpositionpositionpositionif", "onBindViewHolder: " + selectedPosition +position)
            holder.binding.pic.setBackgroundColor(0)
            holder.binding.mainLayout.setBackgroundResource(R.drawable.purple_bg)
            ImageViewCompat.setImageTintList(holder.binding.pic, ColorStateList.valueOf(context.getColor(R.color.white)))
            holder.binding.title.visibility=View.VISIBLE

        }
        else{
            Log.d("positionpositionpositionpositionelse", "onBindViewHolder: " + selectedPosition +position)

            holder.binding.pic.setBackgroundColor(R.drawable.grey_bg)
            holder.binding.mainLayout.setBackgroundResource(0)
            ImageViewCompat.setImageTintList(holder.binding.pic, ColorStateList.valueOf(context.getColor(R.color.black)))
        }
        holder.binding.title.visibility=View.VISIBLE


    }


    override fun getItemCount(): Int=items.size
}