package com.shilpakala.showcase.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shilpakala.showcase.models.HeritageStyle
import com.shilpakala.showcase.repository.SculptureRepository

class HeritageViewModel(repo: SculptureRepository) : ViewModel() {

    private val _styles = MutableLiveData<List<HeritageStyle>>(repo.heritageStyles())
    val styles: LiveData<List<HeritageStyle>> = _styles
}
