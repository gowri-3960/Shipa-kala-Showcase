package com.shilpakala.showcase.fragments

import android.os.Bundle
import androidx.navigation.NavDirections
import com.shilpakala.showcase.R
import kotlin.Int
import kotlin.String

public class ProductDetailFragmentDirections private constructor() {
  private data class ActionProductDetailToTimeline(
    public val sculptureId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_productDetail_to_timeline

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("sculptureId", this.sculptureId)
        return result
      }
  }

  public companion object {
    public fun actionProductDetailToTimeline(sculptureId: String): NavDirections =
        ActionProductDetailToTimeline(sculptureId)
  }
}
