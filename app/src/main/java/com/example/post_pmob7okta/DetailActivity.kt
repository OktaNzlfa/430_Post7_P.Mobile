package com.example.post_pmob7okta

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.post_pmob7okta.databinding.ActivityDetailBinding
import com.google.android.material.appbar.MaterialToolbar
import com.google.gson.Gson

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Details Book"

        val json = intent.getStringExtra("book")
        val book = Gson().fromJson(json, Book::class.java)

        binding.apply {
            txtDetailTitle.text = book.title
            txtDetailDate.text = book.releaseDate
            txtDetailDesc.text = book.description
            txtDetailPages.text = "Pages: ${book.pages}"

            Glide.with(this@DetailActivity)
                .load(book.cover)
                .into(imgDetailBook)
        }
    }
}
