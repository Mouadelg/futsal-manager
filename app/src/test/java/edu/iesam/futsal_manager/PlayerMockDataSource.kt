package edu.iesam.futsal_manager

import edu.iesam.futsal_manager.features.players.domain.model.FederationStatus
import edu.iesam.futsal_manager.features.players.domain.model.Player
import edu.iesam.futsal_manager.features.players.domain.model.PlayerPosition
import java.time.LocalDate

class PlayerMockDataSource {
    fun getAll(): List<Player> {
        return listOf(
            Player(
                "1",
                "Javi",
                "Sanz",
                LocalDate.of(1998, 3, 21),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.DEFENDER),
                5,
                "MA"
            ),

            Player(
                "2",
                "Sergio",
                "Martín",
                LocalDate.of(2001, 7, 9),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.GOALKEEPER),
                1,
                "FR"
            ),

            Player(
                "3",
                "Hamza",
                "Amrani",
                LocalDate.of(2004, 2, 17),
                FederationStatus.PENDING,
                null,
                setOf(PlayerPosition.WINGER),
                null,
                "ES"
            ),

            Player(
                "4",
                "Diego",
                "Gómez",
                LocalDate.of(1996, 11, 24),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.PIVOT),
                9,
                "ES"
            ),

            Player(
                "5",
                "Álvaro",
                "Jiménez",
                LocalDate.of(2003, 8, 12),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.WINGER, PlayerPosition.PIVOT),
                7,
                "ES"
            ),

            Player(
                "6",
                "Rubén",
                "Hernández",
                LocalDate.of(1999, 4, 6),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.DEFENDER, PlayerPosition.WINGER),
                4,
                "ES"
            ),

            Player(
                "7",
                "Iker",
                "Muñoz",
                LocalDate.of(2005, 6, 19),
                FederationStatus.NOT_REGISTERED,
                null,
                setOf(PlayerPosition.WINGER),
                null,
                "ES"
            ),

            Player(
                "8",
                "Jorge",
                "Serrano",
                LocalDate.of(1997, 9, 3),
                FederationStatus.ACTIVE,
                null,
                setOf(PlayerPosition.GOALKEEPER),
                13,
                "ES"
            )
        )
    }
}