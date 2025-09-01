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

    suspend fun insertAll(model: List<DocInfoEntity>){
        model.forEach {
            getDocInfo(it.path,it.fileName,it.mimeType).ifEmpty {
                insert(it)
            }
        }
    }
    @Query("SELECT * FROM doc_info_entity d WHERE d.path =:path and d.fileName=:name and d.mimeType=:mimeType")
    suspend fun getDocInfo(path:String,name:String,mimeType:String):List<DocInfoEntity>

    @Query("SELECT DISTINCT d.type FROM doc_info_entity d")
    fun getAllTypesFlow(): Flow<List<Int>>

    @Query("SELECT d.id as id, d.album as album ,d.fileName as fileName ,d.path as path ,d.mimeType as mimeType ,d.lastModified as lastModified,d.fileSize as fileSize,d.isSaved as isSaved FROM doc_info_entity d WHERE d.type = :type")
    fun getList(type: Int): Flow<List<DocInfo>>

    @Query("UPDATE doc_info_entity SET  isSaved=:isSaved WHERE id=:id")
    fun isSavedTypeChange(isSaved:Boolean,id:Long)

    @Query("SELECT d.id as id, d.album as album ,d.fileName as fileName ,d.path as path ,d.mimeType as mimeType ,d.lastModified as lastModified,d.fileSize as fileSize,d.isSaved as isSaved FROM doc_info_entity d WHERE d.isSaved = :isSaved")
    fun getSavedList(isSaved:Boolean = true): Flow<List<DocInfo>>
}