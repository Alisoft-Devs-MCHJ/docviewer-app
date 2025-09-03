package uz.alisoft.office.data.models.document.history

import androidx.annotation.Keep
import androidx.room.Embedded
import androidx.room.Relation
import uz.alisoft.office.data.models.document.DocInfoEntity

@Keep
data class DocumentAndHistoryData(
    @Embedded val docHistoryEntity: DocHistoryEntity,
    @Relation(
        parentColumn = "document_id",
        entityColumn = "id"
    ) val docInfoEntity: DocInfoEntity
)