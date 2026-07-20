package com.ailifeos.core.database.converter

import androidx.room.TypeConverter

/** Stores a list of tags as a newline-delimited string (safe: tags are trimmed, single-line). */
class Converters {

    @TypeConverter
    fun fromStringList(value: List<String>): String = value.joinToString(SEPARATOR)

    @TypeConverter
    fun toStringList(value: String): List<String> =
        if (value.isEmpty()) emptyList() else value.split(SEPARATOR)

    private companion object {
        const val SEPARATOR = "\n"
    }
}
