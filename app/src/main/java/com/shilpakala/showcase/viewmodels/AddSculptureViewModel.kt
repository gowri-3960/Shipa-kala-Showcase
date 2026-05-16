package com.shilpakala.showcase.viewmodels

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.repository.SculptureRepository
import kotlinx.coroutines.launch

/**
 * Backs the "Add Your Artwork" form.
 *
 * Collects the picked image Uri + form fields, validates them, and persists
 * a new sculpture via the repository. Exposes a one-shot success event the
 * fragment uses to pop back to the gallery.
 */
class AddSculptureViewModel(private val repo: SculptureRepository) : ViewModel() {

    private val _imageUri = MutableLiveData<Uri?>(null)
    val imageUri: LiveData<Uri?> = _imageUri

    private val _saving = MutableLiveData(false)
    val saving: LiveData<Boolean> = _saving

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    private val _saved = MutableLiveData<String?>(null)
    val saved: LiveData<String?> = _saved   // emits the new sculpture id

    fun onImagePicked(uri: Uri?) {
        _imageUri.value = uri
    }

    fun save(
        title: String,
        description: String,
        artist: String,
        region: String,
        material: String,
        style: String,
        heightCm: String,
        price: String,
        currency: String
    ) {
        val image = _imageUri.value
        if (image == null) {
            _error.value = "Please add a photo of the artwork."
            return
        }
        if (title.isBlank()) {
            _error.value = "A title is required."
            return
        }
        if (description.isBlank()) {
            _error.value = "Please add a short description."
            return
        }
        val height = heightCm.trim().toIntOrNull()
        if (height == null || height <= 0) {
            _error.value = "Height (in cm) must be a positive number."
            return
        }
        val priceValue: Double? = price.trim().takeIf { it.isNotBlank() }?.let { raw ->
            val parsed = raw.replace(",", "").toDoubleOrNull()
            if (parsed == null || parsed < 0) {
                _error.value = "Price must be a number, or leave it blank for 'on request'."
                return
            }
            parsed
        }

        viewModelScope.launch {
            _error.value = null
            _saving.value = true
            try {
                val s = repo.addUserSculpture(
                    title = title,
                    description = description,
                    artist = artist,
                    region = region,
                    material = material,
                    style = style,
                    heightCm = height,
                    price = priceValue,
                    currency = currency,
                    sourceImage = image
                )
                _saved.value = s.id
            } catch (t: Throwable) {
                _error.value = t.localizedMessage ?: "Could not save the artwork."
            } finally {
                _saving.value = false
            }
        }
    }

    fun consumeSavedEvent() { _saved.value = null }
    fun consumeError() { _error.value = null }
}
