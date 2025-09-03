package uz.alisoft.office.data.models.document

import androidx.annotation.Keep
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Keep
@Entity(tableName = "doc_info_entity")
data class DocInfoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    var album: String = "",
    var fileName: String = "",
    var path: String = "",
    var mimeType: String = "",
    var lastModified: String = "",
    var fileSize: String = "",
    var type: Int = 0,
    var isSaved: Boolean = false,
    @ColumnInfo(name = "created_at")
    val createdAt: Long = 0,
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = 0

)