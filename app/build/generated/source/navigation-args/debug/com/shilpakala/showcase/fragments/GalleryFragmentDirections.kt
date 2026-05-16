package com.shilpakala.showcase.fragments

import android.os.Bundle
import androidx.navigation.NavDirections
import com.shilpakala.showcase.R
import kotlin.Int
import kotlin.String

public class GalleryFragmentDirections private constructor() {
  private data class ActionGalleryToProductDetail(
    public val sculptureId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_gallery_to_productDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("sculptureId", this.sculptureId)
        return result
      }
  }

  public companion object {
    public fun actionGalleryToProductDetail(sculptureId: String): NavDirections =
        ActionGalleryToProductDetail(sculptureId)
  }
}
