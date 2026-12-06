package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StructuredEventBuilder extends TimedEventBuilder {
    public static final String ACTION_ATTR = "action";
    public static final String CATEGORY_ATTR = "category";
    public static final String LABEL_ATTR = "label";
    public static final String PROPERTY_ATTR = "property";
    public static final String SOURCE_ATTR = "source";
    public static final String VALUE_ATTR = "value";

    /* JADX INFO: renamed from: a */
    private String f2968a;

    /* JADX INFO: renamed from: b */
    private String f2969b;

    /* JADX INFO: renamed from: c */
    private String f2970c;

    /* JADX INFO: renamed from: d */
    private Object f2971d;
    protected String mAction;
    protected String mCategory;
    protected String mDescription;

    public StructuredEventBuilder(ClientInfo clientInfo, String str, String str2) {
        super(TelemetryConstants.EventType.STRUCTURED, clientInfo);
        this.f2968a = null;
        this.f2969b = null;
        this.f2970c = null;
        this.f2971d = null;
        this.mAction = str2 == null ? "" : str2;
        this.mCategory = str == null ? "" : str;
        this.mDescription = "on" + m3658a(this.mCategory) + m3658a(this.mAction);
    }

    public StructuredEventBuilder setLabel(String str) {
        this.f2968a = str;
        return this;
    }

    public StructuredEventBuilder setSource(String str) {
        this.f2969b = str;
        return this;
    }

    public StructuredEventBuilder setProperty(String str) {
        this.f2970c = str;
        return this;
    }

    public StructuredEventBuilder setValue(double d) {
        this.f2971d = Double.valueOf(d);
        return this;
    }

    public StructuredEventBuilder setValue(int i) {
        this.f2971d = Integer.valueOf(i);
        return this;
    }

    @Override // com.blackberry.ddt.telemetry.TimedEventBuilder, com.blackberry.ddt.telemetry.EventBuilder
    public StructuredEventBuilder build() throws EventValidationException {
        super.build();
        if (this.mAction.isEmpty() || this.mCategory.isEmpty()) {
            Logger.m3676e(Logger.LOG_TAG, "StructedEvent action and category are requried");
            throw new EventValidationException(-5);
        }
        setAttribute(ACTION_ATTR, this.mAction);
        setAttribute(CATEGORY_ATTR, this.mCategory);
        setAttribute(TelemetryConstants.EVENT_DESCRIPTION, this.mDescription);
        String str = this.f2968a;
        if (str != null) {
            setAttribute(LABEL_ATTR, str);
        }
        String str2 = this.f2969b;
        if (str2 != null) {
            setAttribute(SOURCE_ATTR, str2);
        }
        String str3 = this.f2970c;
        if (str3 != null) {
            setAttribute(PROPERTY_ATTR, str3);
        }
        Object obj = this.f2971d;
        if (obj != null) {
            setAttribute("value", obj);
        }
        Logger.m3674d(Logger.LOG_TAG, "StructedEventBuilder  - Completed build");
        return this;
    }

    /* JADX INFO: renamed from: a */
    private String m3658a(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    @Override // com.blackberry.ddt.telemetry.TimedEventBuilder, com.blackberry.ddt.telemetry.EventBuilder
    public List<String> getReservedAttributes() {
        List listAsList = Arrays.asList(ACTION_ATTR.toLowerCase(), CATEGORY_ATTR.toLowerCase(), LABEL_ATTR.toLowerCase(), SOURCE_ATTR.toLowerCase(), PROPERTY_ATTR.toLowerCase(), "value".toLowerCase(), TelemetryConstants.EVENT_DESCRIPTION.toLowerCase());
        List<String> reservedAttributes = super.getReservedAttributes();
        ArrayList arrayList = new ArrayList(listAsList.size() + reservedAttributes.size());
        arrayList.addAll(listAsList);
        arrayList.addAll(reservedAttributes);
        Logger.m3680v(Logger.LOG_TAG, "StructedEventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + arrayList.size());
        return arrayList;
    }
}
