package com.shmal.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shmal.jetpackcompose.data.Datasource
import com.shmal.jetpackcompose.model.Card
import com.shmal.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JetpackComposeApp()
                }
                }
            }
        }
    }
@Composable
fun Card(card: Card, modifier: Modifier = Modifier){
    Card(modifier = modifier){
        Column {
            Image(
                painter = painterResource(card.imageResourceId),
                contentDescription = stringResource(card.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(card.titleResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(card.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                    .fillMaxWidth()
                    .height(250.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun CardList(cardList: List<Card>, modifier: Modifier = Modifier){
    LazyColumn(modifier = modifier) {
        items(cardList) { card ->
            Card(
                card = card,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun CardWithNavigation(
    cardList: List<Card>,
    modifier: Modifier = Modifier
) {
    var currentIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            card = cardList[currentIndex],
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    if (currentIndex > 0) {
                        currentIndex--
                    }
                },
                enabled = currentIndex > 0,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    painter = painterResource(android.R.drawable.ic_media_previous),
                    contentDescription = "Предыдущая"
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Пред.")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (currentIndex < cardList.size - 1) {
                        currentIndex++
                    }
                },
                enabled = currentIndex < cardList.size - 1,
                modifier = Modifier.weight(1f)
            ) {
                Text("След.")
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    painter = painterResource(android.R.drawable.ic_media_next),
                    contentDescription = "Следующая"
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${currentIndex + 1} из ${cardList.size}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
@Composable
fun JetpackComposeApp(){
    CardWithNavigation(
        cardList = Datasource().loadCardList()
    )
}

@Preview(showBackground = true)
@Composable
private fun CardPreview(){
    JetpackComposeTheme() {
        Card(
            Card(
                R.string.card1,
                R.string.card1_description,
                R.drawable.card1
            )
        )
    }
}
