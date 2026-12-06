package com.blackberry.inputmethod.p060f;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: renamed from: com.blackberry.inputmethod.f.b */
/* JADX INFO: loaded from: classes.dex */
public class C0925b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private static final String f4706a = "b";

    /* JADX INFO: renamed from: b */
    private SettingsValues f4707b;

    /* JADX INFO: renamed from: c */
    private final a f4708c;

    /* JADX INFO: renamed from: d */
    private final SensorManager f4709d;

    /* JADX INFO: renamed from: e */
    private final Sensor f4710e;

    /* JADX INFO: renamed from: f */
    private long f4711f;

    /* JADX INFO: renamed from: g */
    private boolean f4712g;

    /* JADX INFO: renamed from: h */
    private final int[] f4713h = {0, 0, 0, 0};

    /* JADX INFO: renamed from: i */
    private boolean f4714i = false;

    /* JADX INFO: renamed from: j */
    private final float[] f4715j = {0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: k */
    private final float[] f4716k = {0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: l */
    private float f4717l;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.f.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo6033a(int i, int i2, long j);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C0925b(Context context, a aVar) {
        this.f4708c = aVar;
        this.f4709d = (SensorManager) context.getSystemService("sensor");
        this.f4710e = this.f4709d.getDefaultSensor(1);
    }

    /* JADX INFO: renamed from: a */
    public void m6031a() {
        if (this.f4710e == null || this.f4714i) {
            return;
        }
        this.f4707b = Settings.getInstance().getCurrent();
        this.f4714i = this.f4709d.registerListener(this, this.f4710e, 2, 100000);
    }

    /* JADX INFO: renamed from: b */
    public void m6032b() {
        if (this.f4710e == null || !this.f4714i) {
            return;
        }
        this.f4709d.unregisterListener(this);
        this.f4714i = false;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        m6028a(sensorEvent);
        long j = sensorEvent.timestamp / 1000000;
        if (this.f4717l < this.f4707b.f4131bn) {
            if ((this.f4712g || this.f4713h[3] > 0) && this.f4711f + this.f4707b.f4133bp < j) {
                Log.d(f4706a, "Reset - mLastShakeTimestamp=" + this.f4711f + ", resetTimeMs=" + this.f4707b.f4133bp + ", timeStampMillis=" + j);
                m6029c();
                return;
            }
            return;
        }
        if (this.f4711f + this.f4707b.f4132bo > j) {
            return;
        }
        if (C0861ab.m5529a(f4706a, 3)) {
            Log.d(f4706a, String.format("accelX=%f, accelY=%f, accelZ=%f, accelTotal=%f", Float.valueOf(this.f4716k[0]), Float.valueOf(this.f4716k[1]), Float.valueOf(this.f4716k[2]), Float.valueOf(this.f4717l)));
        }
        this.f4711f = j;
        if (this.f4712g) {
            return;
        }
        int iM6030d = m6030d();
        if (Math.abs(this.f4716k[iM6030d]) >= this.f4707b.f4131bn) {
            int[] iArr = this.f4713h;
            iArr[iM6030d] = iArr[iM6030d] + 1;
            this.f4712g = this.f4708c.mo6033a(iM6030d, iArr[iM6030d], sensorEvent.timestamp);
        }
        if (this.f4712g) {
            return;
        }
        int[] iArr2 = this.f4713h;
        iArr2[3] = iArr2[3] + 1;
        this.f4712g = this.f4708c.mo6033a(3, iArr2[3], sensorEvent.timestamp);
    }

    /* JADX INFO: renamed from: c */
    private void m6029c() {
        C0861ab.m5530b(f4706a, "Resetting shake counts");
        int[] iArr = this.f4713h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        this.f4712g = false;
    }

    /* JADX INFO: renamed from: a */
    private void m6028a(SensorEvent sensorEvent) {
        float[] fArr = this.f4715j;
        fArr[0] = (fArr[0] * 0.8f) + (sensorEvent.values[0] * 0.19999999f);
        float[] fArr2 = this.f4715j;
        fArr2[1] = (fArr2[1] * 0.8f) + (sensorEvent.values[1] * 0.19999999f);
        float[] fArr3 = this.f4715j;
        fArr3[2] = (fArr3[2] * 0.8f) + (sensorEvent.values[2] * 0.19999999f);
        this.f4716k[0] = sensorEvent.values[0] - this.f4715j[0];
        this.f4716k[1] = sensorEvent.values[1] - this.f4715j[1];
        this.f4716k[2] = sensorEvent.values[2] - this.f4715j[2];
        float[] fArr4 = this.f4716k;
        this.f4717l = (float) Math.sqrt((fArr4[0] * fArr4[0]) + (fArr4[1] * fArr4[1]) + (fArr4[2] * fArr4[2]));
        if (C0861ab.m5529a(f4706a, 2)) {
            Log.v(f4706a, String.format("eventX=%f, eventY=%f, eventZ=%f", Float.valueOf(sensorEvent.values[0]), Float.valueOf(sensorEvent.values[1]), Float.valueOf(sensorEvent.values[2])));
            Log.v(f4706a, String.format("gravityX=%f, gravityY=%f, gravityZ=%f", Float.valueOf(this.f4715j[0]), Float.valueOf(this.f4715j[1]), Float.valueOf(this.f4715j[2])));
            Log.v(f4706a, String.format("accelX=%f, accelY=%f, accelZ=%f", Float.valueOf(this.f4716k[0]), Float.valueOf(this.f4716k[1]), Float.valueOf(this.f4716k[2])));
            Log.v(f4706a, "Overall acceleration=" + this.f4717l);
        }
    }

    /* JADX INFO: renamed from: d */
    private int m6030d() {
        int i = 0;
        for (int i2 = 1; i2 < 3; i2++) {
            if (Math.abs(this.f4716k[i2]) > Math.abs(this.f4716k[i])) {
                i = i2;
            }
        }
        return i;
    }
}
