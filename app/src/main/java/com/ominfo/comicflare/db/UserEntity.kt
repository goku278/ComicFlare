package com.ominfo.comicflare.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class UserEntity(
    @PrimaryKey(autoGenerate = false)
    val userId: String,

    val code: String,

    val message: String? = null
)
