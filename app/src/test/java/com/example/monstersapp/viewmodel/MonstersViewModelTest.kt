package com.example.monstersapp.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.monstersapp.extension.getOrAwaitValue
import com.example.monstersapp.model.BattleRequest
import com.example.monstersapp.model.BattleResponse
import com.example.monstersapp.model.Monster
import com.example.monstersapp.network.MonstersService
import com.example.monstersapp.rule.MainCoroutineRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule


class MonstersViewModelTest {
    @get:Rule
    var rule: TestRule = InstantTaskExecutorRule()

    @get:Rule
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    val coroutineRule = MainCoroutineRule()

    val fakeMonsters = listOf(
        Monster(
            id = "fake-monster",
            name = "Fake Monster",
            attack = 99,
            defense = 99,
            hp = 1,
            speed = 80,
            type = "Type",
            imageUrl = "https://fsl-assessment-public-files.s3.amazonaws.com/assessment-cc-01/dead-unicorn.png"
        ),
        Monster(
            id = "fake-monster 2",
            name = "Fake Monster 2",
            attack = 99,
            defense = 99,
            hp = 100,
            speed = 80,
            type = "Type",
            imageUrl = "https://fsl-assessment-public-files.s3.amazonaws.com/assessment-cc-01/dead-unicorn.png"
        )
    )
    val fakeMonstersService = object : MonstersService {
        override suspend fun getMonsters(): List<Monster> {
            return fakeMonsters
        }

        override suspend fun startBattle(request: BattleRequest): BattleResponse {
            val m1 = fakeMonsters.first{ it.id == request.monster1Id}
            val m2 = fakeMonsters.first{ it.id == request.monster2Id}
            val winner = if(m1.speed >= m2.speed) m1 else m2
            val tie = m1.id == m2.id
            return BattleResponse(winner, tie)
        }
    }

    @Test
    fun `monsters are loaded correctly`() {
        val viewModel = MonstersViewModel(fakeMonstersService)
        val monsters = viewModel.monsters.getOrAwaitValue()
        assertEquals(2, monsters.size)
        assertEquals("Fake Monster", monsters[0].name)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `get computer monster correctly`() = runTest{
        val viewModel = MonstersViewModel(fakeMonstersService)

        val monsters = viewModel.monsters.getOrAwaitValue()
        viewModel.playerMonster.value = monsters[0]
        viewModel.getComputerMonster()

        val computer = viewModel.attackerMonster.getOrAwaitValue()
        assertNotNull(computer)
        assertNotEquals(viewModel.playerMonster.value?.id, computer.id)
        assertTrue(monsters.contains(computer))
    }

    @Test
    fun `get winner correctly`() {
        val viewModel = MonstersViewModel(fakeMonstersService)
        viewModel.playerMonster.value = fakeMonsters[0]
        viewModel.attackerMonster.value = fakeMonsters[1]

        val result = viewModel.startBattle().getOrAwaitValue()
        assertEquals("Fake Monster", result.winner.name)
    }


}
