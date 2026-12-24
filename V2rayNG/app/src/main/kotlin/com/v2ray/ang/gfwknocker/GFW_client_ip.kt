package com.v2ray.ang.gfwknocker

import java.util.Locale

/**
 * Placeholder for the closed-source IP/country helpers.
 */
object GFW_client_ip {

    @JvmStatic
    fun countryCodeToFlag(code: String): String {
        val c = code.trim().uppercase(Locale.ROOT)
        if (c.length != 2 || !c.all { it in 'A'..'Z' }) return "\uD83C\uDFF3"
        return c.map { char -> Character.toChars(0x1F1E6 + (char.code - 'A'.code)) }
            .joinToString("")
    }

    @JvmStatic
    fun countryCodeToName(code: String): String {
        val c = code.trim().uppercase(Locale.ROOT)
        return try {
            Locale("", c).displayCountry.ifBlank { c }
        } catch (e: Exception) {
            c
        }
    }
}
