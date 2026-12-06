package android.os;

/** Compile-time stub of the hidden platform class. The real one is provided by the device. */
public final class ServiceManager {
    private ServiceManager() {}

    public static IBinder getService(String name) {
        throw new RuntimeException("Stub!");
    }
}
