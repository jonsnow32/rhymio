package jonsnow.rhymio.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import jonsnow.rhymio.databinding.FragmentHomeBinding
import jonsnow.rhymio.utils.AutoClearedValue.Companion.autoCleared

class HomeFragment : Fragment() {
  private var binding by autoCleared<FragmentHomeBinding>()

  override fun onCreateView(
    inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
  ): View {
    binding = FragmentHomeBinding.inflate(inflater, container, false)
    return binding.root
  }
}
