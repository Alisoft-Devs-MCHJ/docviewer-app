package uz.alisoft.office.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import androidx.savedstate.SavedState
import com.cherry.lib.doc.DocViewerActivity
import com.cherry.lib.doc.bean.DocSourceType
import com.cherry.lib.doc.util.FileUtils
import com.cherry.lib.doc.util.setStatusBarColor
import com.cherry.permissions.lib.EasyPermissions
import com.cherry.permissions.lib.EasyPermissions.hasPermissions
import com.cherry.permissions.lib.annotations.AfterPermissionGranted
import com.cherry.permissions.lib.dialogs.SettingsDialog
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.yatik.qrscanner.ui.QrCodeActivity
import com.yatik.qrscanner.ui.SettingsActivity
import com.yatik.qrscanner.utils.Utilities
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import timber.log.Timber
import uz.alisoft.office.AppColor
import uz.alisoft.office.AppString
import uz.alisoft.office.R
import uz.alisoft.office.data.PreferenceManagerImpl
import uz.alisoft.office.databinding.ActivityMainHBinding
import uz.alisoft.office.ui.home.HomeViewModel
import uz.alisoft.office.ui.settings.ILanguageListener
import uz.alisoft.office.util.BasicSet
import uz.alisoft.office.util.LocaleHelper
import uz.alisoft.office.util.WordUtils
import java.io.File
import java.io.FileOutputStream
import java.util.Locale
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : AppCompatActivity(), EasyPermissions.PermissionCallbacks,ILanguageListener {

    private lateinit var binding: ActivityMainHBinding

    private val viewModel: HomeViewModel by viewModels()

    companion object {
        const val REQUEST_CODE_STORAGE_PERMISSION = 124
        const val REQUEST_CODE_STORAGE_PERMISSION11 = 125
        const val REQUEST_CODE_SELECT_DOCUMENT = 0x100
        const val TAG = "MainActivity"
    }

    override fun attachBaseContext(base: Context) {
        val sharedPreferences = androidx.preference.PreferenceManager.getDefaultSharedPreferences(base)
        val preferences = PreferenceManagerImpl(sharedPreferences)
        val localeHelper = LocaleHelper(preferences)    
        super.attachBaseContext(localeHelper.setCurrentLocale(base))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainHBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setStatusBarColor(AppColor.white, AppColor.black, false)
        Utilities().setSystemBars(window, this)
        val navView: BottomNavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        /* val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_home,
                R.id.navigation_projects,
                R.id.navigation_history,
                R.id.navigation_settings
            )
        )*/
        //setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
        binding.cardScan.setOnClickListener {
            Intent(this@MainActivity, QrCodeActivity::class.java).apply {
                startActivity(this)
            }
        }
        receiverData()
        viewModel.liveActionContent.observe(this){
            val file = File(cacheDir, it)
            openDoc(file.absolutePath,DocSourceType.PATH)
        }
    }

    private fun receiverData() {
        val intent = intent
        val action = intent.action
        val type = intent.type
        if (Intent.ACTION_VIEW == action && type != null && hasRwPermission()) {
            val fileUri = intent.data
            if (fileUri != null) {
                when (fileUri.scheme) {
                    "content" -> {
                        viewModel.insertActionData(this,fileUri)
                    }
                    "file" -> {
                        // Timber.d("TAG_LOG  file File Uri ${fileUri} \n type ${type} action \n ${action}")
                        // file:// turidagi URI – to‘g‘ridan-to‘g‘ri fayl sifatida o‘qish mumkin
                        openDoc(fileUri.path!!,DocSourceType.PATH)
                    }
                    else -> {}
                }
            } else {
                Toast.makeText(this, "Fayl topilmadi", Toast.LENGTH_SHORT).show()
            }
        } else {
           requestStoragePermission()
        }
    }

    fun copyUriToInternalStorage(context: Context, uri: Uri, fileName: String): File? {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.cacheDir, fileName)
        val outputStream = FileOutputStream(file)

        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }

        return file
    }

    fun openDoc(path: String,docSourceType: Int,type: Int? = null) {
        DocViewerActivity.launchDocViewer(this,docSourceType,path,type)
    }

    fun word2Html(sourceFilePath: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val htmlFilePath = cacheDir.absolutePath + "/html"
            val htmlFileName = "word_pdf"

            var bs = BasicSet(this@MainActivity,sourceFilePath,htmlFilePath, htmlFileName)
            bs.picturePath = htmlFilePath

            WordUtils.getInstance(bs).word2html()
            CoroutineScope(Dispatchers.Main).launch {

            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_STORAGE_PERMISSION11) {
            if (hasRwPermission()) {
                requestStoragePermission()
            }
        } else if (requestCode == REQUEST_CODE_SELECT_DOCUMENT && resultCode == RESULT_OK) {
            val documentUri = data?.data
            Log.d(TAG, "documentUri = $documentUri")
            documentUri?.let {
                openDoc(it.toString(), DocSourceType.URI, null)
            }

        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        EasyPermissions.onRequestPermissionsResult(requestCode, permissions, grantResults, this)
    }

    // ============================================================================================
    //  Implementation Permission Callbacks
    // ============================================================================================

    override fun onPermissionsGranted(requestCode: Int, perms: List<String>) {
    }

    override fun onPermissionsDenied(requestCode: Int, perms: List<String>) {
        // (Optional) Check whether the user denied any permissions and checked "NEVER ASK AGAIN."
        // This will display a dialog directing them to enable the permission in app settings.
        if (EasyPermissions.somePermissionPermanentlyDenied(this, perms)) {

            val settingsDialogBuilder = SettingsDialog.Builder(this)

            when(requestCode) {
                REQUEST_CODE_STORAGE_PERMISSION -> {
                    settingsDialogBuilder.title = getString(
                        com.cherry.permissions.lib.R.string.title_settings_dialog,
                        "Storage Permission")
                    settingsDialogBuilder.rationale = getString(
                        com.cherry.permissions.lib.R.string.rationale_ask_again,
                        "Storage Permission")
                }
            }
            settingsDialogBuilder.build().show()
        }
    }
    private fun hasRwPermission(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val isExternalStorageManager = Environment.isExternalStorageManager()
            return isExternalStorageManager
        }
        val read = hasPermissions(this, Manifest.permission.READ_EXTERNAL_STORAGE)
        val write = hasPermissions(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)

        return read && write
    }

    @AfterPermissionGranted(REQUEST_CODE_STORAGE_PERMISSION)
    private fun requestStoragePermission() {
        if (hasRwPermission()) {
            viewModel.readStorageData(this)
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                get11Permission()
                return
            }
            EasyPermissions.requestPermissions(
                this,
                "This app needs access to your storage to load local doc",
                REQUEST_CODE_STORAGE_PERMISSION,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
        }
    }

    fun get11Permission() {
        try {
            val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
            intent.addCategory("android.intent.category.DEFAULT")
            intent.data = Uri.parse(java.lang.String.format("package:%s", packageName))
            startActivityForResult(intent, REQUEST_CODE_STORAGE_PERMISSION11)
        } catch (e: Exception) {
            val intent = Intent()
            intent.action = Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION
            startActivityForResult(intent, REQUEST_CODE_STORAGE_PERMISSION11)
        }
    }
    override fun onSelectLang(lang: String) {
        val config = resources.configuration
        val locale = Locale(lang)
        Locale.setDefault(locale)
        config.setLocale(locale)
        val menu = binding.navView.menu
        menu.findItem(R.id.navigation_home).title = getString(AppString.menu_home)
        menu.findItem(R.id.navigation_projects).title = getString(AppString.menu_favorite)
        menu.findItem(R.id.navigation_history).title = getString(AppString.menu_history)
        menu.findItem(R.id.navigation_settings).title = getString(AppString.menu_settings)
    }
}