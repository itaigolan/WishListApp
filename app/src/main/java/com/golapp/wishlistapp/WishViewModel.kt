package com.golapp.wishlistapp

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.golapp.wishlistapp.data.Wish

class WishViewModel: ViewModel() {
    private val _wishes = mutableStateOf(listOf<Wish>())
    val wishes: State<List<Wish>> = _wishes
}