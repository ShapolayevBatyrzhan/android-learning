package com.example.trainjun.movie

import kotlinx.serialization.Serializable

@Serializable
data class ShowDto(
    val id: Int,
    val name: String,
    val premiered: String?,
    val summary: String?,
    val genres: List<String>,
    val rating: RatingDto?,
    val image: ImageDto?
)
@Serializable
data class RatingDto(
    val average: Double?
)

@Serializable
data class ImageDto(
    val medium: String?,
    val original: String?
)

@Serializable
data class ShowResultDto(
    val score: Double,
    val show: ShowDto
)