package edu.iesam.futsal_manager

import edu.iesam.futsal_manager.features.players.domain.model.FederationStatus
import edu.iesam.futsal_manager.features.players.domain.model.Player
import edu.iesam.futsal_manager.features.players.domain.model.PlayerPosition
import org.junit.Test

import org.junit.Assert.*
import java.time.LocalDate

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class PlayerTest {
    @Test
    fun playerAge_isCorrect() {
        val player1 = Player(
            "1", "Mouad", "El Gharef", LocalDate.now().minusYears(22), FederationStatus.ACTIVE,"PHOTO MOUAD", setOf(PlayerPosition.WINGER,
                PlayerPosition.PIVOT),8
        )
        assertEquals(22, player1.age)

    }
}