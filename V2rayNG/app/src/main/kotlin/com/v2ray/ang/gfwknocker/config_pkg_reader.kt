package com.v2ray.ang.gfwknocker

import android.content.Context
import com.v2ray.ang.util.Utils
import org.json.JSONObject

/**
 * Reads the (optional) "mahsa config" package used by the ServerLess YouTube-direct mode.
 *
 * NOTE: the original implementation is closed source and the published remote configs are
 * encrypted. This re-implementation supports plain (self-hosted) JSON configs instead and
 * degrades gracefully when no config is available.
 *
 * Expected JSON schema:
 * <pre>
 * {
 *   "isps": {
 *     "mci": {
 *       "offline_dns": { "www.youtube.com": "142.250.185.78" },
 *       "doh_url": "google" | "cloudflare" | "https://...",
 *       "doh_ip": "8.8.8.8",
 *       "doh_cf": false
 *     }
 *   }
 * }
 * </pre>
 */
class config_pkg_reader(private val url: String, private val assetName: String, private val ctx: Context) {

    private var config: JSONObject? = null

    /**
     * Load the config. When [update] is true, the remote URL is tried first;
     * then the bundled asset (if present). Missing/corrupt configs are ignored.
     */
    fun fetch_json_config(update: Boolean) {
        if (update && url.isNotBlank()) {
            try {
                val content = Utils.getUrlContentWithCustomUserAgent(url)
                if (content.isNotBlank()) {
                    config = JSONObject(content)
                    return
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        try {
            val text = Utils.readTextFromAssets(ctx, assetName)
            if (!text.isNullOrBlank()) {
                config = JSONObject(text)
                return
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        config = null
    }

    private fun ispSection(isp: String): JSONObject? = try {
        config?.optJSONObject("isps")?.optJSONObject(isp)
    } catch (e: Exception) {
        null
    }

    fun get_offline_DNS(isp: String): MutableMap<String, Any> {
        val map = mutableMapOf<String, Any>()
        try {
            val dns = ispSection(isp)?.optJSONObject("offline_dns")
            dns?.keys()?.forEach { key ->
                dns.optString(key).takeIf { it.isNotBlank() }?.let { map[key] = it }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return map
    }

    fun get_doh_url(isp: String): String = try {
        ispSection(isp)?.optString("doh_url", "").orEmpty()
    } catch (e: Exception) {
        ""
    }

    fun get_doh_ip(isp: String): String = try {
        ispSection(isp)?.optString("doh_ip", "")?.takeIf { it.isNotBlank() } ?: DOH_IP_DEFAULT
    } catch (e: Exception) {
        DOH_IP_DEFAULT
    }

    fun get_doh_CF_flag(isp: String): Boolean = try {
        ispSection(isp)?.optBoolean("doh_cf", false) ?: false
    } catch (e: Exception) {
        false
    }

    companion object {
        // dns.google (Google DoH-JSON endpoint) when no config provides a value
        const val DOH_IP_DEFAULT = "8.8.8.8"
    }
}
