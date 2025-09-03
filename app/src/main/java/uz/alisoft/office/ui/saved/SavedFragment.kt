package uz.alisoft.office.ui.saved

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.databinding.FragmentSavedBinding
import uz.alisoft.office.ui.saved.adapter.SavedAdapter

@AndroidEntryPoint
class SavedFragment : Fragment(), SavedAdapter.ISavedListener {

    private var _binding: FragmentSavedBinding? = null
    private val binding get() = _binding!!
    private val adapter by lazy { SavedAdapter(this) }
    private val viewModel: SavedViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSavedBinding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            v.updatePadding(top = statusBarHeight)
            insets
        }
        binding.rvSaved.adapter = adapter
        lifecycleScope.launch {
            viewModel.getList().collect {
                binding.textSaved.isVisible = it.isEmpty()
                adapter.submitList(it)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onItemClick(model: DocInfo) {
        viewModel.isSaved(model.id, !(model.isSaved))
    }
}