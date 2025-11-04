package com.example.monstersapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.monstersapp.model.BattleRequest
import com.example.monstersapp.model.Monster
import com.example.monstersapp.network.LoadingState
import com.example.monstersapp.network.MonstersService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject


@HiltViewModel
class MonstersViewModel @Inject constructor(
    val monstersService: MonstersService
) : ViewModel() {
    val playerMonster = MutableLiveData<Monster>()
    val attackerMonster = MutableLiveData<Monster>()
    val state = MutableLiveData(LoadingState.Loading)
    val monsters = liveData {
        emit(monstersService.getMonsters())
        state.postValue(LoadingState.Loaded)
    }

    fun getComputerMonster() {
        monsters.value?.let {monsters->
            val filtered = monsters.filter { it.id != playerMonster.value?.id }
            val random = filtered.random()
            attackerMonster.value = random
        }
    }

    fun startBattle() = liveData(Dispatchers.IO) {
        val player = playerMonster.value
        val computer = attackerMonster.value
        if (player!= null && computer != null){
            state.postValue(LoadingState.Loading)
            val response = monstersService.startBattle(
                BattleRequest(player.id, computer.id)
            )
            emit(response)
            state.postValue(LoadingState.Loaded)
        }
    }
}
