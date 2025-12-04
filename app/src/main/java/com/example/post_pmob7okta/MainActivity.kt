package com.example.post_pmob7okta

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.post_pmob7okta.databinding.ActivityMainBinding
import com.google.android.material.appbar.MaterialToolbar
import com.google.gson.Gson
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val bookList = ArrayList<Book>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Harry Potter Books"

        loadBooks()
    }

    private fun loadBooks() {
        lifecycleScope.launch {
            try {
                val response = ApiClient.instance.getBooks()
                bookList.addAll(response)

                binding.rvBooks.apply {
                    layoutManager = LinearLayoutManager(this@MainActivity)
                    adapter = BooksAdapter(bookList) { selectedBook ->
                        val intent = Intent(this@MainActivity, DetailActivity::class.java)
                        intent.putExtra("book", Gson().toJson(selectedBook))
                        startActivity(intent)
                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
