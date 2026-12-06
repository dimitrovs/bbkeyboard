package com.blackberry.ddt.telemetry;

import android.os.SystemClock;
import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimedEventBuilder extends EventBuilder {
    public static final String EVENT_DURATION_ATTR = "eventDuration";
    public static final String EVENT_END_ATTR = "eventEnd";
    public static final String EVENT_START_ATTR = "eventStart";
    protected long mElapsedTime;
    protected long mEndTime;
    protected long mIntermediateStartTime;
    protected long mStartTime;
    protected boolean mStopped;

    protected TimedEventBuilder(TelemetryConstants.EventType eventType, ClientInfo clientInfo) {
        super(eventType, clientInfo);
        this.mStartTime = -1L;
        this.mEndTime = -1L;
        this.mIntermediateStartTime = -1L;
        this.mElapsedTime = 0L;
        this.mStopped = true;
    }

    public final TimedEventBuilder startTiming() {
        if (!this.mStopped) {
            return this;
        }
        if (this.mStartTime == -1) {
            this.mStartTime = SystemClock.elapsedRealtime();
        } else {
            this.mIntermediateStartTime = SystemClock.elapsedRealtime();
        }
        this.mStopped = false;
        return this;
    }

    public final TimedEventBuilder stopTiming() {
        if (this.mStopped) {
            return this;
        }
        this.mEndTime = SystemClock.elapsedRealtime();
        m3660a();
        this.mStopped = true;
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public TimedEventBuilder build() throws EventValidationException {
        super.build();
        if (this.mStartTime != -1) {
            if (!this.mStopped) {
                this.mEndTime = SystemClock.elapsedRealtime();
                m3660a();
            }
            this.mEvent.setAttribute(EVENT_START_ATTR, Long.valueOf(this.mStartTime));
            this.mEvent.setAttribute(EVENT_END_ATTR, Long.valueOf(this.mEndTime));
            this.mEvent.setAttribute(EVENT_DURATION_ATTR, Long.valueOf(this.mElapsedTime));
        }
        Logger.m3674d(Logger.LOG_TAG, "TimedEventBuilder  - Completed build");
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m3660a() {
        long j = this.mIntermediateStartTime;
        if (j != -1) {
            this.mElapsedTime += this.mEndTime - j;
            return;
        }
        long j2 = this.mStartTime;
        if (j2 != -1) {
            this.mElapsedTime += this.mEndTime - j2;
        }
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(EVENT_START_ATTR.toLowerCase(), EVENT_END_ATTR.toLowerCase(), EVENT_DURATION_ATTR.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "TimedEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
