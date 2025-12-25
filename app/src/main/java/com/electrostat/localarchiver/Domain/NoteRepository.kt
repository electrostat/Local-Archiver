package com.electrostat.localarchiver.Domain

import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    suspend fun getNoteById(id: Int): NoteDomainModel?
    suspend fun saveNote(note: NoteDomainModel)

    fun getNotes(): Flow<List<NoteDomainModel>>
}