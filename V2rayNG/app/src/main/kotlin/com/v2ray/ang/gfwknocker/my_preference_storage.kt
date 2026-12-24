package com.v2ray.ang.gfwknocker

import android.content.Context
import android.content.SharedPreferences

/**
 * Simple key/value preference storage used by the GFW-knocker helpers
 * (mahsa fragmentor settings, psiphon settings, ...).
 *
 * NOTE: the original implementation of this class is closed source and is not
 * shipped with the public repository. This re-implementation provides the same
 * API on top of a plain SharedPreferences file so the project can be built.
 */
class my_preference_storage @JvmOverloads constructor(private val ctx: Context? = null) {

    private val prefs: SharedPreferences by lazy {
        val context: Context = ctx ?: appContextRef
            ?: throw IllegalStateException("my_preference_storage: application context is not ready")
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun get_value(key: String, default: String): String {
        return try {
            prefs.getString(key, default) ?: default
        } catch (e: Exception) {
            default
        }
    }

    fun put_value(key: String, value: String) {
        try {
            prefs.edit().putString(key, value).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun put_array(key: String, values: Array<String>?) {
        try {
            prefs.edit().putString(key, values?.joinToString(SEPARATOR) ?: "").apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun get_array(key: String): Array<String> {
        return try {
            val raw = prefs.getString(key, "") ?: ""
            raw.split(SEPARATOR).filter { it.isNotBlank() }.toTypedArray()
        } catch (e: Exception) {
            arrayOf()
        }
    }

    companion object {
        private const val PREFS_NAME = "gfwknocker_prefs"
        private const val SEPARATOR = "\n"

        @Volatile
        private var appContextRef: Context? = null

        @JvmStatic
        fun setAppContext(context: Context) {
            if (appContextRef == null) {
                appContextRef = context.applicationContext
            }
        }

        @JvmStatic
        fun getAppContext(): Context? = appContextRef
    }
}
