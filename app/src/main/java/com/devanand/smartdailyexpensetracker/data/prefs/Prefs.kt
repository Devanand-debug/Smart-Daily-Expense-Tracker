package com.devanand.smartdailyexpensetracker.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.util.prefs.Preferences

//val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "exp_prefs")


object PrefKeys {
    val GROUP_MODE = stringPreferencesKey("group_mode") // "CATEGORY" or "TIME"
}