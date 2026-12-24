package psi;

/**
 * Compile-time placeholder for the native psiphon-tunnel-core bridge
 * (libpsiphon.aar). PsiphonVpnService is not registered in this build, so the
 * tunnel is never started; these stubs only make the Java sources compile.
 */
public final class Psi {
    private Psi() {
    }

    public static String upgradeDownloadFilePath(String dataRootDirectoryPath) {
        return dataRootDirectoryPath;
    }

    public static void networkChanged() {
    }

    public static void reconnectTunnel() {
    }

    public static String exportExchangePayload() {
        return "";
    }

    public static boolean importExchangePayload(String payload) {
        return false;
    }

    public static void writeRuntimeProfiles(String outputDirectory, int cpuSampleDurationSeconds, int blockSampleDurationSeconds) {
    }

    public static void start(String psiphonConfig, String embeddedServerEntries, String upgradeDownloadUrl,
                             PsiphonProvider provider, boolean isVpnMode,
                             boolean useIPv6Synthesizer, boolean useHasIPv6Route) {
        throw new UnsupportedOperationException("libpsiphon.aar is not bundled in this build");
    }

    public static void stop() {
    }

    public static void startSendFeedback(String psiphonConfig, String diagnosticsJson, String uploadPath,
                                         PsiphonProviderFeedbackHandler feedbackHandler,
                                         PsiphonProviderNetwork network,
                                         PsiphonProviderNoticeHandler noticeHandler,
                                         boolean useIPv6Synthesizer, boolean useHasIPv6Route) {
        throw new UnsupportedOperationException("libpsiphon.aar is not bundled in this build");
    }

    public static void stopSendFeedback() {
    }
}
