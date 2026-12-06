package com.blackberry.ddt;

import android.content.Context;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.blackberry.util.C1148d;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticServiceManager implements IDiagnosticService {
    public static final String DIAGNOSTIC_SERVICE = "diagnostics";

    /* JADX INFO: renamed from: a */
    private static final String f2909a = "com.blackberry.ddt.DiagnosticServiceManager";

    /* JADX INFO: renamed from: b */
    private static IDiagnosticService f2910b;

    /* JADX INFO: renamed from: c */
    private static Context f2911c;

    /* JADX INFO: renamed from: d */
    private static String mCreatorId;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        if (isBound()) {
            return f2910b.asBinder();
        }
        return null;
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public long send(int i, int i2, int i3, int i4, int i5, String str, String str2) throws RemoteException {
        m3635a();
        return f2910b.send(i, i2, i3, i4, i5, str, str2);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public int append(long j, String str) throws RemoteException {
        m3635a();
        return f2910b.append(j, str);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public int append_log(long j, int i, String str) throws RemoteException {
        m3635a();
        return f2910b.append_log(j, i, str);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public ParcelFileDescriptor open(long j, String str, String str2) throws RemoteException {
        m3635a();
        return f2910b.open(j, str, str2);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public int send_file(long j, ParcelFileDescriptor parcelFileDescriptor, String str, long j2) throws RemoteException {
        m3635a();
        Log.d(f2909a, "send_file() pfd.fd= " + parcelFileDescriptor.getFd());
        return f2910b.send_file(j, parcelFileDescriptor, str, j2);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public String get_guid(long j) throws RemoteException {
        m3635a();
        return f2910b.get_guid(j);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public String get_sysvars() throws RemoteException {
        m3635a();
        return f2910b.get_sysvars();
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public String admin(String str) throws RemoteException {
        m3635a();
        return f2910b.admin(str);
    }

    @Override // com.blackberry.ddt.IDiagnosticService
    public int diagnosticsEnabled() {
        return (C1148d.m8060a() || !C1148d.m8061a(0)) ? 1 : 0;
    }

    @Deprecated
    public DiagnosticServiceManager() {
        getDiagnosticService();
    }

    public DiagnosticServiceManager(Context context) {
        getDiagnosticService();
        f2911c = context.getApplicationContext();
    }

    protected DiagnosticServiceManager(String str) {
        setCreatorId(str);
    }

    protected static void setCreatorId(String str) {
        mCreatorId = str;
    }

    /* JADX INFO: renamed from: a */
    private static void m3635a() throws RemoteException {
        f2910b = getDiagnosticService();
        if (f2910b == null) {
            throw new RemoteException("Unable to bind to diagnostic service");
        }
    }

    public static IDiagnosticService getDiagnosticService() {
        if (f2910b == null) {
            f2910b = IDiagnosticService.Stub.asInterface(ServiceManager.getService(DIAGNOSTIC_SERVICE));
        }
        return f2910b;
    }

    public static long sendEvent(int i, List<Integer> list, String str) {
        Log.d(f2909a, "sendEvent()");
        IDiagnosticService diagnosticService = getDiagnosticService();
        if (diagnosticService == null) {
            Log.e(f2909a, "Diagnostic service is not bound");
            return 0L;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        try {
            if (list != null && !list.isEmpty()) {
                i2 = list.get(0).intValue();
                i3 = list.get(1).intValue();
                i4 = list.get(2).intValue();
                i5 = list.get(3).intValue();
            }
            if (f2911c != null) {
                mCreatorId = f2911c.getApplicationInfo().packageName;
            }
            if (mCreatorId == null) {
                mCreatorId = DiagnosticServiceManager.class.getPackage().getName();
            }
            return diagnosticService.send(i, i2, i3, i4, i5, mCreatorId, str);
        } catch (RemoteException | SecurityException e) {
            Log.wtf(f2909a, "Unable to send: " + e.getMessage());
            if (e.getCause() != null) {
                Log.wtf(f2909a, e.getCause());
            }
            return -1L;
        }
    }

    public static void appendData(long j, String str) {
        Log.d(f2909a, "appendData()");
        IDiagnosticService diagnosticService = getDiagnosticService();
        if (diagnosticService == null) {
            Log.e(f2909a, "Diagnostic service is not bound");
            return;
        }
        if (j == 0 || str == null || str.isEmpty()) {
            Log.e(f2909a, "Invalid euid or command");
            return;
        }
        try {
            diagnosticService.append(j, str);
        } catch (RemoteException | SecurityException e) {
            Log.wtf(f2909a, "Failed to append data: " + e.getMessage());
        }
    }

    public static void appendLog(long j, int i, String str) {
        Log.d(f2909a, "appendLog()");
        IDiagnosticService diagnosticService = getDiagnosticService();
        if (diagnosticService == null) {
            Log.e(f2909a, "Diagnostic service is not bound");
            return;
        }
        if (j == 0) {
            Log.e(f2909a, "Invalid euid");
            return;
        }
        try {
            diagnosticService.append_log(j, i, str);
        } catch (RemoteException | SecurityException e) {
            Log.wtf(f2909a, "Failed to append log: " + e.getMessage());
        }
    }

    public static boolean isBound() {
        return f2910b != null;
    }
}
