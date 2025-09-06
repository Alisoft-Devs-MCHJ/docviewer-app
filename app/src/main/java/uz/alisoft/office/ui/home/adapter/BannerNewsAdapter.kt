package uz.alisoft.office.ui.home.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class BannerNewsAdapter(activity: FragmentActivity,
                        private val screenList: List<Fragment>):FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = screenList.size

    override fun createFragment(position: Int): Fragment {
        return screenList[position]
    }

}
