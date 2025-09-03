package uz.alisoft.office.ui.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import uz.alisoft.office.data.database.DocumentHistoryDao
import javax.inject.Inject

@HiltViewModel
class HomeHistoryViewModel @Inject constructor(
    private val docHistoryDao: DocumentHistoryDao
) : ViewModel() {

    fun getList() = docHistoryDao.getList()
}