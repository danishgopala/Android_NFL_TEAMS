package com.bignerdranch.android.nflteams

import java.util.Date
import java.util.UUID

data class NFL_Team(
    val name: String,
    val fullName: String,
    val picture: String,
    val district: String,
    val districtFull: String,
    val stadium: String,
    val longitude: Double,
    val latitude: Double
)
