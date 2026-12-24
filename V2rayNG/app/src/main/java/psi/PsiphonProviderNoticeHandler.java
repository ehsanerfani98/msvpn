package psi;

/**
 * Compile-time placeholder for the native psiphon-tunnel-core bridge
 * (libpsiphon.aar). See Psi.java.
 */
public interface PsiphonProviderNoticeHandler {
    void notice(String noticeJSON);
}
