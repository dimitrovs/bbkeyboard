package android.app;

import android.net.Uri;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/** Compile-time stub of the hidden platform interface. */
public interface IActivityManager extends IInterface {
    ParcelFileDescriptor openContentUri(Uri uri) throws RemoteException;
}
