package com.blackberry.inputmethod.core.permissions;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import android.widget.Button;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class RationaleDialog extends Activity {

    /* JADX INFO: renamed from: a */
    public String f3726a;

    /* JADX INFO: renamed from: b */
    public String f3727b;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.RationaleDialog$a */
    public enum EnumC0718a {
        ASK,
        DENY,
        BLOCKED,
        OTHER;


        /* JADX INFO: renamed from: e */
        private static final String f3736e = EnumC0718a.class.getName();

        /* JADX INFO: renamed from: a */
        public void m4815a(Intent intent) {
            intent.putExtra(f3736e, ordinal());
        }

        /* JADX INFO: renamed from: b */
        public static EnumC0718a m4814b(Intent intent) {
            if (!intent.hasExtra(f3736e)) {
                throw new IllegalStateException();
            }
            return values()[intent.getIntExtra(f3736e, -1)];
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("explanation_text");
        this.f3726a = intent.getStringExtra("permission");
        this.f3727b = intent.getStringExtra("result_receiver");
        if (TextUtils.isEmpty(stringExtra)) {
            C0861ab.m5534e("RationaleDialog", "Tried to create a rationale dialog with an empty message");
            m4810a(EnumC0718a.DENY);
            return;
        }
        if (TextUtils.isEmpty(this.f3726a)) {
            C0861ab.m5534e("RationaleDialog", "Tried to create a rationale dialog without specifying the permission");
            m4810a(EnumC0718a.DENY);
        } else if (TextUtils.isEmpty(this.f3727b)) {
            C0861ab.m5534e("RationaleDialog", "Tried to create a rationale dialog with an invalid result receiver");
            m4810a(EnumC0718a.DENY);
        } else if (m4813a()) {
            m4812a(stringExtra);
        } else {
            m4810a(EnumC0718a.BLOCKED);
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        m4810a(EnumC0718a.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m4810a(EnumC0718a enumC0718a) {
        Intent intent = new Intent(this.f3727b);
        enumC0718a.m4815a(intent);
        intent.putExtra("permission", this.f3726a);
        LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
        finish();
    }

    /* JADX INFO: renamed from: a */
    private void m4812a(String str) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this, 5).setTitle(R.string.rationale_dialog_header).setMessage(str).setPositiveButton(R.string.ask_for_permission, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.permissions.RationaleDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RationaleDialog.this.m4810a(EnumC0718a.ASK);
            }
        }).setNegativeButton(R.string.deny, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.permissions.RationaleDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RationaleDialog.this.m4810a(EnumC0718a.DENY);
            }
        }).setIcon(R.mipmap.ic_launcher_round).setCancelable(false).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.blackberry.inputmethod.core.permissions.RationaleDialog.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                alertDialogCreate.getButton(-2).clearFocus();
                Button button = alertDialogCreate.getButton(-1);
                button.setFocusable(true);
                button.setFocusableInTouchMode(true);
                button.requestFocus();
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: a */
    private boolean m4813a() {
        return !PreferenceManager.getDefaultSharedPreferences(getApplicationContext()).getBoolean(this.f3726a, false) || C0721c.m4830a(this, this.f3726a);
    }
}
