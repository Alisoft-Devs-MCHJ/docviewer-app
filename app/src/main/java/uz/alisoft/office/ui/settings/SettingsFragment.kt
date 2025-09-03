package uz.alisoft.office.ui.settings

import android.content.Intent
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.yatik.qrscanner.ui.SettingsActivity

class SettingsFragment: Fragment() {
    override fun onStart() {
        super.onStart()
        Intent(requireContext(), SettingsActivity::class.java).apply {
            startActivity(this)
        }
    }

    override fun onPause() {
        super.onPause()
        findNavController().popBackStack()
    }

}