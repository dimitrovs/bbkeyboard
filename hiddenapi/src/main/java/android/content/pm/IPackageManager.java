package android.content.pm;

import android.os.IInterface;
import android.os.RemoteException;

/** Compile-time stub of the hidden platform interface. */
public interface IPackageManager extends IInterface {
    ApplicationInfo getApplicationInfo(String packageName, int flags, int userId) throws RemoteException;

    PackageInfo getPackageInfo(String packageName, int flags, int userId) throws RemoteException;
}
