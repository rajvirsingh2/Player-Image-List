package com.example.playerimagelist.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playerimagelist.model.Player
import com.example.playerimagelist.network.RetrofitInstance
import com.example.playerimagelist.repository.PlayerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter


enum class FilterType{
    ALL, BATTING, BOWLING
}
sealed interface PlayerUiState {
    data class Success(val players: List<Pair<Player, Int>>) : PlayerUiState
    object Error : PlayerUiState
    object Loading : PlayerUiState
}

@RequiresApi(Build.VERSION_CODES.O)
class PlayerViewModel : ViewModel() {
    private val playerRepository = PlayerRepository(RetrofitInstance.api)
    private val _uiState = MutableStateFlow<PlayerUiState>(PlayerUiState.Loading)
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()
    private val _players = MutableStateFlow<List<Player>>(emptyList())

    private val _filterType = MutableStateFlow(FilterType.ALL)
    val filterType: StateFlow<FilterType> = _filterType.asStateFlow()

    //Cricket World Cup 23
    private val playerIds = listOf(
        115,  // Rohit Sharma
        119,    // Virat Kohli
        90739,  // Shubman Gill
        620,  // Shreyas Iyer
        661,  // KL Rahul
        598,  // Suryakumar Yadav
        727,  // Hardik Pandya
        125,  // Ravindra Jadeja
        607,  // Jasprit Bumrah
        131,  // Mohammed Shami
        90381,  // Mohammed Siraj
        775,  // Kuldeep Yadav
        810,  // Shaedul Thakur
        129   // Ravichandran Ashwin
    )

    init {
        viewModelScope.launch {
            combine(_players, _filterType){ players, filter ->
                if(players.isEmpty()){
                    return@combine
                }
                val filteredPlayers = when (filter) {
                    FilterType.ALL -> {
                        players.sortedByDescending { it.fantasyPlayerRating }
                    }
                    FilterType.BATTING -> {
                        players.filter {
                            val role = it.playingRole ?: ""
                            role.contains("bat", ignoreCase = true) || role.equals("all", ignoreCase = true)
                        }
                    }
                    FilterType.BOWLING -> {
                        players.filter {
                            val role = it.playingRole ?: ""
                            role.contains("bowl", ignoreCase = true) || role.equals("all", ignoreCase = true)
                        }
                    }
                }
                val result = filteredPlayers.map { player ->
                    Pair(player, calculateAge(player.birthdate))
                }
                _uiState.value = PlayerUiState.Success(result)
            }.collect()
        }
        fetchPlayerStats()
    }

    private fun fetchPlayerStats() {
        _uiState.value = PlayerUiState.Loading
        viewModelScope.launch {
            try {
                val playerList = playerRepository.getPlayerStats(playerIds)
                if (playerList.isEmpty()) {
                    Log.e("PlayerViewModel", "Fetched player list is empty. Check API token and network.")
                    _uiState.value = PlayerUiState.Error
                } else {
                    _players.value = playerList
                }
            } catch (e: Exception) {
                Log.e("PlayerViewModel", "Failed to fetch player list", e)
                _uiState.value = PlayerUiState.Error
            }
        }
    }

    fun applyFilter(filter: FilterType){
        _filterType.value = filter
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun calculateAge(birthdate: String): Int {
        return try {
            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
            val birthDate = LocalDate.parse(birthdate, formatter)
            Period.between(birthDate, LocalDate.now()).years
        } catch (e: Exception) {
            0
        }
    }
}