package uz.alisoft.office.ui.home

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import com.cherry.lib.doc.DocViewerActivity
import com.cherry.lib.doc.bean.DocSourceType
import com.cherry.lib.doc.bean.FileType
import com.cherry.lib.doc.util.FileUtils
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import uz.alisoft.office.data.IPreference
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.databinding.FragmentHome1Binding
import uz.alisoft.office.ui.home.adapter.BannerNewsAdapter
import uz.alisoft.office.ui.home.adapter.DocAdapter
import uz.alisoft.office.ui.home.adapter.DocCellViewHolder
import uz.alisoft.office.ui.home.banner.BannerFragment
import uz.alisoft.office.ui.home.banner.IBannerClickListener
import uz.alisoft.office.util.widget.BounceEdgeEffectFactory
import java.io.File
import java.util.Date
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment1 : Fragment(), OnClickListener, DocCellViewHolder.IDocCellListener,
    IBannerClickListener, Runnable {

    private var _binding: FragmentHome1Binding? = null
    private val binding get() = _binding!!
    @Inject
    lateinit var preference: IPreference

    private val mDocAdapter: DocAdapter by lazy { DocAdapter(this, lang = preference.language) }

    private val viewModel: HomeViewModel by activityViewModels()
    private val handler = Handler(Looper.getMainLooper())

    private var isSliderShow: Boolean = false

    private val observableNews = Observer<List<NewsData>> { d ->
        val screenList = mutableListOf<Fragment>()
        d.forEach { screenList.add(BannerFragment.getInstaince(it, this)) }
        val bannerAdapter = BannerNewsAdapter(requireActivity(), screenList)
        binding.vpStart.adapter = bannerAdapter
        TabLayoutMediator(binding.tabIndicator, binding.vpStart) { tab, _ ->
            tab.view.isClickable = false
        }.attach()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHome1Binding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isSliderShow = true
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            v.updatePadding(top = statusBarHeight)
            insets
        }
        setUpViews()
        setUpObserver()
    }

    private fun setUpViews() {
        if (isSliderShow) {
            isSliderShow = false
            val screenList = mutableListOf<Fragment>()
            screenList.add(
                BannerFragment.getInstaince(NewsData(
                        url = "https://islom.uz/img", createdAt = Date()), this))
            screenList.add(
                BannerFragment.getInstaince(NewsData(
                        url = "https://islom.uz/img", createdAt = Date()), this))
            screenList.add(
                BannerFragment.getInstaince(NewsData(
                        url = "https://islom.uz/img", createdAt = Date()), this))
            val bannerAdapter = BannerNewsAdapter(requireActivity(), screenList)
            binding.vpStart.adapter = bannerAdapter
            TabLayoutMediator(binding.tabIndicator, binding.vpStart) { tab, _ ->
                tab.view.isClickable = false
            }.attach()
        }
        binding.include.mRvDoc.adapter = mDocAdapter
        binding.include.mRvDoc.edgeEffectFactory = BounceEdgeEffectFactory()
        handler.postDelayed(this, 3_000L)
    }

    private fun setUpObserver() {
        lifecycleScope.launch {
            viewModel.getGroupedDocsFlow().collect {
                mDocAdapter.setDat(it)
            }
        }
        viewModel.liveNewsData.observe(viewLifecycleOwner, observableNews)
    }

    override fun onClick(p0: View?) {

    }

    override fun onItemClick(data: DocInfo) {
        if (data.type==0){
            if (checkSupport(data.path)) {
                openDoc(data.path, DocSourceType.PATH)
            }
        }else{
            val file = File(requireContext().cacheDir, data.fileName)
            openDoc(file.absolutePath, DocSourceType.PATH)
        }

    }

    override fun onItemClick(id: Long, isSaved: Boolean) {
        viewModel.isSaved(id, isSaved)
    }

    private fun openDoc(path: String, docSourceType: Int, type: Int? = null) {
        DocViewerActivity.launchDocViewer(
            requireActivity() as AppCompatActivity, docSourceType, path, type
        )
    }

    fun checkSupport(path: String): Boolean {
        var fileType = FileUtils.getFileTypeForUrl(path)
        Log.e(javaClass.simpleName, "fileType = $fileType")
        return fileType != FileType.NOT_SUPPORT
    }

    override fun onBannerClick() {

    }

    override fun run() {
        val position = binding.vpStart.currentItem
        binding.vpStart.setCurrentItem((position + 1) % 4, true)
        handler.postDelayed(this, 3_000L)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(this)
        _binding = null
    }
}