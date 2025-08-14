package com.example.movies.domain.model

//Movie uygulamanın temiz veri modeli . API dan gelen ham veriyi (dto) mapleyip UI a hazır hale getirir.

data class Movie(
    val id: Int, // unique id
    val title: String, //başlık
    val overview: String, //açıklama
    val posterUrl: String?,   // w342
    val backdropUrl: String?, // w780
    val voteAverage: Double, // puanlama
    val releaseDate: String? // çıkış tarihi
)
