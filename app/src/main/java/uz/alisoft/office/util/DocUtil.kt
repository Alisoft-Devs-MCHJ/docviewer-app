package uz.alisoft.office.util

import android.content.Context
import android.provider.MediaStore
import android.util.Log
import android.webkit.MimeTypeMap
import com.cherry.lib.doc.R
import com.cherry.lib.doc.bean.FileType
import com.cherry.lib.doc.util.FileUtils
import uz.alisoft.office.data.models.document.DocGroupInfo
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.data.models.document.DocInfoEntity
import java.math.BigDecimal
import java.text.SimpleDateFormat
import java.util.Date

/*
 * -----------------------------------------------------------------
 * Copyright (C) 2018-2028, by Victor, All rights reserved.
 * -----------------------------------------------------------------
 * File: DocUtil
 * Author: Victor
 * Date: 2023/10/26 10:16
 * Description: 
 * -----------------------------------------------------------------
 */

object DocUtil {

    private val TAG = "DocUtil"

    fun getDocumentFileReadStorage(context: Context): List<DocInfoEntity> {
        val pdf = MimeTypeMap.getSingleton().getMimeTypeFromExtension("pdf")
        val doc = MimeTypeMap.getSingleton().getMimeTypeFromExtension("doc")
        val docx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("docx")
        val xls = MimeTypeMap.getSingleton().getMimeTypeFromExtension("xls")
        val xlsx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("xlsx")
        val ppt = MimeTypeMap.getSingleton().getMimeTypeFromExtension("ppt")
        val pptx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("pptx")
        val txt = MimeTypeMap.getSingleton().getMimeTypeFromExtension("txt")
        val png = MimeTypeMap.getSingleton().getMimeTypeFromExtension("png")
        val jpg = MimeTypeMap.getSingleton().getMimeTypeFromExtension("jpg")
        val jpeg = MimeTypeMap.getSingleton().getMimeTypeFromExtension("jpeg")
        //Table
        val table = MediaStore.Files.getContentUri(MediaStore.VOLUME_EXTERNAL)
        //Column
        val column = arrayOf(
            MediaStore.Files.FileColumns.DATA,
            MediaStore.Files.FileColumns.SIZE,
            MediaStore.Files.FileColumns.MIME_TYPE,
            MediaStore.Files.FileColumns.DATE_MODIFIED,
            MediaStore.Files.FileColumns.DISPLAY_NAME,
            MediaStore.Files.FileColumns.ALBUM
        )
        //Where
        val selection =
            (MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?")
        //args
        val selectionArgs = arrayOf(pdf, doc, docx, xls, xlsx, ppt, pptx, txt, png, jpg, jpeg)
        val fileCursor =
            context.contentResolver.query(table, column, selection, selectionArgs, null)

        val displayNameKey =
            fileCursor!!.getColumnIndexOrThrow(MediaStore.MediaColumns.DISPLAY_NAME)
        val dataKey = fileCursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DATA)
        val sizeKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE)
        val typeKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.MIME_TYPE)
        val lastModifiedKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATE_MODIFIED)
        val albumKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.ALBUM)
        val docList = mutableListOf<DocInfoEntity>()
        while (fileCursor.moveToNext()) {
            val fileName = fileCursor.getString(displayNameKey)
            val path = fileCursor.getString(dataKey)
            val mimeType = fileCursor.getString(typeKey)
            val album = fileCursor.getString(albumKey)
            val lastModified = fileCursor.getLong(lastModifiedKey)
            val fileSize = fileCursor.getLong(sizeKey)
            Log.v(TAG, "fileName = $fileName")
            Log.v(TAG, "path = $path")
            Log.v(TAG, "mimeType = $mimeType")
            Log.v(TAG, "fileSize = ${getFormatSize(fileSize.toDouble())}")
            Log.v(TAG, "lastModified = ${stampToDate(lastModified * 1000)}")

            var item = DocInfoEntity()
            item.album = album?:""
            item.fileName = fileName
            item.path = path
            item.mimeType = mimeType
            item.lastModified = stampToDate(lastModified * 1000) ?: ""
            item.fileSize = getFormatSize(fileSize.toDouble()) ?: ""
            var fileType = FileUtils.getFileTypeForUrl(path)
            item.type = fileType
            docList.add(item)
        }
        return docList
    }

    fun getDocFile(context: Context): ArrayList<DocGroupInfo> {
        val pdf = MimeTypeMap.getSingleton().getMimeTypeFromExtension("pdf")
        val doc = MimeTypeMap.getSingleton().getMimeTypeFromExtension("doc")
        val docx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("docx")
        val xls = MimeTypeMap.getSingleton().getMimeTypeFromExtension("xls")
        val xlsx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("xlsx")
        val ppt = MimeTypeMap.getSingleton().getMimeTypeFromExtension("ppt")
        val pptx = MimeTypeMap.getSingleton().getMimeTypeFromExtension("pptx")
        val txt = MimeTypeMap.getSingleton().getMimeTypeFromExtension("txt")
        val png = MimeTypeMap.getSingleton().getMimeTypeFromExtension("png")
        val jpg = MimeTypeMap.getSingleton().getMimeTypeFromExtension("jpg")
        val jpeg = MimeTypeMap.getSingleton().getMimeTypeFromExtension("jpeg")
        //Table
        val table = MediaStore.Files.getContentUri(MediaStore.VOLUME_EXTERNAL)
        //Column
        val column = arrayOf(
            MediaStore.Files.FileColumns.DATA,
            MediaStore.Files.FileColumns.SIZE,
            MediaStore.Files.FileColumns.MIME_TYPE,
            MediaStore.Files.FileColumns.DATE_MODIFIED,
            MediaStore.Files.FileColumns.DISPLAY_NAME,
            MediaStore.Files.FileColumns.ALBUM
        )
        //Where
        val selection =
            (MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?" + " OR " + MediaStore.Files.FileColumns.MIME_TYPE + "=?")
        //args
        val selectionArgs = arrayOf(pdf, doc, docx, xls, xlsx, ppt, pptx, txt, png, jpg, jpeg)
        val fileCursor =
            context.contentResolver.query(table, column, selection, selectionArgs, null)

        val displayNameKey =
            fileCursor!!.getColumnIndexOrThrow(MediaStore.MediaColumns.DISPLAY_NAME)
        val dataKey = fileCursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DATA)
        val sizeKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE)
        val typeKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.MIME_TYPE)
        val lastModifiedKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATE_MODIFIED)
        val albumKey = fileCursor.getColumnIndexOrThrow(MediaStore.Video.Media.ALBUM)

        val docGroupList = ArrayList<DocGroupInfo>()
        val docList = ArrayList<DocInfo>()
        val excelList = ArrayList<DocInfo>()
        val pptList = ArrayList<DocInfo>()
        val pdfList = ArrayList<DocInfo>()
        val txtList = ArrayList<DocInfo>()
        val imageList = ArrayList<DocInfo>()

        while (fileCursor.moveToNext()) {
            val fileName = fileCursor.getString(displayNameKey)
            val path = fileCursor.getString(dataKey)
            val mimeType = fileCursor.getString(typeKey)
            val album = fileCursor.getString(albumKey)
            val lastModified = fileCursor.getLong(lastModifiedKey)
            val fileSize = fileCursor.getLong(sizeKey)
            Log.v(TAG, "fileName = $fileName")
            Log.v(TAG, "path = $path")
            Log.v(TAG, "mimeType = $mimeType")
            Log.v(TAG, "fileSize = ${getFormatSize(fileSize.toDouble())}")
            Log.v(TAG, "lastModified = ${stampToDate(lastModified * 1000)}")

            var item = DocInfo()
            item.album = album
            item.fileName = fileName
            item.path = path
            item.mimeType = mimeType
            item.lastModified = stampToDate(lastModified * 1000)?:""
            item.fileSize = getFormatSize(fileSize.toDouble())

            var fileType = FileUtils.getFileTypeForUrl(path)
            if (fileType == FileType.DOC || fileType == FileType.DOCX) {
                docList.add(item)
            }
            if (fileType == FileType.XLS || fileType == FileType.XLSX) {
                excelList.add(item)
            }
            if (fileType == FileType.PPT || fileType == FileType.PPTX) {
                pptList.add(item)
            }
            if (fileType == FileType.PDF) {
                pdfList.add(item)
            }
            if (fileType == FileType.TXT) {
                txtList.add(item)
            }
            if (fileType == FileType.IMAGE) {
                imageList.add(item)
            }
        }
        if (docList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("DOC & DOCX", docList))
        }
        if (excelList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("XLS & XLSX", excelList))
        }
        if (pptList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("PPT & PPTX", pptList))
        }
        if (pdfList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("PDF", pdfList))
        }
        if (txtList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("TXT", txtList))
        }
        if (imageList.isNotEmpty()) {
            docGroupList.add(DocGroupInfo("IMAGE", imageList))
        }
        return docGroupList
    }

    fun getTypeIcon(fileName:String): Int {
         if (fileName?.lowercase()?.endsWith("pdf") == true) {
             return R.drawable.pdf_ic
         }
         if (fileName?.lowercase()?.endsWith("doc") == true) {
             return R.drawable.word
         }
         if (fileName?.lowercase()?.endsWith("docx") == true) {
             return R.drawable.word_ic
         }
         if (fileName?.lowercase()?.endsWith("xls") == true) {
             return R.drawable.excel_ic
         }
         if (fileName?.lowercase()?.endsWith("xlsx") == true) {
             return R.drawable.excel
         }
         if (fileName?.lowercase()?.endsWith("ppt") == true) {
             return R.drawable.ppt_ic
         }
         if (fileName?.lowercase()?.endsWith("pptx") == true) {
             return R.drawable.ppt_ic
         }
         if (fileName?.lowercase()?.endsWith("txt") == true) {
             return R.drawable.txt
         }
        return -1
    }
    /*
     * Convert timestamp to time
     */
    fun stampToDate(s: Long): String? {
        var res: String? = null
        try {
            val simpleDateFormat = SimpleDateFormat("dd MMM yyyy HH:mm")
            val date = Date(s)
            res = simpleDateFormat.format(date)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return res
    }

    fun getFormatSize(size: Double): String {
        val kiloByte = size / 1024
        if (kiloByte < 1) {
            return "${size} B"
//            return "0KB"
        }
        val megaByte = kiloByte / 1024
        if (megaByte < 1) {
            val result1 = BigDecimal(java.lang.Double.toString(kiloByte))
            return result1.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() + " KB"
        }
        val gigaByte = megaByte / 1024
        if (gigaByte < 1) {
            val result2 = BigDecimal(java.lang.Double.toString(megaByte))
            return result2.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() + " MB"
        }
        val teraBytes = gigaByte / 1024
        if (teraBytes < 1) {
            val result3 = BigDecimal(java.lang.Double.toString(gigaByte))
            return result3.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() + " GB"
        }
        val result4 = BigDecimal(teraBytes)
        return (result4.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() + " TB")
    }

    fun typeFromString(fileType:Int):String{
        if (fileType == FileType.DOC || fileType == FileType.DOCX) {
           return  "Xujjatlar (doc & docx)"
        }
        if (fileType == FileType.XLS || fileType == FileType.XLSX) {
            return "Jadvallar (xls & xlsx)"
        }
        if (fileType == FileType.PPT || fileType == FileType.PPTX) {
            return "Taqdimotlar (ppt & pptx)"
        }
        if (fileType == FileType.PDF) {
            return "Kitoblar (pdf)"
        }
        if (fileType == FileType.TXT) {
            return "Matn fayllari (txt)"
        }
        if (fileType == FileType.IMAGE) {
            return "Rasmlar"
        }
        return "Aniqlamnagan tur"
    }
}