package ro.pub.cs.systems.eim.compassapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class City(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val isCustom: Boolean = false,
    val id: String? = null
)
