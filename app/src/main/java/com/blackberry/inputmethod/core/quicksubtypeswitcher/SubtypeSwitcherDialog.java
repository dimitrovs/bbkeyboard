package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.ImageButton;
import android.widget.ListView;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.multilanguageinput.C0708c;
import com.blackberry.inputmethod.core.multilanguageinput.C0710e;
import com.blackberry.inputmethod.core.multilanguageinput.C0711f;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.IntentUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class SubtypeSwitcherDialog extends Activity implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    private static final String f3772a = "com.blackberry.inputmethod.core.quicksubtypeswitcher.SubtypeSwitcherDialog";

    /* JADX INFO: renamed from: b */
    private static boolean f3773b = false;

    /* JADX INFO: renamed from: c */
    private RichInputMethodManager f3774c;

    /* JADX INFO: renamed from: d */
    private List<InputMethodSubtype> f3775d;

    /* JADX INFO: renamed from: e */
    private List<C0730c> f3776e;

    /* JADX INFO: renamed from: f */
    private AlertDialog.Builder f3777f;

    /* JADX INFO: renamed from: g */
    private AlertDialog f3778g;

    /* JADX INFO: renamed from: h */
    private AlertDialog f3779h;

    /* JADX INFO: renamed from: i */
    private SubtypeSwitcher f3780i;

    /* JADX INFO: renamed from: j */
    private boolean f3781j = false;

    /* JADX INFO: renamed from: k */
    private boolean f3782k = false;

    /* JADX INFO: renamed from: l */
    private C0710e f3783l = null;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!RichInputMethodManager.m5870b()) {
            RichInputMethodManager.init(this);
        }
        this.f3774c = RichInputMethodManager.getInstance();
        this.f3780i = SubtypeSwitcher.getInstance();
        m4851b();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.f3781j = false;
        if (i == 10 && i2 == -1) {
            this.f3783l = C0708c.m4741a(intent.getStringExtra("fragment_res"));
            List<InputMethodSubtype> listM4860a = QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList();
            InputMethodSubtype inputMethodSubtypeM4756d = this.f3783l.m4756d();
            C0940h.m6146a(getApplicationContext()).m6168b(inputMethodSubtypeM4756d);
            m4847a(listM4860a.indexOf(inputMethodSubtypeM4756d));
            return;
        }
        AlertDialog alertDialog = this.f3778g;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f3782k = false;
            AlertDialog alertDialog2 = this.f3778g;
            this.f3779h = alertDialog2;
            alertDialog2.dismiss();
        }
        m4851b();
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (this.f3781j) {
            return;
        }
        m4847a(-2);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AlertDialog alertDialog = this.f3779h;
        if ((alertDialog == null || !alertDialog.equals(dialogInterface)) && !this.f3781j) {
            m4847a(-1);
        }
        this.f3779h = null;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        m4847a(this.f3776e.get(i).f3801d);
    }

    /* JADX INFO: renamed from: a */
    private void m4847a(int i) {
        Intent intent = new Intent("com.blackberry.quick.subtype.switch.result.receiver");
        intent.putExtra("subtype.switcher.dialog.result", i);
        LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
        m4859a();
    }

    /* JADX INFO: renamed from: a */
    void m4859a() {
        if (this.f3778g != null) {
            if (f3773b) {
                C0861ab.m5527a(f3772a, "Hide Subtype switching menu");
            }
            this.f3778g.dismiss();
        }
        finish();
    }

    /* JADX INFO: renamed from: b */
    private void m4851b() {
        C0729b c0729bM4855e = m4855e();
        int i = c0729bM4855e.f3794a;
        this.f3777f = new AlertDialog.Builder(this, 5);
        View viewInflate = getLayoutInflater().inflate(R.layout.subtype_switcher_title, (ViewGroup) null);
        final ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.subtype_switcher_settings_btn);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.quicksubtypeswitcher.SubtypeSwitcherDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                imageButton.setPressed(true);
                SubtypeSwitcherDialog.this.f3781j = true;
                SubtypeSwitcherDialog.this.startActivityForResult(IntentUtils.getInputLanguageSelectionIntent(RichInputMethodManager.getInstance().getInputMethodIdOfThisIme(), 1073741824), 0);
            }
        });
        this.f3777f.setCustomTitle(viewInflate);
        this.f3777f.setTitle(R.string.subtype_switcher_dialog_header);
        this.f3777f.setCancelable(false);
        this.f3777f.setSingleChoiceItems(c0729bM4855e, i, this);
        this.f3777f.setOnDismissListener(this);
        if (this.f3782k) {
            this.f3777f.setPositiveButton(R.string.combine_subtypes, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.quicksubtypeswitcher.SubtypeSwitcherDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    SubtypeSwitcherDialog.this.m4857g();
                }
            });
        }
        this.f3778g = this.f3777f.create();
        this.f3778g.setCanceledOnTouchOutside(true);
        this.f3778g.getListView().setScrollbarFadingEnabled(false);
        this.f3778g.show();
        if (this.f3776e.size() > 3) {
            int iM4853c = (m4853c() * 2) + m4854d();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(this.f3778g.getWindow().getAttributes());
            layoutParams.height = iM4853c;
            this.f3778g.getWindow().setAttributes(layoutParams);
        }
    }

    /* JADX INFO: renamed from: c */
    private int m4853c() {
        ListView listView = this.f3778g.getListView();
        View view = listView.getAdapter().getView(0, null, listView);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: d */
    private int m4854d() {
        View decorView = this.f3778g.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return decorView.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: e */
    private C0729b m4855e() {
        this.f3775d = QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList();
        this.f3776e = m4856f();
        this.f3783l = m4858a(this.f3776e);
        InputMethodSubtype inputMethodSubtypeM4261j = this.f3780i.m4261j();
        int i = 0;
        if (inputMethodSubtypeM4261j != null) {
            int iIndexOf = this.f3775d.indexOf(inputMethodSubtypeM4261j);
            int i2 = 0;
            while (i < this.f3776e.size()) {
                if (this.f3776e.get(i).f3801d == iIndexOf) {
                    i2 = i;
                }
                i++;
            }
            i = i2;
        }
        return new C0729b(this, R.layout.subtype_switcher_list_view, this.f3776e, i);
    }

    /* JADX INFO: renamed from: f */
    private List<C0730c> m4856f() {
        ArrayList<InputMethodSubtype> arrayListM5894g = this.f3774c.m5894g();
        ArrayList arrayList = new ArrayList();
        for (int size = arrayListM5894g.size() - 1; size >= 0; size--) {
            InputMethodSubtype inputMethodSubtype = arrayListM5894g.get(size);
            if (this.f3775d.contains(inputMethodSubtype) && !inputMethodSubtype.isAuxiliary()) {
                C0730c c0730cM4846a = m4846a(inputMethodSubtype);
                if (!m4850a(arrayList, c0730cM4846a)) {
                    arrayList.add(c0730cM4846a);
                }
            }
        }
        for (InputMethodSubtype inputMethodSubtype2 : this.f3775d) {
            if (!inputMethodSubtype2.isAuxiliary()) {
                C0730c c0730cM4846a2 = m4846a(inputMethodSubtype2);
                if (!m4850a(arrayList, c0730cM4846a2)) {
                    arrayList.add(c0730cM4846a2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private C0730c m4846a(InputMethodSubtype inputMethodSubtype) {
        InputMethodInfo inputMethodInfoOfThisIme = this.f3774c.getInputMethodInfoOfThisIme();
        return new C0730c(inputMethodSubtype.overridesImplicitlyEnabledSubtype() ? null : inputMethodSubtype.getDisplayName(this, inputMethodInfoOfThisIme.getPackageName(), inputMethodInfoOfThisIme.getServiceInfo().applicationInfo), getResources().getString(R.string.ime_name), inputMethodInfoOfThisIme, this.f3775d.indexOf(inputMethodSubtype), inputMethodSubtype.getLocale(), Locale.getDefault().getLanguage());
    }

    /* JADX INFO: renamed from: a */
    private boolean m4850a(List<C0730c> list, C0730c c0730c) {
        Iterator<C0730c> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f3801d == c0730c.f3801d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m4857g() {
        this.f3781j = true;
        Intent intent = new Intent();
        intent.setClass(this, CombineLanguages.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putString("locales", C0708c.m4742a(this.f3783l));
        intent.putExtra("fragment_args", bundle);
        startActivityForResult(intent, 10);
    }

    /* JADX INFO: renamed from: a */
    C0710e m4858a(List<C0730c> list) {
        InputMethodSubtype currentInputMethodSubtype = this.f3774c.getCurrentInputMethodSubtype((InputMethodSubtype) null);
        if (!m4852b(currentInputMethodSubtype)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < list.size(); i++) {
            InputMethodSubtype inputMethodSubtype = this.f3775d.get(list.get(i).f3801d);
            if (m4852b(inputMethodSubtype)) {
                arrayList.add(new C0711f(inputMethodSubtype.getLocale()));
                if (arrayList.size() >= 2) {
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        this.f3782k = true;
        return new C0710e(new C0711f(currentInputMethodSubtype.getLocale()), arrayList, SubtypeLocaleUtils.m5628e(currentInputMethodSubtype));
    }

    /* JADX INFO: renamed from: b */
    private boolean m4852b(InputMethodSubtype inputMethodSubtype) {
        return (!InputMethodSubtypeCompatUtils.isAsciiCapable(inputMethodSubtype) || C0859a.isAdditionalSubtype(inputMethodSubtype) || inputMethodSubtype.getLocale().equals("zz")) ? false : true;
    }

    @UsedForTesting
    public void setClassesForTest(RichInputMethodManager richInputMethodManager, List<InputMethodSubtype> list) {
        this.f3774c = richInputMethodManager;
        this.f3775d = list;
    }
}
