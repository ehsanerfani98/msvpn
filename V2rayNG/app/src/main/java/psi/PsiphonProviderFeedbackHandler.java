package psi;

/**
 * Compile-time placeholder for the native psiphon-tunnel-core bridge
 * (libpsiphon.aar). See Psi.java.
 */
public interface PsiphonProviderFeedbackHandler {
    void sendFeedbackCompleted(java.lang.Exception e);
}
