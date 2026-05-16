package com.shilpakala.showcase.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.models.TimelineStep
import com.shilpakala.showcase.repository.SculptureRepository
import kotlinx.coroutines.launch

/**
 * Hosts the work-in-progress steps for a single sculpture.
 */
class TimelineViewModel(private val repo: SculptureRepository) : ViewModel() {

    private val _steps = MutableLiveData<List<TimelineStep>>(emptyList())
    val steps: LiveData<List<TimelineStep>> = _steps

    private val _title = MutableLiveData<String>("")
    val title: LiveData<String> = _title

    fun load(sculptureId: String) {
        viewModelScope.launch {
            val s = repo.findById(sculptureId) ?: return@launch
            _title.value = s.title
            _steps.value = s.timeline
        }
    }
}
