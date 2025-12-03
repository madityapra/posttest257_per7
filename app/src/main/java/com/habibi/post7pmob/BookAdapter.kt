package com.habibi.post7pmob

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.habibi.post7pmob.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BookAdapter(
    private val books: List<Book>,
    private val onClick: (Book, String) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    private val images = listOf(
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/1.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/2.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/3.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/4.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/5.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/6.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/7.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/8.png"
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = books[position]
        val imageUrl = images[position % images.size]
        holder.bind(book, imageUrl, position)
    }

    override fun getItemCount(): Int = books.size

    inner class ViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book, imageUrl: String, position: Int) {
            binding.txtTitle.text = book.title ?: "No Title"
            binding.txtRelease.text = book.releaseDate ?: "Unknown"

            Glide.with(binding.imageView.context)
                .load(imageUrl)
                .into(binding.imageView)

            binding.root.setOnClickListener {
                val ctx = it.context
                val intent = Intent(ctx, DetailActivity::class.java).apply {
                    putExtra("title", book.title)
                    putExtra("oriTitle", book.originalTitle)
                    putExtra("releaseDate", book.releaseDate)
                    putExtra("description", book.description)
                    putExtra("imageUrl", imageUrl)
                    putExtra("pages", book.pages)
                }
                ctx.startActivity(intent)
            }
        }
    }
}