package com.v2ray.ang.gfwknocker

import android.app.Service
import android.content.Context
import com.v2ray.ang.R
import com.v2ray.ang.util.MessageUtil


/**
 * GFW-knocker fragmentor service holder.
 *
 * The public repository ships a partial version of this class; the closed-source
 * original also exposed a no-argument constructor used by V2RayServiceManager.
 * This re-implementation restores it: all settings (ISP, remote config URL,
 * fragment count/sleep, manual target IP) are read from [my_preference_storage]
 * when they are not passed explicitly, so the app can start without the closed code.
 */
class backServ @JvmOverloads constructor(
    ctx1: Context? = null,
    svc1: Service? = null,
    target_ip: String = "",
    target_port: Int = 0,
    nfrag: Int = 0,
    sleepfrag: Double = 0.0,
    is_youtube: Boolean = true
) {
    private var DoH_service: DoH_over_Fragment? = null
    private var HTTPS_serv: HTTPS_Fragmentor? = null
    private var TLS_serv: TLS_Fragmentor? = null
    private val ctx: Context = ctx1 ?: my_preference_storage.getAppContext()
        ?: throw IllegalStateException("backServ: application context is not ready")
    private var svc = svc1

    // constructor
    init {

        var mystrg = my_preference_storage(ctx)
        var isp = mystrg.get_value("isp", "mci")

        val ip_final = target_ip.ifBlank {
            mystrg.get_value("manual_ip", "").ifBlank { "www.youtube.com" }
        }
        val port_final = if (target_port > 0) target_port else 443
        val nfrag_final = if (nfrag > 0) nfrag else mystrg.get_value("nfrag", "3").toIntOrNull() ?: 3
        val sleep_final =
            if (sleepfrag > 0) sleepfrag else mystrg.get_value("sleepfrag", "0.025").toDoubleOrNull() ?: 0.025

        TLS_serv = TLS_Fragmentor(
            "127.0.0.1", 2500,
            ip_final, port_final, true,
            nfrag_final, sleep_final
        )



        // --------------------- HTTPS and DOH --------------------
        if (is_youtube) {
            val url_remote_config = mystrg.get_value(
                "url_remote_config",
                ctx.resources.getString(R.string.remote_config_url)
            )
            var cpr = config_pkg_reader(url_remote_config, "mahsa_config.json", ctx)
            cpr.fetch_json_config(true)  // fetch mahsa config from shared preference or local asset


            var offline_dns = cpr.get_offline_DNS(isp)
            var doh_url = cpr.get_doh_url(isp)
            var doh_ip = cpr.get_doh_ip(isp)
            var doh_CF_flag = cpr.get_doh_CF_flag(isp)

            if (doh_url.isEmpty()) {
                doh_url = "cloudflare"
            }

            if (doh_CF_flag) {
                doh_ip = ip_final
            }

            // DoH service to be used inside code for DNS
            DoH_service = DoH_over_Fragment(
                doh_url, doh_ip, 443,
                true, nfrag_final, sleep_final,
                offline_dns
            )

            // HTTPS proxy listening on 127.0.0.1:4500
            HTTPS_serv = HTTPS_Fragmentor(
                "127.0.0.1", 4500,
                "", -1,
                DoH_service, true,
                nfrag_final, sleep_final
            )
        }

    }


    fun start_HTTPS_service() {
        HTTPS_serv?.start()
    }

    fun stop_HTTPS_service() {
        HTTPS_serv?.safely_stop_server()
        DoH_service?.safely_stop_DoH()
    }

    fun start_TLS_service() {
        TLS_serv?.start()
    }

    fun stop_TLS_service() {
        TLS_serv?.safely_stop_server()
    }

}
