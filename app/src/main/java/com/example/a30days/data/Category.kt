package com.example.a30days.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Category(
    val id: Long,
    @StringRes
    val title: Int = -1,
    @DrawableRes
    val imagePath: Int = -1,
)