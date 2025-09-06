package uz.alisoft.office.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import uz.alisoft.office.data.models.document.DocInfo
import uz.alisoft.office.data.models.document.DocInfoEntity

@Dao
interface DocInfoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(model: DocInfoEntity)

    @Query("UPDATE doc_info_entity SET updated_at=:date WHERE id=:Id")
    suspend fun update(date: Long, Id: Long)

    suspend fun insertAction(it: DocInfoEntity){
        if (getDocInfo(it.path, it.fileName, it.mimeType).isNotEmpty()) {
            update(it.updatedAt, it.id)
        } else {
            insert(it)
        }
    }

    suspend fun insertAll(model: List<DocInfoEntity>) {
        model.forEach {
            getDocInfo(it.path, it.fileName, it.mimeType).ifEmpty {
                insert(it)
            }
        }
    }

    @Query("SELECT * FROM doc_info_entity d WHERE d.path =:path and d.file_name=:name and d.mime_type=:mimeType")
    suspend fun getDocInfo(path: String, name: String, mimeType: String): List<DocInfoEntity>

    @Query("SELECT d.type FROM doc_info_entity d GROUP BY d.type ORDER BY MAX(d.updated_at) DESC")
    fun getAllTypesFlow(): Flow<List<Int>>

    @Query("SELECT d.id as id, d.album as album ,d.file_name as fileName ,d.path as path ,d.mime_type as mimeType ,d.created_at as createdAt, d.updated_at as updatedAt,d.storage_type as type, d.package_name as packageId, d.file_size as fileSize,d.is_saved as isSaved FROM doc_info_entity d WHERE d.type = :type ORDER BY d.updated_at DESC limit(30)")
    fun getList(type: Int): Flow<List<DocInfo>>

    @Query("UPDATE doc_info_entity SET  is_saved=:isSaved WHERE id=:id")
    fun isSavedTypeChange(isSaved: Boolean, id: Long)

    @Query("SELECT d.id as id, d.album as album ,d.file_name as fileName ,d.path as path ,d.mime_type as mimeType ,d.storage_type as type,  d.package_name as packageId, d.created_at as createdAt, d.updated_at as updatedAt, d.file_size as fileSize, d.is_saved as isSaved FROM doc_info_entity d WHERE d.is_saved = :isSaved")
    fun getSavedList(isSaved: Boolean = true): Flow<List<DocInfo>>
}