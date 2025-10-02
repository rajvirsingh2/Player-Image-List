package com.example.playerimagelist.model

import com.google.gson.annotations.SerializedName

data class PlayerApiResponse(
    @SerializedName("response")
    val response: PlayerResponse
)

data class PlayerResponse(
    @SerializedName("player")
    val player: Player
)

data class Player(
    @SerializedName("pid")
    val pid: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("short_name")
    val shortName: String,

    @SerializedName("birthdate")
    val birthdate: String,

    @SerializedName("nationality")
    val nationality: String,

    @SerializedName("playing_role")
    val playingRole: String?,

    @SerializedName("batting_style")
    val battingStyle: String?,

    @SerializedName("bowling_style")
    val bowlingStyle: String?,

    @SerializedName("fantasy_player_rating")
    val fantasyPlayerRating: Float,

    @SerializedName("thumb_url")
    val thumbUrl: String?,

    @SerializedName("logo_url")
    val logoUrl: String?
)
