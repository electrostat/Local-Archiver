package com.electrostat.localarchiver.Data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.electrostat.localarchiver.Domain.NoteDomainModel
import java.sql.Date

@Entity
data class Note(
    @PrimaryKey val uid: Int,
    @ColumnInfo(name = "title") val title: String?,
    @ColumnInfo(name = "content") val content: String?,
    @ColumnInfo(name = "creationDate") val creationDate: Date?,
    @ColumnInfo(name = "updateDate") val updateDate: Date?
)

fun Note.toDomain(): NoteDomainModel {
    return NoteDomainModel(
        id = uid,
        title = title ?: "",
        content = content ?: "",
        date = updateDate ?: creationDate ?: java.util.Date()
    )
}

fun NoteDomainModel.toEntity(): Note {
    return Note(
        uid = id,
        title = title,
        content = content,
        updateDate = date as Date?,
        creationDate = null // Or handle as needed
    )
}
