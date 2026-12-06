package com.blackberry.inputmethod.languagepack;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.f */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC1090f extends DialogFragment {

    /* JADX INFO: renamed from: a */
    private a f6534a = null;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7665a();
    }

    /* JADX INFO: renamed from: a */
    public void m7737a(a aVar) {
        this.f6534a = aVar;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(R.string.suppress_download_dialog_message).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.languagepack.f.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C1087c.m7703c((Context) DialogFragmentC1090f.this.getActivity(), false);
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.languagepack.f.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C1087c.m7703c((Context) DialogFragmentC1090f.this.getActivity(), true);
            }
        });
        return builder.create();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        a aVar = this.f6534a;
        if (aVar != null) {
            aVar.mo7665a();
            this.f6534a = null;
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f6534a;
        if (aVar != null) {
            aVar.mo7665a();
            this.f6534a = null;
        }
    }
}
