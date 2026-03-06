package com.shmal.jetpackcompose.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

class Card(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
) {
}