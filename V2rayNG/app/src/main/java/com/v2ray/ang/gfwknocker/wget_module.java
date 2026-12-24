package com.v2ray.ang.gfwknocker;

import com.v2ray.ang.util.Utils;

/**
 * Placeholder for the closed-source remote text fetcher.
 * Fetches plain text resources through the current network route.
 */
public class wget_module {

    public static String auto_routed_fetch_remote_text(String url) {
        try {
            return Utils.INSTANCE.getUrlContentWithCustomUserAgent(url);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
