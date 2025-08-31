package uz.alisoft.office.data.models.document

import androidx.annotation.Keep
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Keep
@Entity(tableName = "doc_info_entity")
data class DocInfoEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long=0,
    val album: String? = null,
    val fileName: String? = null,
    val path: String? = null,
    val mimeType: String? = null,
    val lastModified: String? = null,
    val fileSize: String? = null,
    val type:String?=null,

    @ColumnInfo(name = "created_at")
    val createdAt:Long=0,

    @ColumnInfo(name = "updated_at")
    val updatedAt:Long=0

)