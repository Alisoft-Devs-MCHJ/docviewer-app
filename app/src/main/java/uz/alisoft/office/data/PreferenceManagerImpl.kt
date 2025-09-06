package uz.alisoft.office.data

import android.content.SharedPreferences
import uz.alisoft.office.data.enum.ThemeTypes
import uz.alisoft.office.data.pref.StringPreference
/* app data */
private const val KEY_LANGUAGE = "KEY_LANGUAGE"

class PreferenceManagerImpl(sharedPreference: SharedPreferences) : IPreference {
    override var themeType: String by StringPreference(sharedPreference,"theme_type", ThemeTypes.SYSTEM.name)
    override var language: String by StringPreference(sharedPreference, KEY_LANGUAGE,"en")

}