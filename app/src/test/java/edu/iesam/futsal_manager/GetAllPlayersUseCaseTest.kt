package edu.iesam.futsal_manager

import edu.iesam.futsal_manager.features.players.domain.usecase.GetAllPlayersUseCase
import junit.framework.TestCase.assertEquals
import org.junit.Test

class GetAllPlayersUseCaseTest(

) {
    @Test
    fun getAllPlayers_returnsAllPlayers() {
        val playerMockDataSource = PlayerMockDataSource()
        val repository = FakePlayerRepository(playerMockDataSource)
        val getAllPlayersUseCase = GetAllPlayersUseCase(repository)
        val players = getAllPlayersUseCase.invoke()

        assertEquals(playerMockDataSource.getAll(), players)
    }


}