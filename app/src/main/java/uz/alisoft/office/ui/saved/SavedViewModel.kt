package uz.alisoft.office.ui.saved

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import uz.alisoft.office.data.database.DocInfoDao
import javax.inject.Inject
@HiltViewModel
class SavedViewModel @Inject constructor(
    private val docInfoDao: DocInfoDao
) : ViewModel() {

    fun getList() =
        docInfoDao.getSavedList()


    fun isSaved(id:Long,isSaved:Boolean){
        viewModelScope.launch(Dispatchers.IO){
            docInfoDao.isSavedTypeChange(isSaved,id)
        }
    }

}