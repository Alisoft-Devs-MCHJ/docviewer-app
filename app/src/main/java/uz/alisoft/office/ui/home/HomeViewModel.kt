package uz.alisoft.office.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import uz.alisoft.office.data.database.DocInfoDao
import uz.alisoft.office.data.models.document.DocGroupInfo
import uz.alisoft.office.util.DocUtil
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val docInfoDao: DocInfoDao
) : ViewModel() {

    fun readStorageData(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            var dataList = DocUtil.getDocumentFileReadStorage(context)
            docInfoDao.insertAll(dataList)
        }
    }

    fun getGroupedDocsFlow(): Flow<List<DocGroupInfo>> =
        docInfoDao.getAllTypesFlow().flatMapLatest { types ->
            combine(types.map { type ->
                docInfoDao.getList(type).map { docs ->
                    DocGroupInfo(
                        typeName = DocUtil.typeFromString(type),
                        docList = ArrayList(docs))
                }
            }) { it.toList() }
        }

    fun isSaved(id:Long,isSaved:Boolean){
        viewModelScope.launch(Dispatchers.IO){
            docInfoDao.isSavedTypeChange(isSaved,id)
        }
    }
}