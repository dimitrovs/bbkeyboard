package com.blackberry.inputmethod.core.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionsActivity extends Activity implements ActivityCompat.OnRequestPermissionsResultCallback {

    /* JADX INFO: renamed from: a */
    private int mRequestCode = -1;

    /* JADX INFO: renamed from: a */
    public static void run(Context context, int i, String... strArr) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) PermissionsActivity.class);
        intent.putExtra("requested_permissions", strArr);
        intent.putExtra("request_code", i);
        intent.addFlags(276824064);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mRequestCode = bundle != null ? bundle.getInt("request_code", -1) : -1;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("request_code", this.mRequestCode);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.mRequestCode == -1) {
            Bundle extras = getIntent().getExtras();
            String[] stringArray = extras.getStringArray("requested_permissions");
            this.mRequestCode = extras.getInt("request_code");
            C0721c.m4827a(this, this.mRequestCode, stringArray);
        }
    }

    @Override // android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean zShouldShowRequestPermissionRationale;
        if (Build.VERSION.SDK_INT > 22) {
            zShouldShowRequestPermissionRationale = false;
            for (int i2 = 0; i2 < strArr.length && !zShouldShowRequestPermissionRationale; i2++) {
                zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale(strArr[i2]);
            }
        } else {
            zShouldShowRequestPermissionRationale = false;
        }
        this.mRequestCode = -1;
        C0720b.m4823a(this).m4824a(i, strArr, iArr, zShouldShowRequestPermissionRationale);
        finish();
    }
}
