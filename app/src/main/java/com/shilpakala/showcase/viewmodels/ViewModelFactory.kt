package com.shilpakala.showcase.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.shilpakala.showcase.repository.SculptureRepository

/**
 * Tiny factory that injects [SculptureRepository] into every ViewModel.
 * Avoids pulling in Hilt/Dagger for a four-screen demo.
 */
class ViewModelFactory(appContext: Context) : ViewModelProvider.Factory {

    private val repo = SculptureRepository(appContext.applicationContext)

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(GalleryViewModel::class.java) ->
                GalleryViewModel(repo) as T
            modelClass.isAssignableFrom(ProductDetailViewModel::class.java) ->
                ProductDetailViewModel(repo) as T
            modelClass.isAssignableFrom(TimelineViewModel::class.java) ->
                TimelineViewModel(repo) as T
            modelClass.isAssignableFrom(HeritageViewModel::class.java) ->
                HeritageViewModel(repo) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        }
    }
}
