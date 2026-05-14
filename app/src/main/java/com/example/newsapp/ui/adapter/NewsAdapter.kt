package com.example.newsapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.newsapp.R
import com.example.newsapp.data.model.Article

class NewsAdapter(private val articles: List<Article>, private val onItemClick: (Article) -> Unit)
    : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {
    class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun getItemCount() = articles.size

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val article = articles[position]
        val title = holder.itemView.findViewById<TextView>(R.id.titleText)
        val description = holder.itemView.findViewById<TextView>(R.id.descriptionText)
        val image = holder.itemView.findViewById<ImageView>(R.id.newsImage)

        title.text = article.title
        description.text = article.description
        image.load(article.urlToImage)

        holder.itemView.setOnClickListener {
            onItemClick(article)
        }
    }
}