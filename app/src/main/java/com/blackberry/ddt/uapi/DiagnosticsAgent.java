package com.blackberry.ddt.uapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.blackberry.ddt.DiagnosticServiceManager;
import com.blackberry.ddt.IDiagnosticService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class DiagnosticsAgent extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    private boolean f2986a;

    /* JADX INFO: renamed from: b */
    private IDiagnosticService f2987b;

    /* JADX INFO: renamed from: c */
    private final ServiceConnection f2988c;

    DiagnosticsAgent(Context context) {
        super(context);
        this.f2986a = false;
        this.f2987b = null;
        this.f2988c = new ServiceConnection() { // from class: com.blackberry.ddt.uapi.DiagnosticsAgent.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Logger.m3678i(Logger.LOG_TAG, "onServiceConnected");
                if (DiagnosticsAgent.this.f2987b == null) {
                    DiagnosticsAgent.this.f2987b = IDiagnosticService.Stub.asInterface(iBinder);
                    DiagnosticsAgent.this.f2986a = true;
                    Logger.m3678i(Logger.LOG_TAG, "Diagnostics app service bound");
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Logger.m3678i(Logger.LOG_TAG, "onServiceDisconnected");
                DiagnosticsAgent.this.f2987b = null;
                DiagnosticsAgent.this.f2986a = false;
            }
        };
    }

    public boolean bind() {
        try {
            this.f2987b = DiagnosticServiceManager.getDiagnosticService();
        } catch (Exception e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
        }
        if (this.f2987b != null) {
            this.f2986a = true;
            return true;
        }
        try {
            bindService(m3669a(), this.f2988c, 1);
            return true;
        } catch (Exception e2) {
            Logger.m3676e(Logger.LOG_TAG, e2.toString());
            return false;
        }
    }

    public DDTError send(Event event) {
        if (event == null) {
            Logger.m3676e(Logger.LOG_TAG, "Event is null");
            return DDTError.EVENT_DATA_ERROR;
        }
        if (!this.f2986a) {
            Logger.m3676e(Logger.LOG_TAG, "Diagnostics service is not bound");
            return DDTError.BIND_TO_SERVICE_ERROR;
        }
        String command = null;
        Object commandAttr = event.getAttribute(DiagnosticsConstants.COMMAND);
        if (commandAttr != null) {
            try {
                command = (String) commandAttr;
            } catch (ClassCastException e) {
                Logger.m3676e(Logger.LOG_TAG, e.toString());
                return DDTError.EVENT_DATA_ERROR;
            }
        }
        Object euidAttr = event.getAttribute(DiagnosticsConstants.EUID);
        if (euidAttr != null) {
            long euid;
            try {
                euid = ((Long) euidAttr).longValue();
            } catch (ClassCastException e) {
                Logger.m3676e(Logger.LOG_TAG, e.toString());
                return DDTError.EVENT_DATA_ERROR;
            }
            if (command == null) {
                Logger.m3676e(Logger.LOG_TAG, "Missing command for append data");
                return DDTError.EVENT_DATA_ERROR;
            }
            try {
                if (this.f2987b.append(euid, command) == -1) {
                    Logger.m3676e(Logger.LOG_TAG, "Failed to append diagnostics event");
                    return DDTError.SEND_EVENT_ERROR;
                }
                return DDTError.NO_ERROR;
            } catch (RemoteException e) {
                Logger.m3676e(Logger.LOG_TAG, e.toString());
                return DDTError.SEND_REMOTE_EXCEPTION_ERROR;
            } catch (SecurityException e) {
                Logger.m3676e(Logger.LOG_TAG, e.toString());
                return DDTError.SEND_SECURITY_EXCEPTION_ERROR;
            } catch (Exception e) {
                Logger.m3676e(Logger.LOG_TAG, e.toString());
                return DDTError.SEND_EVENT_ERROR;
            }
        }
        int detail0 = 0;
        int detail1 = 0;
        int detail2 = 0;
        int detail3 = 0;
        Object detailsAttr = event.getAttribute(DiagnosticsConstants.DETAILS);
        if (detailsAttr != null) {
            ArrayList details;
            try {
                // Only the cast is guarded in the original; the element casts below are not.
                details = (ArrayList) detailsAttr;
            } catch (ClassCastException unused) {
                Logger.m3676e(Logger.LOG_TAG, "Unsupported list format, use ArrayList<Integer>");
                return DDTError.EVENT_DATA_ERROR;
            }
            if (!details.isEmpty()) {
                detail0 = ((Integer) details.get(0)).intValue();
                detail1 = ((Integer) details.get(1)).intValue();
                detail2 = ((Integer) details.get(2)).intValue();
                detail3 = ((Integer) details.get(3)).intValue();
            }
        }
        try {
            long eventId = this.f2987b.send(event.getEventTypeId(), detail0, detail1, detail2, detail3, getApplicationInfo().packageName, command);
            if (eventId == 0) {
                Logger.m3676e(Logger.LOG_TAG, "Failed to send diagnostics event");
                return DDTError.SEND_EVENT_ERROR;
            }
            DDTError result = DDTError.NO_ERROR;
            result.m3667a(Long.toString(eventId));
            return result;
        } catch (RemoteException e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
            return DDTError.SEND_REMOTE_EXCEPTION_ERROR;
        } catch (SecurityException e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
            return DDTError.SEND_SECURITY_EXCEPTION_ERROR;
        } catch (Exception e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
            return DDTError.SEND_EVENT_ERROR;
        }
    }

    /* JADX INFO: renamed from: a */
    private Intent m3669a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.blackberry.infrastructure", "com.blackberry.ddt.diagnostics.DiagnosticsService"));
        intent.addFlags(32);
        return intent;
    }

    public int isDiagnosticsEnabled() {
        try {
            if (this.f2987b == null) {
                this.f2987b = DiagnosticServiceManager.getDiagnosticService();
            }
            return this.f2987b.diagnosticsEnabled();
        } catch (Exception e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
            return -1;
        }
    }
}
