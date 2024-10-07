package com.example.brewery.presentation.brewery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.brewery.domain.Brewery
import com.example.brewery.ui.theme.BreweryTheme

@Composable
fun BreweryItem( brewery: Brewery,onClick: () -> Unit,
                 modifier: Modifier = Modifier
){
    Card(modifier=modifier) {
        Row(modifier= Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Max)
            .padding(16.dp)
            .clickable { onClick() }) {
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier
                .weight(3f)
                .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                ) {
                Text(text = brewery.name?:"",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = brewery.address_1?:"",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = brewery.phone?:"",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth())
                Text(text = brewery.phone?:"",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End,
                    fontSize = 8.sp)
            }
        }
    }

}

@Preview
@Composable
fun BeerItemPreview(){
    BreweryTheme {
        BreweryItem(
            brewery = Brewery(
                id="1",
                name = "beer",
                address_1 = "New beer",
                phone = "07/2023",
                website_url = "https://picsum.photos/200/300"
            ),
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}