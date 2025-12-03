package com.habibi.post7pmob

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.habibi.post7pmob.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val oriTitle = intent.getStringExtra("oriTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val imageUrl = intent.getStringExtra("imageUrl")


        Glide.with(this)
            .load(imageUrl)
            .into(binding.imgDetail)

        binding.txtDetailTitle.text = title
        binding.txtOriTitle.text = oriTitle
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.tvDetailPages.text = "Pages: $pages"

    }
}