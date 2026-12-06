package com.blackberry.ddt;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface ITelemetryService extends IInterface {
    long sendEvent(Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements ITelemetryService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "com.blackberry.ddt.ITelemetryService");
        }

        public static ITelemetryService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.ddt.ITelemetryService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITelemetryService)) {
                return (ITelemetryService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.blackberry.ddt.ITelemetryService");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.blackberry.ddt.ITelemetryService");
            long jSendEvent = sendEvent(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeLong(jSendEvent);
            return true;
        }

        private static class Proxy implements ITelemetryService {

            /* JADX INFO: renamed from: a */
            private IBinder f2918a;

            public String getInterfaceDescriptor() {
                return "com.blackberry.ddt.ITelemetryService";
            }

            Proxy(IBinder iBinder) {
                this.f2918a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2918a;
            }

            @Override // com.blackberry.ddt.ITelemetryService
            public long sendEvent(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.ITelemetryService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2918a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
