package com.golapp.wishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "wish-title")
    val title: String = "",
    @ColumnInfo(name = "wish-desc")
    val description: String = ""
)

object DummyWish {
    val wishList = listOf(
        Wish(title = "Wish 1", description = "Wish 1 description"),
        Wish(title = "Wish 2", description = "Wish 2 description"),
        Wish(title = "Wish 3", description = "Wish 3 description"),
    )
}
