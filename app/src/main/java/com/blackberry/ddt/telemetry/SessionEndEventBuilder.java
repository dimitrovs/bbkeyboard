package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SessionEndEventBuilder extends EventBuilder {
    public SessionEndEventBuilder(ClientInfo clientInfo) {
        super(TelemetryConstants.EventType.SESSION_END, clientInfo);
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public SessionEndEventBuilder build() throws EventValidationException {
        super.build();
        Logger.m3674d(Logger.LOG_TAG, "SessionEndEventBuilder  - Completed build");
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List<String> reservedAttributes = super.getReservedAttributes();
        Logger.m3680v(Logger.LOG_TAG, "SessionEndEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + reservedAttributes.size());
        return reservedAttributes;
    }
}
