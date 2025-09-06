package uz.alisoft.office.ui.home.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class BannerNewsAdapter(activity: FragmentActivity):FragmentStateAdapter(activity) {
    private val screenList = mutableListOf<Fragment>()

    fun setData(list: List<Fragment>){
        screenList.clear()
        screenList.addAll(list)
    }
    override fun getItemCount(): Int = screenList.size

    override fun createFragment(position: Int): Fragment {
        return screenList[position]
    }

}
