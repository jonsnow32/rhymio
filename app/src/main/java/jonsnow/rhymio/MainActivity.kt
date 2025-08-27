package jonsnow.rhymio

import android.graphics.Color.TRANSPARENT
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.add
import androidx.fragment.app.commit
import com.google.android.material.navigation.NavigationBarView
import jonsnow.rhymio.ui.common.UiViewModel
import jonsnow.rhymio.ui.common.UiViewModel.Companion.setupNavBarAndInsets
import jonsnow.rhymio.databinding.ActivityMainBinding
import jonsnow.rhymio.ui.home.HomeFragment
import jonsnow.rhymio.utils.UiUtils.isNightMode


class MainActivity : AppCompatActivity() {
  val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }
  private val uiViewModel by viewModels<UiViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(binding.root)
    enableEdgeToEdge(
      SystemBarStyle.auto(TRANSPARENT, TRANSPARENT),
      if (isNightMode()) SystemBarStyle.dark(TRANSPARENT)
      else SystemBarStyle.light(TRANSPARENT, TRANSPARENT)
    )
    setupNavBarAndInsets(uiViewModel, binding.root, binding.navView as NavigationBarView)
    supportFragmentManager.commit {
      if (savedInstanceState != null) return@commit
      add<HomeFragment>(R.id.navHostFragment, "home")
    }
  }



}
