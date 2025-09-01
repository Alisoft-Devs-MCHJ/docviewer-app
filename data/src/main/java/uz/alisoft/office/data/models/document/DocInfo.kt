package uz.alisoft.office.data.models.document

import androidx.annotation.Keep

/*
 * -----------------------------------------------------------------
 * Copyright (C) 2018-2028, by Victor, All rights reserved.
 * -----------------------------------------------------------------
 * File: DocInfo
 * Author: Victor
 * Date: 2023/10/26 10:30
 * Description: 
 * -----------------------------------------------------------------
 */
@Keep
class DocInfo {
    var id:Long=0
    var album: String=""
    var fileName: String=""
    var path: String=""
    var mimeType: String=""
    var lastModified: String=""
    var fileSize: String=""
    var isSaved:Boolean=false

    fun getFileType(): String? {
        try {
            var type = path ?: ""
            return type.substring(type.lastIndexOf(".")).split(".")[1].uppercase()
        } catch (e: Exception) {
            return mimeType
        }

    }
}