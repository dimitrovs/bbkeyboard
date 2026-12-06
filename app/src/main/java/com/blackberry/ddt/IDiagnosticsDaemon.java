package com.blackberry.ddt;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface IDiagnosticsDaemon extends IInterface {
    int diagnosticsSetProperty(String str, String str2) throws RemoteException;

    int dumpKernelLogs(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    int startPrivilegedLogging(int i, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    int startShellLogging(int i, String str) throws RemoteException;

    int stopPrivilegedLogging(int i) throws RemoteException;

    int stopShellLogging(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IDiagnosticsDaemon {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "com.blackberry.ddt.IDiagnosticsDaemon");
        }

        public static IDiagnosticsDaemon asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.ddt.IDiagnosticsDaemon");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDiagnosticsDaemon)) {
                return (IDiagnosticsDaemon) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.ddt.IDiagnosticsDaemon");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iDumpKernelLogs = dumpKernelLogs(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iDumpKernelLogs);
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iStartPrivilegedLogging = startPrivilegedLogging(parcel.readInt(), parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartPrivilegedLogging);
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iStopPrivilegedLogging = stopPrivilegedLogging(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStopPrivilegedLogging);
                    return true;
                case 4:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iDiagnosticsSetProperty = diagnosticsSetProperty(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iDiagnosticsSetProperty);
                    return true;
                case 5:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iStartShellLogging = startShellLogging(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartShellLogging);
                    return true;
                case 6:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticsDaemon");
                    int iStopShellLogging = stopShellLogging(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStopShellLogging);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IDiagnosticsDaemon {

            /* JADX INFO: renamed from: a */
            private IBinder f2917a;

            public String getInterfaceDescriptor() {
                return "com.blackberry.ddt.IDiagnosticsDaemon";
            }

            Proxy(IBinder iBinder) {
                this.f2917a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2917a;
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int dumpKernelLogs(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    if (parcelFileDescriptor != null) {
                        parcelObtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2917a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int startPrivilegedLogging(int i, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    parcelObtain.writeInt(i);
                    if (parcelFileDescriptor != null) {
                        parcelObtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2917a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int stopPrivilegedLogging(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    parcelObtain.writeInt(i);
                    this.f2917a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int diagnosticsSetProperty(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2917a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int startShellLogging(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.f2917a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticsDaemon
            public int stopShellLogging(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticsDaemon");
                    parcelObtain.writeInt(i);
                    this.f2917a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
