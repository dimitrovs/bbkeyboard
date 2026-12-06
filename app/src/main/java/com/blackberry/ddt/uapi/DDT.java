package com.blackberry.ddt.uapi;

import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import com.blackberry.ddt.uapi.afw.AfwHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DDT {

    /* JADX INFO: renamed from: a */
    private static DiagnosticsAgent f2976a;

    /* JADX INFO: renamed from: c */
    private static boolean f2978c;

    /* JADX INFO: renamed from: d */
    private static Context f2979d;

    /* JADX INFO: renamed from: b */
    private static Map<Integer, TelemetryAgent> f2977b = new HashMap();

    /* JADX INFO: renamed from: e */
    private static String f2980e = "unknown";

    private DDT() {
    }

    public static synchronized boolean init(Context context, boolean z) {
        boolean zBind;
        try {
            if (context == null) {
                throw new NullPointerException("Context must not be null");
            }
            f2980e = Build.TYPE;
            if (f2979d != null) {
                Logger.m3678i(Logger.LOG_TAG, "Re-initializing, cleanup first");
                shutdown();
            }
            f2979d = context;
            f2978c = z;
            f2976a = new DiagnosticsAgent(f2979d);
            if (z) {
                TelemetryAgent telemetryAgent = new TelemetryAgent(f2979d);
                telemetryAgent.init();
                f2977b.put(Integer.MAX_VALUE, telemetryAgent);
                zBind = telemetryAgent.m3699a() | f2976a.bind();
            } else {
                zBind = f2976a.bind();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBind;
    }

    public static synchronized boolean isReady() {
        return true;
    }

    public static synchronized boolean init(Context context) {
        return init(context, true);
    }

    protected static boolean isDebugBuild() {
        return "userdebug".equalsIgnoreCase(f2980e) || "eng".equalsIgnoreCase(f2980e);
    }

    public static synchronized void addUserTelemetryAgent(UserHandle userHandle, TelemetryAgent telemetryAgent) {
        if (telemetryAgent.isManaged()) {
            throw new IllegalStateException("addUserTelemetryAgent can only add unmanaged agents");
        }
        f2977b.put(Integer.valueOf(userHandle.hashCode()), telemetryAgent);
    }

    public static synchronized void shutdown() {
        Logger.m3678i(Logger.LOG_TAG, "Shutting down apiDDT");
        Iterator<Integer> it = f2977b.keySet().iterator();
        while (it.hasNext()) {
            f2977b.get(it.next()).unbind();
            it.remove();
        }
        f2979d = null;
    }

    public static synchronized DDTError send(Event event) throws RemoteException {
        return m3663a(event, Integer.MAX_VALUE);
    }

    public static synchronized DDTError sendAsUser(Event event, UserHandle userHandle) throws RemoteException {
        return m3663a(event, userHandle.hashCode());
    }

    /* JADX INFO: renamed from: a */
    private static DDTError m3661a() {
        Logger.m3678i(Logger.LOG_TAG, "Event is null. " + DDTError.EVENT_DATA_ERROR.getDescription());
        return DDTError.EVENT_DATA_ERROR;
    }

    /* JADX INFO: renamed from: a */
    private static void m3665a(int i) {
        Map<Integer, TelemetryAgent> map = f2977b;
        if (map == null || map.get(Integer.valueOf(i)) == null) {
            Logger.m3676e(Logger.LOG_TAG, "Telemetry " + DDTError.EVENT_HANDLER_ERROR.getDescription() + " userId: " + i);
        }
        if (f2976a == null) {
            Logger.m3676e(Logger.LOG_TAG, "Diagnostics " + DDTError.EVENT_HANDLER_ERROR.getDescription());
        }
    }

    /* JADX INFO: renamed from: a */
    private static DDTError m3664a(TelemetryAgent telemetryAgent, Event event) {
        DDTError dDTErrorM3698a = DDTError.NO_ERROR;
        dDTErrorM3698a.m3666a(DDTError.DDTErrorDomain.TELEMETRY);
        if (!f2978c || isTelemetryEnabled()) {
            dDTErrorM3698a = telemetryAgent.m3698a(event);
            if (dDTErrorM3698a.isError()) {
                Logger.m3676e(Logger.LOG_TAG, "Failed to send Telemetry Event - " + dDTErrorM3698a.getDescription());
                dDTErrorM3698a.m3666a(DDTError.DDTErrorDomain.TELEMETRY);
                return dDTErrorM3698a;
            }
        } else if (f2978c) {
            DDTError dDTError = DDTError.TELEMETRY_CONSENT_NOT_GRANTED;
            Logger.m3674d(Logger.LOG_TAG, "Telemetry Event not sent - " + dDTError.getDescription());
            dDTError.m3666a(DDTError.DDTErrorDomain.TELEMETRY);
            return dDTError;
        }
        return dDTErrorM3698a;
    }

    /* JADX INFO: renamed from: a */
    private static DDTError m3662a(Event event) {
        DDTError dDTErrorSend;
        try {
            dDTErrorSend = f2976a.send(event);
        } catch (Throwable th) {
            Logger.m3676e(Logger.LOG_TAG, "Failed to send dianostics event" + th.toString());
            dDTErrorSend = DDTError.SEND_EVENT_ERROR;
        }
        if (dDTErrorSend.isError()) {
            Logger.m3676e(Logger.LOG_TAG, "Failed to send dianostics event" + dDTErrorSend.getDescription());
            dDTErrorSend.m3666a(DDTError.DDTErrorDomain.DIAGNOSTICS);
            return dDTErrorSend;
        }
        Logger.m3678i(Logger.LOG_TAG, "Done send diag event creator id " + event.getCreatorId());
        return dDTErrorSend;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized DDTError m3663a(Event event, int i) {
        boolean z;
        try {
            if (event == null) {
                return m3661a();
            }
            m3665a(i);
            TelemetryAgent telemetryAgent = f2977b == null ? null : f2977b.get(Integer.valueOf(i));
            DDTError dDTErrorM3662a = DDTError.NO_ERROR;
            boolean z2 = false;
            if (!(telemetryAgent != null && event.isTelemetry())) {
                z = false;
            } else {
                if (!telemetryAgent.m3700b()) {
                    Logger.m3676e(Logger.LOG_TAG, "Not authorized to send telemetry events");
                    return DDTError.SEND_SECURITY_EXCEPTION_ERROR;
                }
                dDTErrorM3662a = m3664a(telemetryAgent, event);
                if (dDTErrorM3662a.isError()) {
                    return dDTErrorM3662a;
                }
                z = true;
            }
            if (f2976a != null && event.isDiagnostics()) {
                z2 = true;
            }
            if (z2) {
                dDTErrorM3662a = m3662a(event);
                if (dDTErrorM3662a.isError()) {
                    return dDTErrorM3662a;
                }
                z = true;
            }
            if (!z) {
                Logger.m3678i(Logger.LOG_TAG, "Event was not a valid handled Event: " + DDTError.EVENT_DATA_ERROR.getDescription());
                dDTErrorM3662a = DDTError.EVENT_DATA_ERROR;
            }
            return dDTErrorM3662a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean isTelemetryEnabled() {
        if (f2978c) {
            boolean zM3701c = false;
            if (f2979d == null) {
                Logger.m3678i(Logger.LOG_TAG, "init DDT to query status");
                return false;
            }
            TelemetryAgent telemetryAgent = f2977b == null ? null : f2977b.get(Integer.MAX_VALUE);
            if (telemetryAgent != null) {
                if (!telemetryAgent.m3702d()) {
                    int i = Settings.Secure.getInt(f2979d.getContentResolver(), "bbry_telemetry_consent_accessed", 0);
                    if (AfwHelper.isManagedProfile(f2979d)) {
                        Logger.m3674d(Logger.LOG_TAG, "Checking if telemetry is enabled for a managed profile");
                        if (i == 1) {
                            if (telemetryAgent.m3701c() && telemetryAgent.m3703e()) {
                                zM3701c = true;
                            }
                        } else {
                            zM3701c = telemetryAgent.m3703e();
                        }
                    } else {
                        Logger.m3674d(Logger.LOG_TAG, "Checking if telemetry is enabled for an un-managed profile");
                        zM3701c = telemetryAgent.m3701c();
                    }
                }
            } else {
                Logger.m3676e(Logger.LOG_TAG, "There is no agent for the DEFAULT_USER");
            }
            Logger.m3674d(Logger.LOG_TAG, "Telemetry enabled = " + zM3701c);
            return zM3701c;
        }
        throw new IllegalStateException("API only available for managed telemetry agents");
    }

    public static int isDiagnosticsEnabled() {
        DiagnosticsAgent diagnosticsAgent = f2976a;
        if (diagnosticsAgent == null) {
            return -1;
        }
        return diagnosticsAgent.isDiagnosticsEnabled();
    }
}
