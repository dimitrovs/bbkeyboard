package com.android.internal.os;

import android.os.DropBoxManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/** Compile-time stub of the hidden platform interface. */
public interface IDropBoxManagerService extends IInterface {
    DropBoxManager.Entry getNextEntry(String tag, long millis) throws RemoteException;

    abstract class Stub {
        public static IDropBoxManagerService asInterface(IBinder obj) {
            throw new RuntimeException("Stub!");
        }
    }
}
