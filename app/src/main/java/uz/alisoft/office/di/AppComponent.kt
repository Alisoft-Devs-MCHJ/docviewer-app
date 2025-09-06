package uz.alisoft.office.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import uz.alisoft.office.data.IPreference
import uz.alisoft.office.data.PreferenceManagerImpl
import uz.alisoft.office.util.LocaleHelper
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppComponent {

    @Provides
    @Singleton
    fun provideLocaleHelper(preference: IPreference) = LocaleHelper(preference)

    @Provides
    @Singleton
    fun providePreferenceManager(preferences: SharedPreferences): IPreference =
        PreferenceManagerImpl(preferences)

    @Provides
    fun providePreference(@ApplicationContext context: Context): SharedPreferences =
        androidx.preference.PreferenceManager.getDefaultSharedPreferences(context)
}