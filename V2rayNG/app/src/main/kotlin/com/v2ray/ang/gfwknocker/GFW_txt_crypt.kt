package com.v2ray.ang.gfwknocker

import android.util.Base64

/**
 * Placeholder for the closed-source config text encryption used by the Mahsa
 * remote configs. This build ships a reversible XOR + Base64 obfuscation instead,
 * so self-hosted plain JSON configs keep working and the project can be compiled.
 */
object GFW_txt_crypt {
    private const val KEY = "msvpn-open-source"

    fun encrypt(text: String): String {
        return try {
            val data = text.toByteArray(Charsets.UTF_8)
            for (i in data.indices) {
                data[i] = (data[i].toInt() xor KEY[i % KEY.length].code).toByte()
            }
            Base64.encodeToString(data, Base64.NO_WRAP)
        } catch (e: Exception) {
            ""
        }
    }

    fun decrypt(text: String): String {
        return try {
            val data = Base64.decode(text, Base64.NO_WRAP)
            for (i in data.indices) {
                data[i] = (data[i].toInt() xor KEY[i % KEY.length].code).toByte()
            }
            String(data, Charsets.UTF_8)
        } catch (e: Exception) {
            ""
        }
    }
}
