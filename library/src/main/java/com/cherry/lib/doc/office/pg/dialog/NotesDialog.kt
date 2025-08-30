/*
 * 文件名称:           NotesDialog.java
 *  
 * 编译器:             android2.2
 * 时间:               上午11:21:10
 */
package com.cherry.lib.doc.office.pg.dialog

import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import com.cherry.lib.doc.R
import com.cherry.lib.doc.office.system.IControl
import com.cherry.lib.doc.office.system.IDialogAction
import com.cherry.lib.doc.office.system.beans.ADialog
import uz.alisoft.office.AppString
import java.util.Vector

/**
 * ppt show notes dialog
 *
 *
 *
 *
 * Read版本:       Read V1.0
 *
 *
 * 作者:           jhy1790
 *
 *
 * 日期:           2012-3-16
 *
 *
 * 负责人:         jhy1790
 *
 *
 * 负责小组:
 *
 *
 *
 *
 */
class NotesDialog(
    control: IControl?,
    context: Context?,
    action: IDialogAction?,
    model: Vector<Any?>?,
    dialogID: Int
) : ADialog(control, context, action, model, dialogID, AppString.pg_toolsbar_note) {
    /**
     *
     */
    fun init(context: Context?) {
        notes = EditText(context)
        notes!!.setBackgroundColor(Color.WHITE)
        notes!!.setTextSize(18f)
        notes!!.setPadding(5, 2, 5, 2)
        notes!!.setGravity(Gravity.TOP)
        if (model != null) {
            dialogFrame.post(object : Runnable {
                /**
                 *
                 *
                 */
                override fun run() {
                    notes!!.setText(model.get(0) as String?)
                }
            })
        }
        scrollView = ScrollView(context)
        scrollView!!.setFillViewport(true)
        scrollView!!.setHorizontalFadingEdgeEnabled(false)
        scrollView!!.setFadingEdgeLength(0)
        scrollView!!.addView(notes)
        dialogFrame.addView(scrollView)


        // ok
        ok = Button(context)
        ok.setText(AppString.sys_button_ok)
        ok.setOnClickListener(this)
        dialogFrame.addView(ok)
    }

    /**
     *
     *
     */
    override fun doLayout() {
        var mWidth = getContext().getResources().getDisplayMetrics().widthPixels
        var mHeight = getContext().getResources().getDisplayMetrics().heightPixels
        // 需要减去标题栏的高度
        mHeight -= getWindow()!!.getDecorView().getHeight() - dialogFrame.getHeight()
        mWidth -= GAP * 10
        mHeight -= GAP * 10
        val params = LinearLayout.LayoutParams(mWidth - GAP * 2, mHeight - ok.getHeight())
        params.leftMargin = GAP
        params.rightMargin = GAP
        params.bottomMargin = GAP
        scrollView!!.setLayoutParams(params)
    }

    /**
     *
     *
     */
    override fun onConfigurationChanged(newConfig: Configuration?) {
        doLayout()
    }

    /**
     *
     *
     */
    override fun onClick(v: View?) {
        dismiss()
    }

    /**
     *
     *
     */
    override fun dispose() {
        super.dispose()
        scrollView = null
        notes = null
    }

    //
    private var scrollView: ScrollView? = null

    //
    private var notes: EditText? = null

    /**
     *
     */
    init {
        init(context)
    }
}
