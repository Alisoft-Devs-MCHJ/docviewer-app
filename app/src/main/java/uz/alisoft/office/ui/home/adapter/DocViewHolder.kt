package uz.alisoft.office.ui.home.adapter

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import uz.alisoft.office.AppString
import uz.alisoft.office.data.models.document.DocGroupInfo
import uz.alisoft.office.databinding.RvDocCellBinding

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

class DocViewHolder(private val binding:RvDocCellBinding,
                    listener:DocCellViewHolder.IDocCellListener,
                    private val lang:String)
    : RecyclerView.ViewHolder(binding.root){
    private val cellAdapter = DocCellAdapter(listener,lang)

    fun bindData(data: DocGroupInfo?) {
        binding.mTvTypeName.text = binding.root.context.getString(data?.typeName?: AppString.images)
        cellAdapter.showDatas(data?.docList)
        binding.mRvDocCell.adapter = cellAdapter
        val layoutManager = GridLayoutManager(binding.root.context,2,GridLayoutManager.HORIZONTAL, false)
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (cellAdapter.itemCount == 1) 2 else 1
            }
        }
        binding.mRvDocCell.layoutManager = layoutManager
    }
}