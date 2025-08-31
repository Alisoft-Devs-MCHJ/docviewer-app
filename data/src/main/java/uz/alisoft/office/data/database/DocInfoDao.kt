package uz.alisoft.office.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import uz.alisoft.office.data.models.document.DocInfoEntity

@Dao
interface DocInfoDao {

    @Insert
    fun insert(model: DocInfoEntity)

    @Query("SELECT * FROM doc_info_entity")
    fun getList(): List<DocInfoEntity>
}