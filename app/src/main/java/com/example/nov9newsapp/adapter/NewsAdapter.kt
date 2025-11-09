package com.example.nov9newsapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nov9newsapp.R
import com.example.nov9newsapp.databinding.ItemImageBinding
import com.example.nov9newsapp.model.Articles

class NewsAdapter(
    private val newsList: ArrayList<Articles>,
    private val action: (article: Articles) -> Unit
) :
    RecyclerView.Adapter<NewsViewHolder>() {
    private lateinit var binding: ItemImageBinding
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        binding = ItemImageBinding.bind(
            LayoutInflater.from(parent.context).inflate(R.layout.item_image, parent, false)
        )
        return NewsViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return newsList.size
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val currentItem = newsList[position]
        holder.bind(currentItem, action)
    }

    fun updateList(list: ArrayList<Articles>) {
        newsList.clear()
        newsList.addAll(list)
        notifyDataSetChanged()
    }
}

class NewsViewHolder(private val binding: ItemImageBinding) :
    RecyclerView.ViewHolder(binding.root) {

    fun bind(articles: Articles, action: (article: Articles) -> Unit) {
        Glide.with(binding.root).load(articles.urlToImage).into(binding.imageView)
        binding.title.text = articles.title
        binding.root.setOnClickListener {
            action(articles)
        }
    }
}