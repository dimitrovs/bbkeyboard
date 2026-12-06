package com.blackberry.inputmethod.p062h;

import android.os.RemoteException;
import android.util.Log;
import com.blackberry.ddt.telemetry.ClientInfo;
import com.blackberry.ddt.telemetry.StructuredEventBuilder;
import com.blackberry.ddt.telemetry.exceptions.EventValidationException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.d */
/* JADX INFO: loaded from: classes.dex */
public class PerfTimerCCLPublisher implements C0935c.a {

    /* JADX INFO: renamed from: a */
    private ClientInfo f4864a;

    public PerfTimerCCLPublisher(String str, String str2) {
        this.f4864a = new ClientInfo(str, str2);
    }

    @Override // com.blackberry.inputmethod.p062h.C0935c.a
    /* JADX INFO: renamed from: a */
    public void mo6089a(String str, long j, long j2, double d, long j3, long j4) {
        StructuredEventBuilder structuredEventBuilder = new StructuredEventBuilder(this.f4864a, "input", "perf_timer");
        structuredEventBuilder.setLabel(str);
        structuredEventBuilder.setAttribute("perf_time", Long.valueOf(j));
        structuredEventBuilder.setAttribute("measurements", Long.valueOf(j2));
        structuredEventBuilder.setAttribute("average", Double.valueOf(d));
        structuredEventBuilder.setAttribute("high", Long.valueOf(j3));
        structuredEventBuilder.setAttribute("low", Long.valueOf(j4));
        try {
            structuredEventBuilder.build().sendEvent();
        } catch (RemoteException e) {
            Log.w("PerfTimerCCLPublisher", "Could not send CCL event", e);
        } catch (EventValidationException e2) {
            Log.w("PerfTimerCCLPublisher", "Invalid CCL event", e2);
        }
    }
}
