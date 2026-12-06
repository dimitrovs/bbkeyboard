package com.blackberry.ddt;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.text.format.Time;
import android.util.Log;
import com.blackberry.ddt.logs.LogType;
import com.blackberry.ddt.logs.LogTypeURI;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CrashReporter implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private static final String f2893a = "com.blackberry.ddt.CrashReporter";

    /* JADX INFO: renamed from: i */
    private static final Object f2894i = new Object();

    /* JADX INFO: renamed from: j */
    private static final ExceptionHandlerInitializer f2895j = new ExceptionHandlerInitializer() { // from class: com.blackberry.ddt.CrashReporter.1
        @Override // com.blackberry.ddt.ExceptionHandlerInitializer
        public void initializeExceptionHandler(CrashReporter crashReporter) {
        }
    };

    /* JADX INFO: renamed from: l */
    private static final FilenameFilter f2896l = new FilenameFilter() { // from class: com.blackberry.ddt.CrashReporter.2
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str == null || str.isEmpty()) {
                return false;
            }
            return str.startsWith("crash_report");
        }
    };

    /* JADX INFO: renamed from: d */
    private final Application f2899d;

    /* JADX INFO: renamed from: f */
    private final Thread.UncaughtExceptionHandler f2901f;

    /* JADX INFO: renamed from: g */
    private Thread f2902g;

    /* JADX INFO: renamed from: h */
    private Throwable f2903h;

    /* JADX INFO: renamed from: b */
    private final Map<String, String> f2897b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, String> f2898c = new LinkedHashMap();

    /* JADX INFO: renamed from: k */
    private volatile ExceptionHandlerInitializer f2904k = f2895j;

    /* JADX INFO: renamed from: e */
    private Time f2900e = new Time();

    public CrashReporter(Application application) {
        this.f2899d = application;
        this.f2900e.setToNow();
        this.f2901f = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        m3634h();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            m3627a(thread, th);
        } catch (Throwable unused) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2901f;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    public void setExceptionHandlerInitializer(ExceptionHandlerInitializer exceptionHandlerInitializer) {
        if (exceptionHandlerInitializer == null) {
            exceptionHandlerInitializer = f2895j;
        }
        this.f2904k = exceptionHandlerInitializer;
    }

    public String putCustomData(String str, String str2) {
        return this.f2897b.put(str, str2);
    }

    public String removeCustomData(String str) {
        return this.f2897b.remove(str);
    }

    public void clearCustomData() {
        this.f2897b.clear();
    }

    public String getCustomData(String str) {
        return this.f2897b.get(str);
    }

    /* JADX INFO: renamed from: a */
    private void m3627a(Thread thread, Throwable th) {
        Log.d(f2893a, "handleException(Thread t, Throwable ex) invoked...");
        try {
            this.f2904k.initializeExceptionHandler(this);
        } catch (Exception unused) {
            Log.e(f2893a, "Failed to initlize " + this.f2904k + " from #handleException");
        }
        this.f2902g = thread;
        this.f2903h = th;
        m3632f();
        String strM3631e = m3631e();
        Log.d(f2893a, "report saved. crashFileName = " + strM3631e);
        try {
            m3626a(strM3631e);
            m3634h();
        } catch (Throwable th2) {
            Log.d(f2893a, "Can't send crash file to DDT. It will be try later. " + th2.getMessage());
        }
        m3630d();
    }

    /* JADX INFO: renamed from: d */
    private void m3630d() {
        synchronized (f2894i) {
            Log.d(f2893a, "closeApplication() invoked...");
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            this.f2899d.startActivity(intent);
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: renamed from: e */
    private String m3631e() {
        Log.d(f2893a, "saveReport() invoked ...");
        String str = "crash_report_" + this.f2899d.getPackageName() + "_" + System.currentTimeMillis() + ".log";
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = this.f2899d.openFileOutput(str, 0);
            for (String str2 : this.f2898c.keySet()) {
                fileOutputStream.write(String.format("\n*******************\n%s\n*******************\n", str2).getBytes());
                String str3 = this.f2898c.get(str2);
                if (str3 == null || str3.isEmpty()) {
                    fileOutputStream.write("Value is EMPTY".getBytes());
                } else {
                    fileOutputStream.write(str3.getBytes());
                }
            }
            return str;
        } catch (Exception e) {
            Log.e(f2893a, "Can't save crash report file: " + e.getMessage());
            return null;
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException e) {
                    Log.e(f2893a, "Can't close file stream.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m3626a(String str) {
        synchronized (f2894i) {
            if (str != null && !str.isEmpty() && str.startsWith("crash_report")) {
                Log.d(f2893a, "sendReport() invoked...");
                boolean sent = false;
                boolean serviceFailed = false;
                try {
                    FileInputStream fileInputStream = this.f2899d.openFileInput(str);
                    DiagnosticServiceManager diagnosticServiceManager = new DiagnosticServiceManager(this.f2899d);
                    try {
                        long eventId = DiagnosticServiceManager.sendEvent(257, null, "['" + LogTypeURI.getURI(LogType.USR_CRASH) + "://" + this.f2899d.getPackageName() + "/" + str + "']");
                        Log.d(f2893a, "eventId = " + eventId);
                        if (eventId != -1) {
                            ParcelFileDescriptor.AutoCloseOutputStream outputStream = null;
                            try {
                                ParcelFileDescriptor fd = diagnosticServiceManager.open(eventId, str, "plain/text");
                                Log.d(f2893a, "ParcelFileDescriptor fd = " + fd);
                                if (fd != null) {
                                    outputStream = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                                    byte[] bArr = new byte[2048];
                                    int i;
                                    while ((i = fileInputStream.read(bArr)) != -1) {
                                        outputStream.write(bArr, 0, i);
                                    }
                                    outputStream.flush();
                                    sent = true;
                                    Log.d(f2893a, " completed save data to DS via fd: " + fd);
                                }
                            } catch (RemoteException | IOException e) {
                                Log.e(f2893a, "Can not send crash log via open() API", e);
                            } finally {
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e) {
                                        Log.e(f2893a, "Can not close outFD object.", e);
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException e) {
                        Log.e(f2893a, "Can not send event to DiagnosticsService: " + e.getMessage());
                        serviceFailed = true;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e) {
                                Log.e(f2893a, "Can not close inputStream for file: " + str, e);
                            }
                        }
                    }
                    if (!serviceFailed) {
                        if (sent) {
                            Log.d(f2893a, "try to remove file: " + str);
                            this.f2899d.deleteFile(str);
                        }
                        return;
                    }
                } catch (FileNotFoundException unused) {
                    Log.e(f2893a, String.format("File [%s] doesn't exist.", str));
                    return;
                } catch (Exception e) {
                    Log.e(f2893a, "Unexpected exception: " + e.getMessage());
                    return;
                }
            }
            Log.e(f2893a, "Can't send file to DS. [fileName]: " + str);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m3632f() {
        Log.d(f2893a, "generateCrashReport() invoked...");
        this.f2898c.clear();
        Time time = new Time();
        time.setToNow();
        this.f2898c.put("START_COLLECT_TIME", this.f2900e.format3339(false));
        this.f2898c.put("FINGERPRINT", Build.FINGERPRINT);
        this.f2898c.put("REPORT_TIME", time.format3339(false));
        this.f2898c.put("STACK_TRACE", m3624a(this.f2903h));
        this.f2898c.put("THREAD_INFO", m3623a(this.f2902g));
        this.f2898c.put("CUSTOM_DATA", m3633g());
    }

    /* JADX INFO: renamed from: g */
    private String m3633g() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f2897b.keySet()) {
            String strReplaceAll = this.f2897b.get(str);
            sb.append(str);
            sb.append(" = ");
            if (strReplaceAll != null) {
                strReplaceAll = strReplaceAll.replaceAll("\n", "\\\\n");
            }
            sb.append(strReplaceAll);
            sb.append("\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m3623a(Thread thread) {
        StringBuilder sb = new StringBuilder();
        if (thread != null) {
            sb.append("id=");
            sb.append(thread.getId());
            sb.append("\n");
            sb.append("name=");
            sb.append(thread.getName());
            sb.append("\n");
            sb.append("priority=");
            sb.append(thread.getPriority());
            sb.append("\n");
            if (thread.getThreadGroup() != null) {
                sb.append("groupName=");
                sb.append(thread.getThreadGroup().getName());
                sb.append("\n");
            }
        } else {
            sb.append("No broken thread, this might be a silent exception.");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m3624a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        while (th != null) {
            th.printStackTrace(printWriter);
            th = th.getCause();
        }
        String string = stringWriter.toString();
        printWriter.close();
        return string;
    }

    /* JADX INFO: renamed from: h */
    private void m3634h() {
        new Thread(new Runnable() { // from class: com.blackberry.ddt.CrashReporter.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (CrashReporter.f2894i) {
                    String[] list = CrashReporter.this.f2899d.getFilesDir().list(CrashReporter.f2896l);
                    if (list != null && list.length > 0) {
                        for (String str : list) {
                            Log.d(CrashReporter.f2893a, "checkAndSendReports() try to send file: " + str);
                            CrashReporter.this.m3626a(str);
                        }
                    }
                }
            }
        }).start();
    }
}
