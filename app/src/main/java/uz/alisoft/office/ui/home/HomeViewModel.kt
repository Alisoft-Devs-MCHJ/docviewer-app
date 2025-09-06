package uz.alisoft.office.ui.home

import android.content.Context
import android.net.Uri
import android.os.Parcelable
import androidx.annotation.Keep
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cherry.lib.doc.util.FileUtils
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize
import timber.log.Timber
import uz.alisoft.office.data.database.DocInfoDao
import uz.alisoft.office.data.models.document.DocGroupInfo
import uz.alisoft.office.data.models.document.DocInfoEntity
import uz.alisoft.office.data.utils.SingleLiveEvent
import uz.alisoft.office.util.DocUtil
import java.io.File
import java.io.FileOutputStream
import java.util.Date
import java.util.concurrent.Executor
import java.util.concurrent.Executors
import javax.inject.Inject
private const val TAG = "HomeViewModel"
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val docInfoDao: DocInfoDao
) : ViewModel() {
    private val fireDatabase = FirebaseFirestore.getInstance()
    private val executor: Executor = Executors.newSingleThreadExecutor()
    val liveNewsData = MutableLiveData<List<NewsData>>()

    val liveActionContent = SingleLiveEvent<String>()

    init {
        loadAll()
    }

    fun readStorageData(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            var dataList = DocUtil.getDocumentsFileReadStorage(context)
            docInfoDao.insertAll(dataList)
        }
    }

    fun insertActionData(context: Context,fileUri:Uri){
        viewModelScope.launch (Dispatchers.IO){
            val document = DocUtil.getDocumentFileReadStorage(context,fileUri)
            val fileName = copyUriToInternalStorage(context,fileUri,document.fileName)
            docInfoDao.insertAction(document)
            liveActionContent.postValue(fileName?:"")
        }
    }
   private fun copyUriToInternalStorage(context: Context, uri: Uri, fileName: String): String? {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.cacheDir, fileName)
        val outputStream = FileOutputStream(file)

        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        return fileName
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

    fun loadAll() {
        fireDatabase.collection("news")
            .orderBy("created_at", Query.Direction.DESCENDING)
            .limit(3)
            .get()
            .addOnCompleteListener(executor) {
                if (it.isSuccessful) {
                    val list = mutableListOf<NewsData>()
                    it.result.forEach { d ->
                        list.add(NewsData(
                            id = d.id,
                            name = d.getString("name")?:"",
                            description = d.getString("description")?:"",
                            url = d.getString("banner_url") ?: "",
                            createdAt = d.getTimestamp("created_at")?.toDate()?:Date()))
                    }
                    liveNewsData.postValue(list)
                } else {
                    Timber.d("$TAG error ${it.exception}")
                }
            }
    }
}

@Keep
@Parcelize
data class NewsData(
    val id:String="",
    val name:String="",
    val description:String="",
    val url:String="",
    val createdAt:Date
):Parcelable