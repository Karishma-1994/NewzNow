package com.example.newsappcompose.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.newsappcompose.model.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(article: Article)

    @Query("SELECT * FROM article_table")
    fun getAllArticles(): Flow<List<Article>>

    @Query("DELETE FROM article_table WHERE url = :url")
    suspend fun deleteArticleByUrl(url: String)

    @Query("SELECT * FROM article_table WHERE url = :url LIMIT 1")
    fun getArticleByUrl(url: String): Flow<Article?>
}
