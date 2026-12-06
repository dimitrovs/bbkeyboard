package com.blackberry.ddt.logs;

import android.util.Log;
import com.blackberry.ddt.config.ConfigConstants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class StringMessageCapturer extends Capturer<String> {

    /* JADX INFO: renamed from: a */
    private static final String f2951a = "com.blackberry.ddt.logs.StringMessageCapturer";

    public StringMessageCapturer(String str) {
        super(str);
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        String[] strArrSplit = this.args.split("/", 2);
        String str = strArrSplit[0].split("\\.")[0];
        String str2 = strArrSplit[1];
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            Log.e(f2951a, "Incorrect usage; URI is string://<filename>/<string>");
            return;
        }
        try {
            Date date = new Date();
            str = str + "-" + new SimpleDateFormat("dd-MM-yyyy-hh-mm-ss").format(date) + ".txt";
        } catch (Exception e) {
            Log.e(f2951a, "Error in date format: ", e);
        }
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(ConfigConstants.DEFAULT_STRING_MESSAGE_FOLDER_NAME + File.separator + str);
            bufferedWriter = new BufferedWriter(new FileWriter(file.getAbsoluteFile()));
            bufferedWriter.write(str2);
            setResult(file.getAbsolutePath());
        } catch (IOException e) {
            Log.e(f2951a, "Could not write file: ", e);
        } finally {
            if (bufferedWriter != null) {
                try {
                    bufferedWriter.close();
                } catch (IOException e) {
                    Log.e(f2951a, "Can't close file stream.", e);
                }
            }
        }
    }
}
