package com.blackberry.ddt.logs;

import android.os.Debug;
import android.os.FileUtils;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import com.blackberry.ddt.IDiagnosticsDaemon;
import com.blackberry.util.C1145a;
import com.blackberry.util.C1146b;
import com.blackberry.util.C1147c;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SysTasks {
    public static String LEGACY_FULL_KERNEL_LOG_CMD = "/system/bin/dmesg";
    public static String LEGACY_KERNEL_LOG_CMD = "dmesg";
    public static String LOG_TAG = "com.blackberry.ddt.logs.SysTasks";

    public static class ExecTask extends Capturer<String> {

        /* JADX INFO: renamed from: a */
        private static final String[] f2952a = {"dmesg", "df", "/system/bin/dmesg", "/system/bin/ps", "/system/bin/cat", "/system/bin/top", "bugreport_file_ls"};

        /* JADX INFO: renamed from: b */
        private static final String[] f2953b = {"/system/bin", "/system/xbin"};

        public ExecTask(String str) {
            super(str);
        }

        @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
        public void run() {
            C1146b.m8050a(SysTasks.LOG_TAG, "run task for " + this.schema);
            String str = this.args;
            try {
                if (!super.isArgumentAllowed(f2952a)) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "Command exec://" + this.args + " disallowed");
                    setResult(null);
                    return;
                }
                File fileM8049a = C1145a.m8049a(C1147c.m8058a(this.userDefinedFileName, "exec_" + C1147c.m8057a(str.replace('/', '_')) + ".txt"));
                if (str.equals("bugreport_file_ls")) {
                    m3654a(new FileOutputStream(fileM8049a), new File("/"), f2953b);
                } else {
                    Process processExec = Runtime.getRuntime().exec(str);
                    if (!FileUtils.copyToFile(processExec.getInputStream(), fileM8049a)) {
                        C1146b.m8052b(SysTasks.LOG_TAG, "copy failed!");
                    }
                    processExec.destroy();
                }
                setResult(fileM8049a.getAbsolutePath());
            } catch (Exception e) {
                C1146b.m8053b(SysTasks.LOG_TAG, "unable to perform exec " + str, e.fillInStackTrace());
            }
        }

        /* JADX INFO: renamed from: a */
        private void m3654a(OutputStream outputStream, File file, String[] strArr) {
            try {
                if (strArr == null) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "lsFiles: null file list");
                    return;
                }
                try (BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream)) {
                    for (String str : strArr) {
                        if (str == null || str.isEmpty()) {
                            C1146b.m8050a(SysTasks.LOG_TAG, "lsFiles: Invalid file skipped");
                        } else {
                            Process processStart = new ProcessBuilder(new String[0]).command("ls", "-laR", str).redirectErrorStream(false).directory(file).start();
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(processStart.getInputStream());
                            byte[] bArr = new byte[4094];
                            while (true) {
                                int i = bufferedInputStream.read(bArr);
                                if (i <= -1) {
                                    break;
                                }
                                bufferedOutputStream.write(bArr, 0, i);
                            }
                            bufferedInputStream.close();
                            bufferedOutputStream.flush();
                            processStart.waitFor();
                            processStart.destroy();
                        }
                    }
                    bufferedOutputStream.flush();
                } catch (Exception e) {
                    C1146b.m8053b(SysTasks.LOG_TAG, "lsFiles(): failed to capture ", e);
                }
            } finally {
                try {
                    outputStream.close();
                } catch (Exception e2) {
                    C1146b.m8051a(SysTasks.LOG_TAG, "lsFiles(): can't close output stream", e2);
                }
            }
        }
    }

    public static class DumpsysTask extends Capturer<String> {
        public DumpsysTask(String str) {
            super(str);
        }

        @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
        public void run() {
            String strSubstring;
            C1146b.m8050a(SysTasks.LOG_TAG, "run task for " + this.schema);
            FileOutputStream fileOutputStream = null;
            try {
                int iIndexOf = this.args.indexOf(47);
                if (iIndexOf != -1) {
                    strSubstring = this.args.substring(iIndexOf + 1);
                } else {
                    iIndexOf = this.args.length();
                    strSubstring = "";
                }
                String strSubstring2 = this.args.substring(0, iIndexOf);
                C1146b.m8050a(SysTasks.LOG_TAG, "Service name: " + strSubstring2);
                File fileM8049a = C1145a.m8049a(C1147c.m8058a(this.userDefinedFileName, "dumpsys_" + strSubstring2 + "_" + C1147c.m8057a(strSubstring.replace('/', '_')) + ".txt"));
                fileOutputStream = new FileOutputStream(fileM8049a);
                FileDescriptor fd = fileOutputStream.getFD();
                if (!Debug.dumpService(strSubstring2, fd, SysTasks.m3653b(strSubstring.split("\\s+")))) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "error while performing dumpsys " + strSubstring2);
                }
                fd.sync();
                fileOutputStream.flush();
                fileOutputStream.close();
                setResult(fileM8049a.getAbsolutePath());
            } catch (Exception e) {
                C1146b.m8053b(SysTasks.LOG_TAG, "Unable to perform dumpsys: ", e);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static class LogcatTask extends Capturer<String> {
        public LogcatTask(String str) {
            super(str);
        }

        @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
        public void run() {
            C1146b.m8050a(SysTasks.LOG_TAG, "run task for " + this.schema);
            StringBuilder sb = new StringBuilder();
            String[] strArrSplit = this.args.split("/", 2);
            String strTrim = strArrSplit.length == 2 ? strArrSplit[1].trim() : "";
            String strTrim2 = strArrSplit[0].trim();
            if ("*".equals(strTrim2)) {
                strTrim2 = "all";
            }
            if (strTrim2.isEmpty()) {
                strTrim2 = "default_buffers";
            } else {
                sb.append("-b ");
                sb.append(strTrim2);
            }
            if (!strTrim.isEmpty()) {
                sb.append(" ");
                sb.append(strTrim);
            }
            C1146b.m8050a(SysTasks.LOG_TAG, "logcat params: " + sb.toString());
            try {
                Process processExec = Runtime.getRuntime().exec("logcat -d " + sb.toString());
                StringBuilder sb2 = new StringBuilder("logcat_");
                sb2.append(strTrim2);
                if (!strTrim.isEmpty()) {
                    sb2.append("_");
                    sb2.append(C1147c.m8057a(strTrim));
                }
                sb2.append(".txt");
                File fileM8049a = C1145a.m8049a(C1147c.m8058a(this.userDefinedFileName, sb2.toString()));
                if (!FileUtils.copyToFile(processExec.getInputStream(), fileM8049a)) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "copy failed!");
                }
                processExec.destroy();
                setResult(fileM8049a.getAbsolutePath());
            } catch (Exception e) {
                C1146b.m8052b(SysTasks.LOG_TAG, "unable to exec logcat! " + e.getMessage());
            }
        }
    }

    public static class KerneldumpTask extends Capturer<String> {
        public KerneldumpTask(String str) {
            super(str);
        }

        @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
        public void run() {
            C1146b.m8050a(SysTasks.LOG_TAG, "run task for " + this.schema);
            try {
                IDiagnosticsDaemon iDiagnosticsDaemonAsInterface = IDiagnosticsDaemon.Stub.asInterface(ServiceManager.getService("diagnosticsd"));
                if (iDiagnosticsDaemonAsInterface == null) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "diagnosticsd is not available..");
                    return;
                }
                try {
                    File fileM8049a = C1145a.m8049a(C1147c.m8058a(this.userDefinedFileName, "kerneldump_" + Long.toString(System.currentTimeMillis()) + ".txt"));
                    PipeIOStream pipeIOStream = new PipeIOStream(fileM8049a);
                    Thread thread = new Thread(pipeIOStream);
                    thread.start();
                    ParcelFileDescriptor parcelFileDescriptor = pipeIOStream.getParcelFileDescriptor();
                    if (-1 == iDiagnosticsDaemonAsInterface.dumpKernelLogs(parcelFileDescriptor)) {
                        C1146b.m8052b(SysTasks.LOG_TAG, "Error getting kernel dump logs");
                        parcelFileDescriptor.close();
                    } else {
                        parcelFileDescriptor.close();
                        thread.join();
                        setResult(fileM8049a.getAbsolutePath());
                    }
                } catch (Exception e) {
                    C1146b.m8053b(SysTasks.LOG_TAG, "Error during kernel dump task: ", e);
                }
            } catch (Throwable th) {
                C1146b.m8055c(SysTasks.LOG_TAG, "Error reading data: ", th);
            }
        }
    }

    public static class TcpdumpTask extends Capturer<String> {
        public TcpdumpTask(String str) {
            super(str);
        }

        @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
        public void run() {
            int i;
            C1146b.m8050a(SysTasks.LOG_TAG, "run task for " + this.schema);
            String[] strArrSplit = this.args.split("/");
            if (strArrSplit.length > 0) {
                try {
                    i = Integer.parseInt(strArrSplit[0].trim(), 10);
                    if (i < 10) {
                        i = 10;
                    } else if (i > 180) {
                        i = 180;
                    }
                } catch (Exception e) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "unable to parse interval " + e.getMessage());
                    i = 30;
                }
            } else {
                i = 30;
            }
            try {
                File fileM8049a = C1145a.m8049a(C1147c.m8058a(this.userDefinedFileName, "tcpdump_" + i + ".bin"));
                IDiagnosticsDaemon iDiagnosticsDaemonAsInterface = IDiagnosticsDaemon.Stub.asInterface(ServiceManager.getService("diagnosticsd"));
                if (iDiagnosticsDaemonAsInterface == null) {
                    C1146b.m8052b(SysTasks.LOG_TAG, "diagnosticsd is not available..");
                    return;
                }
                C1146b.m8050a(SysTasks.LOG_TAG, "diagnosticsd daemon instance created");
                int iStartShellLogging = iDiagnosticsDaemonAsInterface.startShellLogging(1, fileM8049a.getAbsolutePath());
                Thread.sleep(i * 1000);
                iDiagnosticsDaemonAsInterface.stopShellLogging(iStartShellLogging);
                setResult(fileM8049a.getAbsolutePath());
            } catch (Throwable th) {
                C1146b.m8055c(SysTasks.LOG_TAG, "unable to exec tcpdump task: ", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String[] m3653b(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new String[0];
        }
        return strArr[0].isEmpty() ? new String[0] : strArr;
    }

    static {
        new DumpsysTask(LogTypeURI.getURI(3));
        new LogcatTask(LogTypeURI.getURI(2));
        new RamdumpTask(LogTypeURI.getURI(5));
        new TcpdumpTask(LogTypeURI.getURI(13));
        new ExecTask(LogTypeURI.getURI(11));
        new KerneldumpTask(LogTypeURI.getURI(14));
        new DropboxTask(LogTypeURI.getURI(4));
        new AppInstallUninstallTask(LogTypeURI.getURI(12));
    }
}
