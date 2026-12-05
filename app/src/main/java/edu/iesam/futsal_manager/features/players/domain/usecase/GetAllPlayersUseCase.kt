package edu.iesam.futsal_manager.features.players.domain.usecase

import edu.iesam.futsal_manager.features.players.domain.model.Player
import edu.iesam.futsal_manager.features.players.domain.repository.PlayerRepository

class GetAllPlayersUseCase(private val playerRepository: PlayerRepository) {
        operator fun invoke(): List<Player>{
        return playerRepository.getAllPlayers()
    }
}