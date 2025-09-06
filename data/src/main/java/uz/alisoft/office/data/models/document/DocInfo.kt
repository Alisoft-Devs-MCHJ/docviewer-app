package uz.alisoft.office.data.models.document

import androidx.annotation.Keep

/*
 * -----------------------------------------------------------------
 * Copyright (C) 2018-2028, by Victor, All rights reserved.
 * -----------------------------------------------------------------
 * File: DocInfo
 * Author: Muhammadjon Safarov
 * Date: 2023/10/26 10:30
 * Description: 
 * -----------------------------------------------------------------
 */
@Keep
class DocInfo {
    var id: Long = 0
    var album: String = ""
    var fileName: String = ""
    var path: String = ""
    var mimeType: String = ""
    var fileSize: String = ""
    var isSaved: Boolean = false
    var type: Int = 0
    var packageId: String = ""
    var updatedAt: Long = 0
    var createdAt: Long = 0

    fun getFileType(): String? {
        try {
            var type = path ?: ""
            return type.substring(type.lastIndexOf(".")).split(".")[1].lowercase()
        } catch (e: Exception) {
            return mimeType
        }

    }
}