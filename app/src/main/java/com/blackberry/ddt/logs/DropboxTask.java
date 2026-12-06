package com.blackberry.ddt.logs;

import java.io.IOException;

import android.os.DropBoxManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.format.Time;
import android.util.Log;
import com.android.internal.os.IDropBoxManagerService;
import com.blackberry.ddt.config.ConfigConstants;
import com.blackberry.util.C1147c;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class DropboxTask extends Capturer<String> {

    /* JADX INFO: renamed from: a */
    private static final String f2939a = "com.blackberry.ddt.logs.DropboxTask";

    public DropboxTask(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized IDropBoxManagerService m3644a() {
        return IDropBoxManagerService.Stub.asInterface(ServiceManager.getService("dropbox"));
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        Log.d(f2939a, "run task for " + this.schema);
        String[] strArrSplit = this.args.split("/", 2);
        if (strArrSplit.length != 2) {
            Log.e(f2939a, "Incorrect parameters for dropbox capture.");
            return;
        }
        String str = strArrSplit[0];
        String str2 = strArrSplit[1];
        if (str == null || str2 == null || str.isEmpty() || str2.isEmpty()) {
            Log.e(f2939a, "Incorrect parameters for dropbox capture.");
            return;
        }
        String result = "{dropbox://" + str + "/" + str2 + "}";
        setResult(result);
        IDropBoxManagerService iDropBoxManagerService = m3644a();
        if (iDropBoxManagerService == null) {
            Log.e(f2939a, "Can't capture dropbox. DropBoxManagerService is NULL.");
            return;
        }
        String fileName = C1147c.m8058a(this.userDefinedFileName, ConfigConstants.DEFAULT_DDT_DATA_FOLDER + "/logsets_dropbox_" + str + "_" + System.currentTimeMillis() + ".log");
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(fileName);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        if (fileOutputStream == null) {
            Log.e(f2939a, "Can not create file for save dropbox logs.");
            return;
        }
        long j = Long.parseLong(str2);
        Time time = new Time();
        long timeMillis = j > 0 ? j - 1 : 0L;
        try {
            try {
                DropBoxManager.Entry nextEntry;
                while ((nextEntry = iDropBoxManagerService.getNextEntry(str, timeMillis)) != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Tag: ");
                    sb.append(str);
                    sb.append("\n");
                    timeMillis = nextEntry.getTimeMillis();
                    time.set(timeMillis);
                    sb.append("@");
                    sb.append(time.format2445());
                    sb.append("\n");
                    String text = nextEntry.getText(262144);
                    if (text == null) {
                        sb.append("Not text!");
                    } else {
                        sb.append("Text: ");
                        sb.append(text);
                        sb.append("\n");
                        sb.append("==============\n");
                        try {
                            fileOutputStream.write(sb.toString().getBytes());
                            fileOutputStream.flush();
                        } catch (Exception e) {
                            Log.e(f2939a, "Can't write dropbox log to file [" + fileName + "] " + e.getMessage());
                        }
                    }
                    nextEntry.close();
                }
                result = fileName;
            } catch (RemoteException e) {
                Log.e(f2939a, "Error in IDropboxManagerService: ", e);
            } catch (Throwable th) {
                Log.e(f2939a, "Unexpected exception in \"Dropbox logs\" processing: ", th);
            } finally {
                fileOutputStream.close();
            }
        } catch (Exception e) {
            Log.e(f2939a, "Cannot close file for dropbox logs: ", e);
            return;
        }
        setResult(result);
    }
}
