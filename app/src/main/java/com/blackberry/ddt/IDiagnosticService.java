package com.blackberry.ddt;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface IDiagnosticService extends IInterface {
    String admin(String str) throws RemoteException;

    int append(long j, String str) throws RemoteException;

    int append_log(long j, int i, String str) throws RemoteException;

    int diagnosticsEnabled() throws RemoteException;

    String get_guid(long j) throws RemoteException;

    String get_sysvars() throws RemoteException;

    ParcelFileDescriptor open(long j, String str, String str2) throws RemoteException;

    long send(int i, int i2, int i3, int i4, int i5, String str, String str2) throws RemoteException;

    int send_file(long j, ParcelFileDescriptor parcelFileDescriptor, String str, long j2) throws RemoteException;

    public static abstract class Stub extends Binder implements IDiagnosticService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "com.blackberry.ddt.IDiagnosticService");
        }

        public static IDiagnosticService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.ddt.IDiagnosticService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDiagnosticService)) {
                return (IDiagnosticService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.ddt.IDiagnosticService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    long jSend = send(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeLong(jSend);
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    int iAppend = append(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAppend);
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    int iAppend_log = append_log(parcel.readLong(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAppend_log);
                    return true;
                case 4:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    ParcelFileDescriptor parcelFileDescriptorOpen = open(parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (parcelFileDescriptorOpen != null) {
                        parcel2.writeInt(1);
                        parcelFileDescriptorOpen.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 5:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    int iSend_file = send_file(parcel.readLong(), parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSend_file);
                    return true;
                case 6:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    String str = get_guid(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeString(str);
                    return true;
                case 7:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    String str2 = get_sysvars();
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    return true;
                case 8:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    String strAdmin = admin(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strAdmin);
                    return true;
                case 9:
                    parcel.enforceInterface("com.blackberry.ddt.IDiagnosticService");
                    int iDiagnosticsEnabled = diagnosticsEnabled();
                    parcel2.writeNoException();
                    parcel2.writeInt(iDiagnosticsEnabled);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IDiagnosticService {

            /* JADX INFO: renamed from: a */
            private IBinder f2916a;

            public String getInterfaceDescriptor() {
                return "com.blackberry.ddt.IDiagnosticService";
            }

            Proxy(IBinder iBinder) {
                this.f2916a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2916a;
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public long send(int i, int i2, int i3, int i4, int i5, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2916a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public int append(long j, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    this.f2916a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public int append_log(long j, int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.f2916a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public ParcelFileDescriptor open(long j, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2916a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public int send_file(long j, ParcelFileDescriptor parcelFileDescriptor, String str, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeLong(j);
                    if (parcelFileDescriptor != null) {
                        parcelObtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j2);
                    this.f2916a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public String get_guid(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeLong(j);
                    this.f2916a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public String get_sysvars() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    this.f2916a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public String admin(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    parcelObtain.writeString(str);
                    this.f2916a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.ddt.IDiagnosticService
            public int diagnosticsEnabled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.ddt.IDiagnosticService");
                    this.f2916a.transact(9, parcelObtain, parcelObtain2, 0);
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
