package com.electrostat.localarchiver.Domain

data class NoteDomainModel(
    val id: Int,
    val title: String,
    val content: String,
    val date: java.util.Date
)