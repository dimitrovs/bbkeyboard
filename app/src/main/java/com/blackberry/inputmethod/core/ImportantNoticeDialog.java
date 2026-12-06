package com.blackberry.inputmethod.core;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.core.utils.ImportantNoticeUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.k */
/* JADX INFO: loaded from: classes.dex */
public final class ImportantNoticeDialog extends AlertDialog implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final ImportantNoticeDialogListener mListener;

    /* JADX INFO: renamed from: b */
    private final int mNextImportantNoticeVersion;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.k$a */
    public interface ImportantNoticeDialogListener {
        /* JADX INFO: renamed from: c */
        void mo4118c(int i);

        /* JADX INFO: renamed from: d */
        void mo4123d(int i);
    }

    public ImportantNoticeDialog(Context context, ImportantNoticeDialogListener importantNoticeDialogListener) {
        super(DialogUtils.getPlatformDialogThemeContext(context));
        this.mListener = importantNoticeDialogListener;
        this.mNextImportantNoticeVersion = ImportantNoticeUtils.getNextImportantNoticeVersion(context);
        setMessage(ImportantNoticeUtils.m5763e(context));
        setButton(-1, context.getString(R.string.ok), this);
        if (shouldHaveSettingsButton()) {
            setButton(-2, context.getString(com.blackberry.keyboard.R.string.go_to_settings), this);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: renamed from: a */
    private boolean shouldHaveSettingsButton() {
        return this.mNextImportantNoticeVersion == 1;
    }

    /* JADX INFO: renamed from: b */
    private void userAcknowledged() {
        ImportantNoticeUtils.updateLastImportantNoticeVersion(getContext());
        this.mListener.mo4123d(this.mNextImportantNoticeVersion);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (shouldHaveSettingsButton() && i == -2) {
            this.mListener.mo4118c(this.mNextImportantNoticeVersion);
        }
        userAcknowledged();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        userAcknowledged();
    }
}
