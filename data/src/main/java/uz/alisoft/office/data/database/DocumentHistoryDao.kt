package uz.alisoft.office.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import uz.alisoft.office.data.models.document.history.DocHistoryEntity
import uz.alisoft.office.data.models.document.history.DocumentAndHistoryData

@Dao
interface DocumentHistoryDao {

    @Insert
    suspend fun insert(it:DocHistoryEntity)

    @Query("SELECT * FROM doc_history_entity")
    fun getList():Flow<List<DocumentAndHistoryData>>
}