package uz.alisoft.office.ui.saved.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil.ItemCallback
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import uz.alisoft.office.R
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.databinding.ItemDocSavedBinding
import uz.alisoft.office.util.DocUtil
import java.io.File

class SavedAdapter(private val listener:ISavedListener):ListAdapter<DocInfo, SavedAdapter.SavedVH>(diffUtil) {

    inner class SavedVH(private val binding:ItemDocSavedBinding):RecyclerView.ViewHolder(binding.root){

        fun onBind(model:DocInfo){
            var typeIcon = DocUtil.getTypeIcon(model.fileName)
            if (typeIcon == -1) {
                var file = File(model.path)
                if (file.exists()) {
                    binding.mIvType.load(File(model.path))
                } else {
                    binding.mIvType.load(com.cherry.lib.doc.R.drawable.all_doc_ic)
                }
            } else {
                binding.mIvType.load(typeIcon)
            }
            binding.mTvFileName.text = model.fileName
            binding.mTvFileDes.text = "${model.getFileType()} | ${model.fileSize}\n${model.createdAt}"
            if (model.isSaved){
                binding.ivSaved.setImageResource(R.drawable.ic_heart_filled)
            }else{
                binding.ivSaved.setImageResource(R.drawable.ic_heart_outline)
            }
            binding.ivSaved.setOnClickListener {
                listener.onUnStar(model)
            }
            binding.cardview.setOnClickListener {
                listener.onItemClick(model)
            }
            binding.root.setOnClickListener {
                listener.onItemClick(model)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SavedVH {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemDocSavedBinding.inflate(layoutInflater,parent,false)
        return SavedVH(binding)
    }

    override fun onBindViewHolder(holder: SavedVH, position: Int) {
        holder.onBind(getItem(position))
    }
    interface ISavedListener{
        fun onItemClick(model:DocInfo)
        fun onUnStar(model:DocInfo)
    }
}
private val diffUtil = object :ItemCallback<DocInfo>(){
    override fun areItemsTheSame(oldItem: DocInfo, newItem: DocInfo): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: DocInfo, newItem: DocInfo): Boolean {
        return oldItem.id == newItem.id
    }

}