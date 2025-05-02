package com.kroger.android.interview.hackernews

import android.R.attr.text
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.kroger.android.interview.hackernews.model.Item

class HackerNewsAdapter(private val hackerNews: List<Item>): RecyclerView.Adapter<HackerNewsAdapter.HackerNewsViewHolder>() {
    class HackerNewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.name)
        val author: TextView = itemView.findViewById(R.id.by)
        val time: TextView = itemView.findViewById(R.id.time)
        val type: TextView = itemView.findViewById(R.id.type)
        val score: TextView = itemView.findViewById(R.id.score)
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ) = HackerNewsViewHolder(
        LayoutInflater.from(parent.context).inflate(
            R.layout.hacker_news_card_view,
            parent,
            false
        )
    )

    override fun onBindViewHolder(
        holder: HackerNewsViewHolder,
        position: Int
    ) {
        val news = hackerNews[position]
        holder.title.text = holder.itemView.context.getString(R.string.name, news.title)
        holder.author.text = holder.itemView.context.getString(R.string.by, news.by)
        holder.time.text = holder.itemView.context.getString(R.string.time, news.time.toString())
        holder.type.text = holder.itemView.context.getString(R.string.type, news.type)
        holder.score.text = holder.itemView.context.getString(R.string.score, news.score.toString())
    }

    override fun getItemCount() = hackerNews.size


}