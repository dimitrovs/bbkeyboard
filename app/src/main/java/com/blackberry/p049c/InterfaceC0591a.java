package com.blackberry.p049c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;

/* JADX INFO: renamed from: com.blackberry.c.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0591a extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo3607a(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3608a(boolean z) throws RemoteException;

    /* JADX INFO: renamed from: m */
    void mo3609m() throws RemoteException;

    /* JADX INFO: renamed from: com.blackberry.c.a$a */
    public static abstract class a extends Binder implements InterfaceC0591a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC0591a m3610a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC0591a)) {
                return (InterfaceC0591a) iInterfaceQueryLocalInterface;
            }
            return new C1670a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    mo3607a(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    mo3608a(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    mo3609m();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.blackberry.c.a$a$a */
        private static class C1670a implements InterfaceC0591a {

            /* JADX INFO: renamed from: a */
            private IBinder f2891a;

            C1670a(IBinder iBinder) {
                this.f2891a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2891a;
            }

            @Override // com.blackberry.p049c.InterfaceC0591a
            /* JADX INFO: renamed from: a */
            public void mo3607a(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2891a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0591a
            /* JADX INFO: renamed from: a */
            public void mo3608a(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.f2891a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0591a
            /* JADX INFO: renamed from: m */
            public void mo3609m() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlCallbackInterface");
                    this.f2891a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
