package com.example.playerimagelist.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playerimagelist.viewmodel.FilterType
import com.example.playerimagelist.viewmodel.PlayerUiState
import com.example.playerimagelist.viewmodel.PlayerViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerScreen(playerViewModel: PlayerViewModel = viewModel()) {
    val uiState by playerViewModel.uiState.collectAsState()
    val currFilter by playerViewModel.filterType.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column{
            Text(
                text = "Indian Cricket Squad 2023",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                FilterChip(
                    selected = currFilter== FilterType.ALL,
                    onClick = { playerViewModel.applyFilter(FilterType.ALL) },
                    label = { Text("Name") },
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                FilterChip(
                    selected = currFilter== FilterType.BATTING,
                    onClick = { playerViewModel.applyFilter(FilterType.BATTING) },
                    label = { Text("Batting") },
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                FilterChip(
                    selected = currFilter== FilterType.BOWLING,
                    onClick = { playerViewModel.applyFilter(FilterType.BOWLING) },
                    label = { Text("Bowling") },
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
            when (val state = uiState) {
                is PlayerUiState.Loading -> {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        CircularProgressIndicator()
                    }
                }
                is PlayerUiState.Success -> {
                    if(state.players.isEmpty()){
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(16.dp)){
                            Text(
                                text = "Failed to load player. Please check your Internet.",
                                color = Color.Red,
                                textAlign = TextAlign.Center
                            )
                        }
                    }else{
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(state.players, key = { it.first.pid }) { (player, age) ->
                                PlayerCard(player = player, age = age)
                            }
                        }
                    }
                }
                is PlayerUiState.Error -> {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        Text(
                            text = "Failed to load player data. Please check your internet connection and API token.",
                            color = Color.Red,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
