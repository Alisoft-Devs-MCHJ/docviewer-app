package uz.alisoft.office.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.size.Scale
import coil.transform.RoundedCornersTransformation
import uz.alisoft.office.R
import uz.alisoft.office.databinding.ItemSliderNewBinding
import uz.alisoft.office.ui.home.NewsData

class BannerAdapter() : RecyclerView.Adapter<BannerAdapter.BannerViewHolder>() {

    private val items = mutableListOf<NewsData>()

    fun setData(it: List<NewsData>){
        items.clear()
        items.addAll(it)
        notifyDataSetChanged()
    }
    inner class BannerViewHolder(val binding: ItemSliderNewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(data: NewsData) {
            binding.image.load(data.url) {
                crossfade(true)
                scale(Scale.FILL)
                placeholder(R.drawable.ic_placeholder)
                transformations(RoundedCornersTransformation(10.0F))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val binding = ItemSliderNewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BannerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}