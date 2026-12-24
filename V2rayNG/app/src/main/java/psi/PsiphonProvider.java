package psi;

/**
 * Compile-time placeholder for the native psiphon-tunnel-core bridge
 * (libpsiphon.aar). See Psi.java.
 */
public interface PsiphonProvider {
    void notice(String noticeJSON);

    String bindToDevice(long fileDescriptor) throws Exception;

    long hasNetworkConnectivity();

    String getDNSServersAsString();

    String iPv6Synthesize(String IPv4Addr);

    long hasIPv6Route();

    String getNetworkID();
}
