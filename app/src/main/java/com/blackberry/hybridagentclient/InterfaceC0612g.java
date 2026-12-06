package com.blackberry.hybridagentclient;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;

/* JADX INFO: renamed from: com.blackberry.hybridagentclient.g */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0612g extends IInterface {
    /* JADX INFO: renamed from: a */
    int mo3723a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3724a(int i, int i2, Intent intent) throws RemoteException;

    /* JADX INFO: renamed from: b */
    int mo3725b() throws RemoteException;

    /* JADX INFO: renamed from: com.blackberry.hybridagentclient.g$a */
    public static abstract class a extends Binder implements InterfaceC0612g {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.blackberry.hybridagentclient.IHybridOnActivityResultCallback");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.hybridagentclient.IHybridOnActivityResultCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.hybridagentclient.IHybridOnActivityResultCallback");
                    mo3724a(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.hybridagentclient.IHybridOnActivityResultCallback");
                    int iA = mo3723a();
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.hybridagentclient.IHybridOnActivityResultCallback");
                    int iB = mo3725b();
                    parcel2.writeNoException();
                    parcel2.writeInt(iB);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }
}
