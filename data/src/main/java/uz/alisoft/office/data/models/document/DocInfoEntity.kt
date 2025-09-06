package uz.alisoft.office.data.models.document

import androidx.annotation.Keep
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Keep
@Entity(tableName = "doc_info_entity")
data class DocInfoEntity(
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "album")
    var album: String = "",
    @ColumnInfo(name = "file_name")
    var fileName: String = "",
    @ColumnInfo(name = "path")
    var path: String = "",
    @ColumnInfo(name = "mime_type")
    var mimeType: String = "",
    @ColumnInfo(name = "file_size")
    var fileSize: String = "",
    @ColumnInfo(name = "type")
    var type: Int = 0,
    @ColumnInfo(name = "storage_type")
    var storageType: Int = 0,
    @ColumnInfo(name = "package_name")
    var packageName: String= "",
    @ColumnInfo(name = "is_saved")
    var isSaved: Boolean = false,
    @ColumnInfo(name = "created_at")
    var createdAt: Long = 0,
    @ColumnInfo(name = "updated_at")
    var updatedAt: Long = 0

)