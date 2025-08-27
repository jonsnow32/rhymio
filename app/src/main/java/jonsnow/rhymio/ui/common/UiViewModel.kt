package jonsnow.rhymio.ui.common

import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.material.navigation.NavigationBarView
import jonsnow.rhymio.MainActivity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted.Companion.Lazily
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class UiViewModel : ViewModel() {
  val systemInsets = MutableStateFlow(Insets())
  private val navViewInsets = MutableStateFlow(Insets())
  private val playerNavViewInsets = MutableStateFlow(Insets())
  private val playerInsets = MutableStateFlow(Insets())

  data class Insets(
    val top: Int = 0,
    val bottom: Int = 0,
    val start: Int = 0,
    val end: Int = 0
  ) {
    fun add(vararg insets: Insets) = insets.fold(this) { acc, it ->
      Insets(
        acc.top + it.top,
        acc.bottom + it.bottom,
        acc.start + it.start,
        acc.end + it.end
      )
    }
  }
  val combined = systemInsets.combine(navViewInsets) { system, nav ->
    system.add(nav)
  }.combine(playerInsets) { system, player ->
    system.add(player)
  }.stateIn(viewModelScope, Lazily, Insets())

  fun getSnackbarInsets(): Insets {
    return navViewInsets.value.add(playerInsets.value)
  }

  companion object {
    const val BACKGROUND_GRADIENT = "bg_gradient"
    const val NAVBAR_GRADIENT = "navbar_gradient"
    fun MainActivity.setupNavBarAndInsets(
        uiViewModel: UiViewModel,
        root: View,
        navView: NavigationBarView
    ) {
      uiViewModel.systemInsets.value = Insets(
        top = root.paddingTop,
        bottom = root.paddingBottom,
        start = root.paddingStart,
        end = root.paddingEnd
      )
      uiViewModel.navViewInsets.value = Insets(
        top = 0,
        bottom = navView.height,
        start = 0,
        end = 0
      )
      uiViewModel.playerNavViewInsets.value = Insets(
        top = 0,
        bottom = navView.height,
        start = 0,
        end = 0
      )
      uiViewModel.playerInsets.value = Insets(
        top = 0,
        bottom = 0,
        start = 0,
        end = 0
      )
    }
  }
}
