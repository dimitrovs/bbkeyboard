package com.blackberry.inputmethod.voice;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import android.widget.Button;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class VoiceInputDialog extends Activity {

    /* JADX INFO: renamed from: a */
    public String f6658a;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.voice.VoiceInputDialog$a */
    public enum EnumC1120a {
        CANCEL,
        OK,
        OTHER;


        /* JADX INFO: renamed from: d */
        private static final String f6666d = EnumC1120a.class.getName();

        /* JADX INFO: renamed from: a */
        public void m7912a(Intent intent) {
            intent.putExtra(f6666d, ordinal());
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("explanation_text");
        this.f6658a = intent.getStringExtra("result_receiver");
        if (TextUtils.isEmpty(stringExtra)) {
            m7909a(EnumC1120a.OTHER);
        } else {
            m7911a(stringExtra);
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        m7909a(EnumC1120a.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7909a(EnumC1120a enumC1120a) {
        Intent intent = new Intent(this.f6658a);
        enumC1120a.m7912a(intent);
        LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
        finish();
    }

    /* JADX INFO: renamed from: a */
    private void m7911a(String str) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this, 5).setTitle(R.string.voice_input_manage_language_title).setMessage(str).setPositiveButton(R.string.go_to_settings, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.voice.VoiceInputDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                VoiceInputDialog.this.m7909a(EnumC1120a.OK);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.voice.VoiceInputDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                VoiceInputDialog.this.m7909a(EnumC1120a.CANCEL);
            }
        }).setIcon(R.mipmap.ic_launcher_round).setCancelable(false).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.blackberry.inputmethod.voice.VoiceInputDialog.3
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
}
