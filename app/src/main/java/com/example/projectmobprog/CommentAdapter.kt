package com.example.projectmobprog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projectmobprog.databinding.ItemCommentBinding

class CommentAdapter(
    private val listReview: List<CommentResponse>,
    private val onItemClick: (CommentResponse) -> Unit
) : RecyclerView.Adapter<CommentAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCommentBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCommentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listReview[position]

        holder.binding.tvName.text = data.name
        holder.binding.tvEmail.text = data.email

        holder.itemView.setOnClickListener {
            onItemClick(data)
        }
    }

    override fun getItemCount() = listReview.size
}