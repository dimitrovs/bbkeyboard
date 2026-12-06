package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ActivityPauseEventBuilder extends EventBuilder {

    /* JADX INFO: renamed from: a */
    private String f2955a;

    public ActivityPauseEventBuilder(ClientInfo clientInfo, String str) {
        super(TelemetryConstants.EventType.ACTIVITY_PAUSE, clientInfo);
        this.f2955a = null;
        this.f2955a = str;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public ActivityPauseEventBuilder build() throws EventValidationException {
        super.build();
        String str = this.f2955a;
        if (str != null) {
            setAttribute(TelemetryConstants.ACTIVITY_NAME, str);
        }
        Logger.m3674d(Logger.LOG_TAG, "ActivityPauseEventBuilder  - Completed build");
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(TelemetryConstants.ACTIVITY_NAME.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "ActivityPauseEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
