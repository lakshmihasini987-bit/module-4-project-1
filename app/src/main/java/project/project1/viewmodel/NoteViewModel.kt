package project.project1.viewmodel

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import project.project1.data.local.AppDatabase
import project.project1.data.model.Note
import project.project1.repository.NoteRepository

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>
    
    private val _syncStatus = MutableLiveData<String>()
    val syncStatus: LiveData<String> = _syncStatus

    private val _isOnline = MutableLiveData<Boolean>(true) // Simplified for this example
    val isOnline: LiveData<Boolean> = _isOnline

    init {
        val noteDao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        allNotes = repository.allNotes
        _syncStatus.value = "Idle"
    }

    fun insertNote(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(note)
    }

    fun updateNote(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(note)
    }

    fun deleteNote(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(note)
    }

    fun syncNotes() = viewModelScope.launch {
        _syncStatus.value = "Syncing..."
        repository.syncWithServer()
        _syncStatus.value = "Synced"
    }
}