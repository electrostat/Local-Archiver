package com.electrostat.localarchiver.Data

import com.electrostat.localarchiver.Domain.NoteDomainModel
import com.electrostat.localarchiver.Domain.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepositoryImpl(
    private val noteDao: NoteDao
) : NoteRepository {

    override suspend fun getNoteById(id: Int): NoteDomainModel {
        // Fetch entity from Room and map to domain
        return noteDao.getById(id).toDomain()
    }

    override suspend fun saveNote(note: NoteDomainModel) {
        // Map domain back to entity and save to Room
        noteDao.insert(note.toEntity())
    }

    override fun getNotes(): Flow<List<NoteDomainModel>> {
        return noteDao.getAll().map { entityList ->
            entityList.map { it.toDomain() } // Map each Room entity to Domain model
        }
    }
}
