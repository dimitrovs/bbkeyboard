package com.blackberry.p048b;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Parcel;

/* JADX INFO: renamed from: com.blackberry.b.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0575a extends IInterface {
    /* JADX INFO: renamed from: a */
    ResolveInfo mo3587a(Intent intent, int i, int i2, int i3) throws RemoteException;

    /* JADX INFO: renamed from: a */
    IBinder mo3588a(Intent intent, int i, IBinder iBinder, int i2) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3589a(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3590a(Intent intent, int i, int i2, String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3591a(Intent intent, Bundle bundle, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo3592a(IBinder iBinder, IBinder iBinder2, int i) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo3593a(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: b */
    ComponentName mo3594b(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: b */
    ResolveInfo mo3595b(Intent intent, int i, int i2, int i3) throws RemoteException;

    /* JADX INFO: renamed from: b */
    boolean mo3596b(int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo3597c(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: d */
    void mo3598d(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: e */
    void mo3599e(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: f */
    ComponentName mo3600f(Intent intent, int i, int i2) throws RemoteException;

    /* JADX INFO: renamed from: com.blackberry.b.a$a */
    public static abstract class a extends Binder implements InterfaceC0575a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC0575a m3601a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.blackberry.hybridagent.IHybridClientService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC0575a)) {
                return (InterfaceC0575a) iInterfaceQueryLocalInterface;
            }
            return new C1669a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.blackberry.hybridagent.IHybridClientService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3589a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    ResolveInfo resolveInfoA = mo3587a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (resolveInfoA != null) {
                        parcel2.writeInt(1);
                        resolveInfoA.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 3:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    IBinder iBinderA = mo3588a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderA);
                    return true;
                case 4:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3592a(parcel.readStrongBinder(), parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    ResolveInfo resolveInfoB = mo3595b(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (resolveInfoB != null) {
                        parcel2.writeInt(1);
                        resolveInfoB.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 6:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    ComponentName componentNameB = mo3594b(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (componentNameB != null) {
                        parcel2.writeInt(1);
                        componentNameB.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 7:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    boolean zC = mo3597c(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zC ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    boolean zA = mo3593a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 9:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    boolean zB = mo3596b(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3598d(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3599e(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3590a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    mo3591a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.blackberry.hybridagent.IHybridClientService");
                    ComponentName componentNameF = mo3600f(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (componentNameF != null) {
                        parcel2.writeInt(1);
                        componentNameF.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.blackberry.b.a$a$a */
        private static class C1669a implements InterfaceC0575a {

            /* JADX INFO: renamed from: a */
            private IBinder f2889a;

            C1669a(IBinder iBinder) {
                this.f2889a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2889a;
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public void mo3589a(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public ResolveInfo mo3587a(Intent intent, int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.f2889a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (ResolveInfo) ResolveInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public IBinder mo3588a(Intent intent, int i, IBinder iBinder, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public void mo3592a(IBinder iBinder, IBinder iBinder2, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeStrongBinder(iBinder2);
                    parcelObtain.writeInt(i);
                    this.f2889a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: b */
            public ResolveInfo mo3595b(Intent intent, int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.f2889a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (ResolveInfo) ResolveInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: b */
            public ComponentName mo3594b(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: c */
            public boolean mo3597c(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public boolean mo3593a(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: b */
            public boolean mo3596b(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: d */
            public void mo3598d(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: e */
            public void mo3599e(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public void mo3590a(Intent intent, int i, int i2, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    this.f2889a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: a */
            public void mo3591a(Intent intent, Bundle bundle, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.blackberry.p048b.InterfaceC0575a
            /* JADX INFO: renamed from: f */
            public ComponentName mo3600f(Intent intent, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.blackberry.hybridagent.IHybridClientService");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f2889a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
