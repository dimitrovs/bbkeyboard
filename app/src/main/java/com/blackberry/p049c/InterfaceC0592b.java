package com.blackberry.p049c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: renamed from: com.blackberry.c.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0592b extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo3611a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3612a(InterfaceC0591a interfaceC0591a) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3613a(String[] strArr, EditorInfo[] editorInfoArr) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo3614a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    void mo3615b() throws RemoteException;

    /* JADX INFO: renamed from: c */
    void mo3616c() throws RemoteException;

    /* JADX INFO: renamed from: d */
    void mo3617d() throws RemoteException;

    /* JADX INFO: renamed from: e */
    void mo3618e() throws RemoteException;

    /* JADX INFO: renamed from: f */
    void mo3619f() throws RemoteException;

    /* JADX INFO: renamed from: com.blackberry.c.b$a */
    public static abstract class a extends Binder implements InterfaceC0592b {
        /* JADX INFO: renamed from: a */
        public static InterfaceC0592b m3620a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC0592b)) {
                return (InterfaceC0592b) iInterfaceQueryLocalInterface;
            }
            return new C1671a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.passwordkeeper.ImeAidlInterface");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3612a(InterfaceC0591a.a.m3610a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3613a(parcel.createStringArray(), (EditorInfo[]) parcel.createTypedArray(EditorInfo.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3611a();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3615b();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3616c();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3617d();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3618e();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    mo3619f();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.blackberry.passwordkeeper.ImeAidlInterface");
                    boolean zA = mo3614a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.blackberry.c.b$a$a */
        private static class C1671a implements InterfaceC0592b {

            /* JADX INFO: renamed from: a */
            private IBinder f2892a;

            C1671a(IBinder iBinder) {
                this.f2892a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2892a;
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: a */
            public void mo3612a(InterfaceC0591a interfaceC0591a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    parcelObtain.writeStrongBinder(interfaceC0591a != null ? interfaceC0591a.asBinder() : null);
                    this.f2892a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: a */
            public void mo3613a(String[] strArr, EditorInfo[] editorInfoArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeTypedArray(editorInfoArr, 0);
                    this.f2892a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: a */
            public void mo3611a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: b */
            public void mo3615b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: c */
            public void mo3616c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: d */
            public void mo3617d() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: e */
            public void mo3618e() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: f */
            public void mo3619f() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    this.f2892a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p049c.InterfaceC0592b
            /* JADX INFO: renamed from: a */
            public boolean mo3614a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.passwordkeeper.ImeAidlInterface");
                    parcelObtain.writeString(str);
                    this.f2892a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
