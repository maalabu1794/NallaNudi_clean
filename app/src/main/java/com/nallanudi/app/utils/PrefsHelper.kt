package com.nallanudi.app.utils

import android.content.Context
import android.content.SharedPreferences

object PrefsHelper {
    private const val PREFS_NAME = "nalla_nudi_prefs"
    private const val KEY_WOTD_DATE = "wotd_date"
    private const val KEY_WOTD_ID = "wotd_id"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getWotdDate(context: Context): String =
        prefs(context).getString(KEY_WOTD_DATE, "") ?: ""

    fun saveWotd(context: Context, date: String, termId: Int) {
        prefs(context).edit()
            .putString(KEY_WOTD_DATE, date)
            .putInt(KEY_WOTD_ID, termId)
            .apply()
    }

    fun getWotdId(context: Context): Int =
        prefs(context).getInt(KEY_WOTD_ID, -1)
}
