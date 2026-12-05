package edu.iesam.futsal_manager.features.players.domain.repository

import edu.iesam.futsal_manager.features.players.domain.model.Player

interface PlayerRepository {
    fun getAllPlayers(): List<Player>
}