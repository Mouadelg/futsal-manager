package edu.iesam.futsal_manager.features.players.domain.model

import java.time.LocalDate
import java.time.Period

data class Player(
    val id: String,
    val firstName: String,
    val lastName: String,
    val birthDate: LocalDate,
    val federationStatus: FederationStatus,
    val profilePhotoUri: String?,
    val positions: Set<PlayerPosition>,
    val shirtNumber: Int?,
    val nationalityCode: String
){
    val age: Int
        get() = Period.between(birthDate, LocalDate.now()).years
}