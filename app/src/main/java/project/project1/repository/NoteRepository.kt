package project.project1.repository

import androidx.lifecycle.LiveData
import project.project1.data.local.NoteDao
import project.project1.data.model.Note

class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    suspend fun update(note: Note) {
        noteDao.update(note)
    }

    suspend fun delete(note: Note) {
        noteDao.delete(note)
    }

    suspend fun getUnsyncedNotes(): List<Note> {
        return noteDao.getUnsyncedNotes()
    }
    
    // In a real app, this would handle API calls too
    suspend fun syncWithServer() {
        // Simulate network delay
        kotlinx.coroutines.delay(2000)
        val unsynced = noteDao.getUnsyncedNotes()
        unsynced.forEach {
            val syncedNote = it.copy(isSynced = true)
            noteDao.update(syncedNote)
        }
    }
}