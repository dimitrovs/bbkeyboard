package com.blackberry.inputmethod.languagepack;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0900t;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadOverMeteredDialog extends Activity implements DialogFragmentC1090f.a {

    /* JADX INFO: renamed from: a */
    private Locale f6508a;

    @Override // android.app.Activity
    protected void onResume() {
        Log.i("DOMD", "onResume");
        super.onResume();
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("locale");
        long intExtra = intent.getIntExtra("size", 0);
        setContentView(R.layout.download);
        setTexts(stringExtra, intExtra);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    /* JADX INFO: renamed from: a */
    private void setTexts(String str, long j) {
        if (C0900t.m5757a()) {
            ((Button) findViewById(R.id.wifi_only_button)).setVisibility(8);
        } else {
            ((Button) findViewById(R.id.deny_button)).setVisibility(8);
            ((CheckBox) findViewById(R.id.wifi_only_checkbox)).setVisibility(8);
        }
        String string = getString(R.string.should_download_over_metered_prompt);
        this.f6508a = C0860aa.m5507a(str);
        Locale locale = this.f6508a;
        ((TextView) findViewById(R.id.download_prompt)).setText(Html.fromHtml(String.format(string, locale == null ? "" : locale.getDisplayName(), Float.valueOf(j / 1048576.0f))));
    }

    public void onClickDeny(View view) {
        int iM7664b;
        Log.i("DOMD", "onClickDeny");
        boolean z = false;
        C1087c.m7693a((Context) this, false);
        C1087c.m7700b((Context) this, false);
        if (C0900t.m5757a() && (iM7664b = m7664b()) > 0 && iM7664b % 3 == 0) {
            DialogFragmentC1090f dialogFragmentC1090f = new DialogFragmentC1090f();
            dialogFragmentC1090f.m7737a(this);
            dialogFragmentC1090f.show(getFragmentManager(), "SuppressDownloadDialog");
            z = true;
        }
        if (z) {
            return;
        }
        finish();
    }

    public void onClickDownload(View view) {
        boolean zIsChecked = true;
        C1087c.m7693a((Context) this, true);
        if (C0900t.m5757a()) {
            zIsChecked = ((CheckBox) findViewById(R.id.wifi_only_checkbox)).isChecked();
            Log.i("DOMD", "onClickDownload, allowWifi=" + zIsChecked);
        }
        C1087c.m7700b(this, zIsChecked);
        C1087c.m7697a(this, this.f6508a);
        finish();
    }

    public void onClickAllowWifiOnly(View view) {
        Log.i("DOMD", "onClickAllowWifiOnly");
        C1087c.m7693a((Context) this, false);
        C1087c.m7700b((Context) this, true);
        C1087c.m7697a(this, this.f6508a);
        finish();
    }

    /* JADX INFO: renamed from: b */
    private int m7664b() {
        SharedPreferences sharedPreferencesM7666a = C1085a.m7666a(this);
        int iMin = Math.min(sharedPreferencesM7666a.getInt("downloadOverMeteredDialogDenied", 0) + 1, 1000);
        sharedPreferencesM7666a.edit().putInt("downloadOverMeteredDialogDenied", iMin).apply();
        return iMin;
    }

    @Override // com.blackberry.inputmethod.languagepack.DialogFragmentC1090f.a
    /* JADX INFO: renamed from: a */
    public void mo7665a() {
        finish();
    }
}
