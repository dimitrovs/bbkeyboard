package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SessionStartEventBuilder extends EventBuilder {

    /* JADX INFO: renamed from: a */
    private Long f2967a;

    public SessionStartEventBuilder(ClientInfo clientInfo) {
        super(TelemetryConstants.EventType.SESSION_START, clientInfo);
        this.f2967a = null;
    }

    public SessionStartEventBuilder setTimeout(long j) {
        this.f2967a = Long.valueOf(j);
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public SessionStartEventBuilder build() throws EventValidationException {
        super.build();
        Long l = this.f2967a;
        if (l != null && (l.longValue() < 0 || this.f2967a.longValue() > Long.MAX_VALUE)) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: A timeout was set, but the value is negative or over max allowed in event");
            throw new EventValidationException(-7);
        }
        if (this.f2967a != null) {
            this.mEvent.setAttribute(TelemetryConstants.TIMEOUT, this.f2967a);
        }
        Logger.m3674d(Logger.LOG_TAG, "SessionStartEventBuilder  - Completed build");
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(TelemetryConstants.TIMEOUT.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "SessionStartEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
