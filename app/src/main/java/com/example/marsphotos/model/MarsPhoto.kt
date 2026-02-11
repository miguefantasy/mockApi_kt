
package com.example.marsphotos.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MarsPhoto(
    val id: String,
    val name: String,
    @SerialName(value = "img_src")
    val imgSrc: String
)