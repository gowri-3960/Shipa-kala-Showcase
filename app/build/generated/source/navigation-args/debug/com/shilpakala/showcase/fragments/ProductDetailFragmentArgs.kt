package com.shilpakala.showcase.fragments

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ProductDetailFragmentArgs(
  public val sculptureId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("sculptureId", this.sculptureId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("sculptureId", this.sculptureId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ProductDetailFragmentArgs {
      bundle.setClassLoader(ProductDetailFragmentArgs::class.java.classLoader)
      val __sculptureId : String?
      if (bundle.containsKey("sculptureId")) {
        __sculptureId = bundle.getString("sculptureId")
        if (__sculptureId == null) {
          throw IllegalArgumentException("Argument \"sculptureId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"sculptureId\" is missing and does not have an android:defaultValue")
      }
      return ProductDetailFragmentArgs(__sculptureId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ProductDetailFragmentArgs {
      val __sculptureId : String?
      if (savedStateHandle.contains("sculptureId")) {
        __sculptureId = savedStateHandle["sculptureId"]
        if (__sculptureId == null) {
          throw IllegalArgumentException("Argument \"sculptureId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"sculptureId\" is missing and does not have an android:defaultValue")
      }
      return ProductDetailFragmentArgs(__sculptureId)
    }
  }
}
