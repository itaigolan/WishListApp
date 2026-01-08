package com.golapp.wishlistapp.data

import kotlinx.coroutines.flow.Flow

class WishRepository(private val wishDao: WishDao) {
    suspend fun addAWish(wish: Wish) {
        wishDao.addAWish(wish)
    }

    suspend fun getAllWishes(): Flow<List<Wish>> {
        return wishDao.getAllWishes()
    }

    suspend fun updateAWish(wish: Wish) {
        wishDao.updateAWish(wish)
    }

    suspend fun deleteAWish(wish: Wish) {
        wishDao.deleteAWish(wish)
    }

    suspend fun getAWishById(id: Long): Flow<Wish> {
        return wishDao.getAWishById(id)
    }
}