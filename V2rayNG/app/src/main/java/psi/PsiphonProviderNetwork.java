package psi;

/**
 * Compile-time placeholder for the native psiphon-tunnel-core bridge
 * (libpsiphon.aar). See Psi.java.
 */
public interface PsiphonProviderNetwork {
    long hasNetworkConnectivity();

    String getNetworkID();

    String iPv6Synthesize(String IPv4Addr);

    long hasIPv6Route();
}
