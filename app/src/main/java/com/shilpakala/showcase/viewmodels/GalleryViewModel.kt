package com.shilpakala.showcase.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.models.Sculpture
import com.shilpakala.showcase.repository.SculptureRepository
import kotlinx.coroutines.launch

/**
 * Drives the gallery grid. Holds the list of sculptures, a "loading" flag
 * for swipe-to-refresh, and an optional error message.
 */
class GalleryViewModel(private val repo: SculptureRepository) : ViewModel() {

    private val _items = MutableLiveData<List<Sculpture>>(emptyList())
    val items: LiveData<List<Sculpture>> = _items

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _items.value = repo.loadAll()
            } catch (t: Throwable) {
                _error.value = t.localizedMessage ?: "Could not load the gallery."
            } finally {
                _loading.value = false
            }
        }
    }
}
