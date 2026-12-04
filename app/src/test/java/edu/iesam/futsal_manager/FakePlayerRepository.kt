package edu.iesam.futsal_manager

import edu.iesam.futsal_manager.features.players.domain.model.Player
import edu.iesam.futsal_manager.features.players.domain.repository.PlayerRepository

class FakePlayerRepository(private val mockDataSource: PlayerMockDataSource) : PlayerRepository {
    override fun getAllPlayers(): List<Player> {
        return mockDataSource.getAll()
    }
}