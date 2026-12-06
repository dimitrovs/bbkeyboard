package com.blackberry.ddt;

import android.os.ParcelFileDescriptor;
import com.blackberry.util.C1146b;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class RealtimeCrashDebugger implements Runnable {

    /* JADX INFO: renamed from: e */
    private static final String f2919e = "com.blackberry.ddt.RealtimeCrashDebugger";

    /* JADX INFO: renamed from: a */
    ParcelFileDescriptor[] f2920a;

    /* JADX INFO: renamed from: b */
    PipedOutputStream f2921b = new PipedOutputStream();

    /* JADX INFO: renamed from: c */
    PipedInputStream mInputStream = new PipedInputStream(this.f2921b);

    /* JADX INFO: renamed from: d */
    long f2923d = 0;

    public RealtimeCrashDebugger() throws IOException {
        this.f2920a = null;
        this.f2920a = ParcelFileDescriptor.createPipe();
    }

    public InputStream getInputStream() {
        return this.mInputStream;
    }

    public ParcelFileDescriptor getParcelFileDescriptor() {
        ParcelFileDescriptor[] parcelFileDescriptorArr = this.f2920a;
        if (parcelFileDescriptorArr != null) {
            return parcelFileDescriptorArr[1];
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.f2920a[0]);
                Throwable th = null;
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = autoCloseInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        this.f2921b.write(bArr, 0, i);
                        this.f2923d += (long) i;
                    }
                    autoCloseInputStream.close();
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            autoCloseInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    } else {
                        autoCloseInputStream.close();
                    }
                    throw th2;
                }
            } catch (IOException e) {
                C1146b.m8053b(f2919e, "Can not wrap client RAW data via Output stream", e);
            }
            m3636a();
        } catch (Throwable th4) {
            m3636a();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m3636a() {
        C1146b.m8050a(f2919e, "destroy() invoked...");
        PipedOutputStream pipedOutputStream = this.f2921b;
        if (pipedOutputStream != null) {
            try {
                pipedOutputStream.flush();
                this.f2921b.close();
                C1146b.m8050a(f2919e, "totalBytesSend: " + this.f2923d);
            } catch (IOException e) {
                C1146b.m8052b(f2919e, e.getMessage());
            }
            this.f2921b = null;
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr = this.f2920a;
        if (parcelFileDescriptorArr != null) {
            try {
                parcelFileDescriptorArr[0].close();
            } catch (IOException e2) {
                C1146b.m8052b(f2919e, e2.getMessage());
            }
            try {
                this.f2920a[1].close();
            } catch (IOException e3) {
                C1146b.m8052b(f2919e, e3.getMessage());
            }
            ParcelFileDescriptor[] parcelFileDescriptorArr2 = this.f2920a;
            parcelFileDescriptorArr2[0] = null;
            parcelFileDescriptorArr2[1] = null;
            this.f2920a = null;
        }
        System.gc();
    }
}
