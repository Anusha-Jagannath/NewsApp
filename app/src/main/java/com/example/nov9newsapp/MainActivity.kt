package com.example.nov9newsapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nov9newsapp.adapter.NewsAdapter
import com.example.nov9newsapp.databinding.ActivityMainBinding
import com.example.nov9newsapp.model.Articles
import com.example.nov9newsapp.viewmodel.NewsViewModel
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NewsAdapter
    private lateinit var newsList: ArrayList<Articles>
    private lateinit var viewModel: NewsViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        newsList = arrayListOf()
        viewModel = ViewModelProvider(this).get(NewsViewModel::class.java)
        setUpAdapter()
        callApi()
        observeChanges()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setUpAdapter() {
        adapter = NewsAdapter(newsList, { article: Articles -> handleClick(article) })
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeChanges() {
        viewModel.newsList.observe(this) {
            binding.loader.visibility = View.GONE
            it?.let {
                adapter.updateList(it.articles)
            }
        }
    }

    private fun handleClick(articles: Articles) {
        articles.url?.let { openCustomTab(it) }
    }

    private fun callApi() {
        binding.loader.visibility = View.VISIBLE
        viewModel.getNews()
    }

    fun openCustomTab(url: String) {
        val customTabsIntent = CustomTabsIntent.Builder().build()
        customTabsIntent.launchUrl(this, url.toUri())
    }
}