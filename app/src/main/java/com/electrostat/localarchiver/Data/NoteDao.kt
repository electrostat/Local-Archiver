package com.electrostat.localarchiver.Data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM note")
    fun getAll(): Flow<List<Note>>

    @Query("SELECT * FROM note WHERE uid IN (:noteIds)")
    fun loadAllByIds(noteIds: IntArray): List<Note>

    @Query("SELECT * FROM note WHERE uid LIKE :id LIMIT 1")
    fun getById(id: Int): Note

    @Insert
    fun insertAll(vararg notes: Note)

    @Insert
    fun insert(note: Note)

    @Delete
    fun delete(note: Note)
}