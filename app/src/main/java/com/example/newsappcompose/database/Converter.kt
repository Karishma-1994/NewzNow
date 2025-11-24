package com.example.newsappcompose.database

import androidx.room.TypeConverter
import com.example.newsappcompose.model.Source

class Converter {

    @TypeConverter
    fun fromSource(source: Source?): String? {
        return source?.name?: ""
    }

    @TypeConverter
    fun toSource(name: String?): Source? {
        return name?.let { Source(it, it) } // assuming Source(id, name)
    }
}