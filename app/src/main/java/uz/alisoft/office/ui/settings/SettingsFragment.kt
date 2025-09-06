package uz.alisoft.office.ui.settings


import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import dagger.hilt.android.AndroidEntryPoint
import uz.alisoft.office.AppString
import uz.alisoft.office.R
import uz.alisoft.office.data.IPreference
import uz.alisoft.office.databinding.ScreenSettingsBinding
import uz.alisoft.office.util.AppUtil
import uz.alisoft.office.util.LocaleHelper
import javax.inject.Inject


@AndroidEntryPoint
class SettingsFragment : Fragment(), View.OnClickListener, ILanguageListener {
    private var _binding: ScreenSettingsBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var localeHelper: LocaleHelper

    @Inject
    lateinit var sharedPref: SharedPreferences

    @Inject
    lateinit var preference: IPreference

    private var mListener: ILanguageListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is ILanguageListener) {
            mListener = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = ScreenSettingsBinding.inflate(inflater, container, false)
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
        binding.settingsLanguage.setOnClickListener(this)


        val version = AppUtil.getVersionName(requireContext())
        binding.appVersion.text = getString(AppString.app_version, version)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.settings_language -> {
                val dialog = LanguageDialog.getInstaince(preference.language, this)
                dialog.show(childFragmentManager, "dialog_language")
            }
            else -> {}
        }
    }

    override fun onSelectLang(lang: String) {
        localeHelper.setLocale(requireContext(), lang)
        mListener?.onSelectLang(lang)
        binding.materialToolbar.title = getString(AppString.menu_settings)
        binding.settingsLanguage.text = getString(AppString.select_language_settings_title)
        binding.settingsTheme.text = getString(AppString.select_theme_settings_title)

    }

    override fun onDetach() {
        super.onDetach()
        mListener = null
    }
}