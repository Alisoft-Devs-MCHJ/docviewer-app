package uz.alisoft.office.data.models.document.history

import androidx.annotation.Keep
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Keep
@Entity(tableName = "doc_history_entity")
data class DocHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long=0,
    @ColumnInfo(name = "document_id")
    val documentId:Long = 0,
    @ColumnInfo(name = "created_at")
    val createdAt:Long=0,
    @ColumnInfo(name = "updated_at")
    val updatedAt:Long=0
)
