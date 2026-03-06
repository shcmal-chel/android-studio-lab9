package com.shmal.jetpackcompose.data

import com.shmal.jetpackcompose.R
import com.shmal.jetpackcompose.model.Card

class Datasource {
    fun loadCardList(): List<Card>{
        return listOf(
            Card(
                titleResourceId = R.string.card1,
                descriptionResourceId = R.string.card1_description,
                imageResourceId = R.drawable.card1
            ),
            Card(
                titleResourceId = R.string.card2,
                descriptionResourceId = R.string.card2_description,
                imageResourceId = R.drawable.card2
            ),
            Card(
                titleResourceId = R.string.card3,
                descriptionResourceId = R.string.card3_description,
                imageResourceId = R.drawable.card3
            ),
            Card(
                titleResourceId = R.string.card4,
                descriptionResourceId = R.string.card4_description,
                imageResourceId = R.drawable.card4
            ),
            Card(
                titleResourceId = R.string.card5,
                descriptionResourceId = R.string.card5_description,
                imageResourceId = R.drawable.card5
            )
        )
    }
}