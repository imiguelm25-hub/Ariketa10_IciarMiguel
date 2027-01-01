package com.example.ariketa10_iciarmiguel.model

import java.util.UUID

data class Bidaia(
    val id: String = UUID.randomUUID().toString(),
    val helmuga: String,
    val herrialdea: String,
    val iraupenaEgunak: Int,
    val deskribapena: String
)

object HasierakoBidaiak {
    val bidaiakList = listOf(
        Bidaia(
            helmuga = "Donostia",
            herrialdea = "Euskal Herria",
            iraupenaEgunak = 3,
            deskribapena = "Kontxako badia, alde zaharra eta pintxoak dastatzea."
        ),
        Bidaia(
            helmuga = "Erroma",
            herrialdea = "Italia",
            iraupenaEgunak = 5,
            deskribapena = "Koliseoa, Vatikanoko museoak eta pasta gozoa."
        ),
        Bidaia(
            helmuga = "Kyoto",
            herrialdea = "Japonia",
            iraupenaEgunak = 8,
            deskribapena = "Tenplu tradizionalak, banbu basoak eta kultura ezagutzea."
        ),
        Bidaia(
            helmuga = "Reykjavik",
            herrialdea = "Islandia",
            iraupenaEgunak = 7,
            deskribapena = "Aurora borealak, ur-jauziak eta paisaia bolkanikoak."
        )
    )
}