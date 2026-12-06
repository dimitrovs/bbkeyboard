package com.blackberry.ddt.logs;

import android.util.Log;
import com.blackberry.ddt.DiagnosticServiceManager;
import com.blackberry.ddt.IDiagnosticService;
import com.blackberry.ddt.config.ConfigConstants;
import com.blackberry.ddt.config.ConfigJSONConverter;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CsoBugReportTask extends Capturer<String> {

    /* JADX INFO: renamed from: a */
    private static final String f2938a = "com.blackberry.ddt.logs.CsoBugReportTask";

    public CsoBugReportTask(String str) {
        super(str);
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        String[] strArrSplit = this.args.split("/");
        if (strArrSplit.length != 2) {
            Log.e(f2938a, "Incorrect parameters for CSO Bug Report capture.");
            return;
        }
        String str = strArrSplit[0];
        String str2 = strArrSplit[1];
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            Log.e(f2938a, "Incorrect parameters for CSO Bug Report capture.");
        } else if (m3643a(ConfigConstants.CFG_PARAMETER_CSO_INCIDENT_NUMBER, str) && m3643a(ConfigConstants.CFG_PARAMETER_CSO_EMAIL_ADDRESS, str2)) {
            setResult(null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m3643a(String str, String str2) {
        IDiagnosticService diagnosticService = DiagnosticServiceManager.getDiagnosticService();
        if (diagnosticService != null) {
            HashMap map = new HashMap();
            map.put(str, str2);
            try {
                diagnosticService.admin(String.format("configure_set %s", ConfigJSONConverter.getJSONStrForSetParams(map)));
                return true;
            } catch (Exception e) {
                Log.e(f2938a, String.format("Can not turn [%s] feature DDT.", str2), e);
            }
        }
        return false;
    }
}
