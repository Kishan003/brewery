@file:OptIn(ExperimentalMaterialApi::class, ExperimentalMaterialApi::class)

package com.example.brewery.presentation.Brewery

import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.brewery.domain.Brewery
import com.example.brewery.presentation.brewery.BreweryItem
import com.example.brewery.presentation.brewery.BreweryViewModel

@Composable
fun BreweryScreen(
    viewModel: BreweryViewModel = hiltViewModel(),
    onItemClick: (Brewery) -> Unit)
{

    val beers = viewModel.beers
    val isRefreshing = viewModel.isRefreshing
    val query = viewModel.searchInput
    val scrollState = rememberLazyListState()

//    val isLoadMore by remember {
//        derivedStateOf {
//            scrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index==
//                    scrollState.layoutInfo.totalItemsCount - 1
//        }
//    }
    Column {
        TextField(
            value = query,
            onValueChange = { viewModel.onQueryChange(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search breweries...") },
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search Icon")
            }
        )
        val pullRefreshState = rememberPullRefreshState(
            refreshing = isRefreshing,
            onRefresh = { viewModel.onRefresh() }
        )
        LazyColumn(
            state = scrollState,
            modifier = Modifier
                .pullRefresh(pullRefreshState)
                .fillMaxWidth()
        ) {
            items(items = beers/*,
                key = { beer ->
                    beer.id
                }*/
            ){brewery->
                BreweryItem(brewery = brewery, onClick = { onItemClick(brewery) })
            }
            item{
                if (isRefreshing) {
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally)) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                }else if(!viewModel.isLastPage){
                    LaunchedEffect(Unit) {
                        viewModel.onLoadMore()
                    }
                }
            }
            item{
                if(beers.isEmpty()&&!isRefreshing) {
                    Text(text = "No data found")
                }
            }
        }
    }
}
