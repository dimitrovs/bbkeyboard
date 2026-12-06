package com.blackberry.tokenservice;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/**
 * Compile-time stub of a BlackBerry system service interface that only exists on BlackBerry
 * devices. Signatures inferred from the call sites in com.blackberry.util.
 */
public interface ITokenService extends IInterface {
    int isTokenPresent(String name) throws RemoteException;

    String getTokenPayload(String name) throws RemoteException;

    abstract class Stub {
        public static ITokenService asInterface(IBinder obj) {
            throw new RuntimeException("Stub!");
        }
    }
}
