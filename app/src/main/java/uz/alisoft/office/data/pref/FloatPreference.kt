package uz.alisoft.office.data.pref

import android.content.SharedPreferences
import androidx.core.content.edit
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class FloatPreference(
    private val preferences: SharedPreferences,
    private val key: String,
    private val defValue: Float = 7f
) : ReadWriteProperty<Any, Float> {
    override fun getValue(thisRef: Any, property: KProperty<*>) =
        preferences.getFloat(key, defValue)

    override fun setValue(thisRef: Any, property: KProperty<*>, value: Float) =
        preferences.edit { putFloat(key, value) }
}