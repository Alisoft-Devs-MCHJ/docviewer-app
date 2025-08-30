/*
 * 文件名称:          ResKit.java
 *
 * 编译器:            android2.2
 * 时间:              下午9:03:08
 */
package com.cherry.lib.doc.office.res

import com.blankj.utilcode.util.Utils
import com.cherry.lib.doc.R
import uz.alisoft.office.AppString

/**
 *
 *
 *
 *
 * Read版本:        Read V1.0
 *
 *
 * 作者:            ljj8494
 *
 *
 * 日期:            2012-9-20
 *
 *
 * 负责人:          ljj8494
 *
 *
 * 负责小组:
 *
 *
 *
 *
 */
class ResKit {
    /**
     *
     */
    fun hasResName(resName: String?): Boolean {
        return res.containsKey(resName)
    }

    /**
     * @param resName
     * @return
     */
    fun getLocalString(resName: String?): String? {
        return res.get(resName)
    }

    //
    private val res: MutableMap<String?, String?>

    /**
     *
     */
    init {
        val resources = Utils.getApp().getResources()
        res = HashMap<String?, String?>()
        res.put("BUTTON_OK", resources.getString(AppString.sys_button_ok))
        res.put("BUTTON_CANCEL", resources.getString(AppString.sys_button_cancel))
        res.put("DIALOG_ENCODING_TITLE", resources.getString(AppString.text_encoding))
        res.put("DIALOG_LOADING", resources.getString(AppString.sys_progress_message_loading))
        res.put(
            "DIALOG_INSUFFICIENT_MEMORY",
            resources.getString(AppString.dialog_insufficient_memory)
        )
        res.put("DIALOG_SYSTEM_CRASH", resources.getString(AppString.dialog_system_crash))
        res.put("DIALOG_FORMAT_ERROR", resources.getString(AppString.bad_file))
        res.put("DIALOG_OLD_DOCUMENT", resources.getString(AppString.dialog_old_document))
        res.put("DIALOG_PARSE_ERROR", resources.getString(AppString.dialog_parse_error))
        res.put("DIALOG_RTF_FILE", resources.getString(AppString.dialog_rtf_file))
        res.put("DIALOG_PDF_SEARCHING", resources.getString(AppString.searching))
        res.put("DIALOG_FIND_NOT_FOUND", resources.getString(AppString.dialog_find_not_found))
        res.put("DIALOG_FIND_TO_BEGIN", resources.getString(AppString.dialog_find_to_begin))
        res.put("DIALOG_FIND_TO_END", resources.getString(AppString.dialog_find_to_begin))
        res.put("DIALOG_ENTER_PASSWORD", resources.getString(AppString.dialog_enter_password))
        res.put(
            "DIALOG_CANNOT_ENCRYPTED_FILE",
            resources.getString(AppString.dialog_cannot_encrypted_file)
        )
        res.put(
            "DIALOG_PASSWORD_INCORRECT",
            resources.getString(AppString.dialog_password_incorrect)
        )
        res.put("EXIT_SLIDESHOW", resources.getString(AppString.exit_slideshow))
        res.put("SD_CARD_ERROR", resources.getString(AppString.sd_card_error))
        res.put("SD_CARD_WRITEDENIED", resources.getString(AppString.sd_card_writedenied))
        res.put("SD_CARD_NOSPACELEFT", resources.getString(AppString.sd_card_nospaceleft))
    }

    companion object {
        //
        private val kit = ResKit()

        /**
         *
         */
        @JvmStatic
        fun instance(): ResKit {
            return kit
        }
    }
}
