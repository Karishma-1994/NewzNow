package com.example.newsappcompose.repository

import com.example.newsappcompose.api.RetrofitInstance
import com.example.newsappcompose.database.NewsDatabase
import com.example.newsappcompose.model.Article

class NewsRepository(private val db: NewsDatabase) {

    private val dao = db.getNewsDao()

    suspend fun getTopHeadlines(country: String, page: Int) =
        RetrofitInstance.api.getHeadlines(country, page)

    suspend fun searchNews(query: String, page: Int) =
        RetrofitInstance.api.searchForNews(query, page)

    fun getFavoriteArticles() = dao.getAllArticles()

    suspend fun upsert(article: Article) = dao.upsert(article)

    suspend fun deleteArticleByUrl(url: String) = dao.deleteArticleByUrl(url)


    fun getArticle(url: String) = dao.getArticleByUrl(url)
}
