package com.golapp.wishlistapp

import android.content.Context
import androidx.room.Room
import com.golapp.wishlistapp.data.WishDatabase
import com.golapp.wishlistapp.data.WishRepository

object Graph {
    lateinit var database: WishDatabase

    val wishRepository by lazy {
        WishRepository(wishDao = database.wishDao())
    }

    fun provide(context: Context) {
        database = Room.databaseBuilder(context, WishDatabase::class.java, "wishList.db")
            .build()
    }
}