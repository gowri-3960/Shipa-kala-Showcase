package com.shilpakala.showcase.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.models.Sculpture
import com.shilpakala.showcase.repository.SculptureRepository
import com.shilpakala.showcase.utils.AIDescriptionHelper
import kotlinx.coroutines.launch

/**
 * Backs the product detail screen. Loads the sculpture by id and, on demand,
 * asks the AI helper for an alternate description and 3 candidate titles.
 */
class ProductDetailViewModel(
    private val repo: SculptureRepository
) : ViewModel() {

    private val _sculpture = MutableLiveData<Sculpture?>(null)
    val sculpture: LiveData<Sculpture?> = _sculpture

    private val _aiDescription = MutableLiveData<String?>(null)
    val aiDescription: LiveData<String?> = _aiDescription

    private val _aiTitles = MutableLiveData<List<String>>(emptyList())
    val aiTitles: LiveData<List<String>> = _aiTitles

    private val _aiLoading = MutableLiveData(false)
    val aiLoading: LiveData<Boolean> = _aiLoading

    fun load(id: String) {
        viewModelScope.launch {
            _sculpture.value = repo.findById(id)
        }
    }

    fun generateAiDescription() {
        val current = _sculpture.value ?: return
        viewModelScope.launch {
            _aiLoading.value = true
            try {
                _aiDescription.value = AIDescriptionHelper.generate(current)
                _aiTitles.value = AIDescriptionHelper.suggestTitles(current)
            } finally {
                _aiLoading.value = false
            }
        }
    }
}
