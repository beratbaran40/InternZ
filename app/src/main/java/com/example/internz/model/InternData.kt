package com.example.internz.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class InternData(
    @DrawableRes val image: Int,
    @StringRes val name: Int,
    @StringRes val about: Int,
    @StringRes val title: Int
)


