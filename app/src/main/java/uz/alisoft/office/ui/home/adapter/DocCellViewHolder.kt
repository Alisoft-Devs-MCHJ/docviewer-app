package uz.alisoft.office.ui.home.adapter

import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.cherry.lib.doc.bean.FileType
import com.cherry.lib.doc.util.FileUtils
import uz.alisoft.office.AppColor
import uz.alisoft.office.R
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.databinding.RvDocItemCellBinding
import uz.alisoft.office.util.DocUtil
import java.io.File

/*
 * -----------------------------------------------------------------
 * Copyright (C) 2018-2028, by Victor, All rights reserved.
 * -----------------------------------------------------------------
 * File: DocViewHolder
 * Author: Victor
 * Date: 2023/10/26 10:57
 * Description: 
 * -----------------------------------------------------------------
 */

class DocCellViewHolder(
    private val binding: RvDocItemCellBinding, private val listener: IDocCellListener
) : RecyclerView.ViewHolder(binding.root) {

    fun bindData(data: DocInfo) {
        var typeIcon = DocUtil.getTypeIcon(data.fileName)
        if (typeIcon == -1) {
            var file = File(data?.path)
            if (file.exists()) {
                binding.mIvType.load(File(data?.path))
            } else {
                binding.mIvType.load(com.cherry.lib.doc.R.drawable.all_doc_ic)
            }
        } else {
            binding.mIvType.load(typeIcon)
        }
        binding.mTvFileName.text = data?.fileName
        binding.mTvFileDes.text =
            "${data?.getFileType()} | ${data?.fileSize}\n${data?.lastModified}"

        val type = FileUtils.getFileTypeForUrl(data?.path)
        when (type) {
            FileType.PDF -> {
                binding.mCvDocCell.setCardBackgroundColor(
                    ResourcesCompat.getColor(
                        binding.mCvDocCell.resources,
                        AppColor.listItemColorPdf,
                        binding.mCvDocCell.context.theme
                    )
                )
            }

            FileType.DOC, FileType.DOCX -> {
                binding.mCvDocCell.setCardBackgroundColor(
                    ResourcesCompat.getColor(
                        binding.mCvDocCell.resources,
                        AppColor.listItemColorDoc,
                        binding.mCvDocCell.context.theme
                    )
                )
            }

            FileType.XLS, FileType.XLSX -> {
                binding.mCvDocCell.setCardBackgroundColor(
                    ResourcesCompat.getColor(
                        binding.mCvDocCell.resources,
                        AppColor.listItemColorExcel,
                        binding.mCvDocCell.context.theme
                    )
                )
            }

            FileType.PPT, FileType.PPTX -> {
                binding.mCvDocCell.setCardBackgroundColor(
                    ResourcesCompat.getColor(
                        binding.mCvDocCell.resources,
                        AppColor.listItemColorPPT,
                        binding.mCvDocCell.context.theme
                    )
                )
            }

            FileType.IMAGE -> {
                binding.mCvDocCell.setCardBackgroundColor(
                    ResourcesCompat.getColor(
                        binding.mCvDocCell.resources,
                        AppColor.listItemColorImage,
                        binding.mCvDocCell.context.theme
                    )
                )
            }
        }
        binding.root.setOnClickListener {
            listener.onItemClick(data?.path ?: "")
        }
        binding.cardview.setOnClickListener {
            listener.onItemClick(data?.path ?: "")
        }
        binding.ivSaved.setOnClickListener {
            listener.onItemClick(data?.id?:0,!data.isSaved)
        }
        if (data.isSaved){
            binding.ivSaved.setImageResource(R.drawable.ic_heart_filled)
        }else{
            binding.ivSaved.setImageResource(R.drawable.ic_heart_outline)
        }
    }

    interface IDocCellListener {
        fun onItemClick(path: String)
        fun onItemClick(id:Long,isSaved: Boolean)
    }
}