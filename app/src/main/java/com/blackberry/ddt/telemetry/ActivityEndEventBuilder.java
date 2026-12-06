package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ActivityEndEventBuilder extends EventBuilder {

    /* JADX INFO: renamed from: a */
    private String f2954a;

    public ActivityEndEventBuilder(ClientInfo clientInfo, String str) {
        super(TelemetryConstants.EventType.ACTIVITY_END, clientInfo);
        this.f2954a = null;
        this.f2954a = str;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public ActivityEndEventBuilder build() throws EventValidationException {
        super.build();
        String str = this.f2954a;
        if (str != null) {
            setAttribute(TelemetryConstants.ACTIVITY_NAME, str);
        }
        Logger.m3674d(Logger.LOG_TAG, "ActivityEndEventBuilder  - Completed build");
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(TelemetryConstants.ACTIVITY_NAME.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "ActivityEndEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
