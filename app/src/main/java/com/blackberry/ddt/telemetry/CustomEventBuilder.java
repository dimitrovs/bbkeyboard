package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomEventBuilder extends TimedEventBuilder {

    /* JADX INFO: renamed from: a */
    private String f2959a;

    public CustomEventBuilder(ClientInfo clientInfo, String str) {
        super(TelemetryConstants.EventType.CUSTOM, clientInfo);
        this.f2959a = null;
        this.f2959a = str;
    }

    @Override // com.blackberry.ddt.telemetry.TimedEventBuilder, com.blackberry.ddt.telemetry.EventBuilder
    public CustomEventBuilder build() throws EventValidationException {
        super.build();
        String str = this.f2959a;
        if (str != null) {
            setAttribute(TelemetryConstants.EVENT_DESCRIPTION, str);
        }
        Logger.m3674d(Logger.LOG_TAG, "CustomEventBuilder  - Completed build");
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.TimedEventBuilder, com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(TelemetryConstants.EVENT_DESCRIPTION.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "CustomEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
