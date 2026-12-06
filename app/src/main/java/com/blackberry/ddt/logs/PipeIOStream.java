package com.blackberry.ddt.logs;

import java.io.FileNotFoundException;

import android.os.ParcelFileDescriptor;
import com.blackberry.util.C1146b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class PipeIOStream implements Runnable {

    /* JADX INFO: renamed from: a */
    private static final String f2944a = "com.blackberry.ddt.logs.PipeIOStream";

    /* JADX INFO: renamed from: b */
    private ParcelFileDescriptor[] f2945b;

    /* JADX INFO: renamed from: c */
    private FileOutputStream f2946c;

    PipeIOStream(File file) throws FileNotFoundException, IOException {
        this.f2945b = null;
        this.f2946c = null;
        this.f2946c = new FileOutputStream(file);
        this.f2945b = ParcelFileDescriptor.createPipe();
    }

    public ParcelFileDescriptor getParcelFileDescriptor() {
        ParcelFileDescriptor[] parcelFileDescriptorArr = this.f2945b;
        if (parcelFileDescriptorArr != null) {
            return parcelFileDescriptorArr[1];
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.f2945b[0]);
                long j = 0;
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = autoCloseInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    if (this.f2946c != null) {
                        this.f2946c.write(bArr, 0, i);
                    }
                    j += (long) i;
                }
                autoCloseInputStream.close();
                C1146b.m8050a(f2944a, "Total bytes received: " + j);
            } catch (IOException e) {
                C1146b.m8052b(f2944a, "IOException: " + e);
            }
        } finally {
            m3645a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m3645a() {
        FileOutputStream fileOutputStream = this.f2946c;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
                this.f2946c.close();
            } catch (IOException e) {
                C1146b.m8052b(f2944a, e.getMessage());
            }
            this.f2946c = null;
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr = this.f2945b;
        if (parcelFileDescriptorArr != null) {
            try {
                parcelFileDescriptorArr[0].close();
            } catch (IOException e2) {
                C1146b.m8052b(f2944a, e2.getMessage());
            }
            try {
                this.f2945b[1].close();
            } catch (IOException e3) {
                C1146b.m8052b(f2944a, e3.getMessage());
            }
            ParcelFileDescriptor[] parcelFileDescriptorArr2 = this.f2945b;
            parcelFileDescriptorArr2[0] = null;
            parcelFileDescriptorArr2[1] = null;
            this.f2945b = null;
        }
    }
}
