package uz.alisoft.office.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import uz.alisoft.office.R
import uz.alisoft.office.databinding.DialogLanguageBinding

class LanguageDialog(private val listener: ILanguageListener) : DialogFragment(),
    View.OnClickListener {
    private var _binding: DialogLanguageBinding? = null
    private val binding get() = _binding!!
    private var lang = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogLanguageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        lang = arguments?.getString("key_language") ?: "en"
        val drawableUz = ResourcesCompat.getDrawable(resources, uz.alisoft.office.core.designsystem.R.drawable.ic_flag_uzs, null)
        val drawableRu = ResourcesCompat.getDrawable(resources, uz.alisoft.office.core.designsystem.R.drawable.ic_flag_rus, null)
        val drawableEn = ResourcesCompat.getDrawable(resources, uz.alisoft.office.core.designsystem.R.drawable.ic_flag_usd, null)
        val drawableCheck = ResourcesCompat.getDrawable(resources, R.drawable.ic_baseline_radio_button, null)
        when (lang) {
            "uz" -> {
                binding.btnLangUz.setCompoundDrawablesWithIntrinsicBounds(
                    drawableUz,
                    null,
                    drawableCheck,
                    null
                )
                binding.btnLangRus.setCompoundDrawablesWithIntrinsicBounds(
                    drawableRu,
                    null,
                    null,
                    null
                )
                binding.btnLangEng.setCompoundDrawablesWithIntrinsicBounds(
                    drawableEn,
                    null,
                    null,
                    null
                )
            }
            "ru" -> {
                binding.btnLangRus.setCompoundDrawablesWithIntrinsicBounds(
                    drawableRu,
                    null,
                    drawableCheck,
                    null
                )
                binding.btnLangUz.setCompoundDrawablesWithIntrinsicBounds(
                    drawableUz,
                    null,
                    null,
                    null
                )
                binding.btnLangEng.setCompoundDrawablesWithIntrinsicBounds(
                    drawableEn,
                    null,
                    null,
                    null
                )
            }
            "en" -> {
                binding.btnLangEng.setCompoundDrawablesWithIntrinsicBounds(
                    drawableEn,
                    null,
                    drawableCheck,
                    null
                )
                binding.btnLangUz.setCompoundDrawablesWithIntrinsicBounds(
                    drawableUz,
                    null,
                    null,
                    null
                )
                binding.btnLangRus.setCompoundDrawablesWithIntrinsicBounds(
                    drawableRu,
                    null,
                    null,
                    null
                )
            }
        }

        binding.btnLangUz.setOnClickListener(this)
        binding.btnLangRus.setOnClickListener(this)
        binding.btnLangEng.setOnClickListener(this)

        binding.btnCloseTop.setOnClickListener(this)
        binding.btnCloseFooter.setOnClickListener(this)
    }


    override fun onClick(item: View?) {
        when (item?.id) {
            R.id.btn_lang_uz -> {
                if (lang != "uz") {
                    listener.onSelectLang("uz")
                    dismiss()
                }
            }
            R.id.btn_lang_rus -> {
                if (lang != "ru") {
                    listener.onSelectLang("ru")
                    dismiss()
                }

            }
            R.id.btn_lang_eng -> {
                if (lang != "en") {
                    listener.onSelectLang("en")
                    dismiss()
                }

            }
            R.id.btn_close_top -> dismiss()
            R.id.btn_close_footer -> dismiss()
        }
    }

    override fun getTheme(): Int = R.style.FullScreenDialogTransparent

    companion object {
        fun getInstaince(lang: String, listener: ILanguageListener): LanguageDialog {
            val bundle = bundleOf(Pair("key_language", lang))
            val fragment = LanguageDialog(listener)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

interface ILanguageListener {
    fun onSelectLang(lang: String)
}
