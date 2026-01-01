package com.golapp.wishlistapp.data

data class Wish(
    val id: Long = 0L,
    val title: String = "",
    val description: String = ""
)

object DummyWish {
    val wishList = listOf(
        Wish(title = "Wish 1", description = "Wish 1 description"),
        Wish(title = "Wish 2", description = "Wish 2 description"),
        Wish(title = "Wish 3", description = "Wish 3 description"),
    )
}
