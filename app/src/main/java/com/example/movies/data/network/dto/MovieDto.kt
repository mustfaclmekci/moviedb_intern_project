package com.example.movies.data.network.dto

import com.squareup.moshi.Json
//tmdb den gelen json u kotlin veri sınıfına dönüştürme işlemi
data class MovieDto(
    val id: Int, //tmdb nin verdiği id
    @Json(name = "title") val title: String?, //film başlığı
    @Json(name = "name") val name: String?, // tv seri başlığı
    val overview: String?, //açıklama
    @Json(name = "poster_path") val posterPath: String?, //resim
    @Json(name = "backdrop_path") val backdropPath: String?, //resim
    @Json(name = "vote_average") val voteAverage: Double?,//10 üzerinden ortalama puan double olarak
    @Json(name = "release_date") val releaseDate: String? //film çıkış tarihi
)
