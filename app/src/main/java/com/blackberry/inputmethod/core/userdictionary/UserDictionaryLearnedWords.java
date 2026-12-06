package com.blackberry.inputmethod.core.userdictionary;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.design.widget.Snackbar;
import android.support.v4.content.ContextCompat;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.enterprise.WorkLearnedWords;
import com.blackberry.inputmethod.core.utils.C0877ar;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.util.C1146b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UserDictionaryLearnedWords extends UserDictionaryMultiSelectListFragment {

    /* JADX INFO: renamed from: b */
    private static final String f4394b = "UserDictionaryLearnedWords";

    /* JADX INFO: renamed from: a */
    protected List<String> f4395a;

    /* JADX INFO: renamed from: c */
    private List<String> f4396c;

    /* JADX INFO: renamed from: d */
    private MenuItem f4397d;

    /* JADX INFO: renamed from: e */
    private Snackbar f4398e;

    /* JADX INFO: renamed from: f */
    private final Object f4399f = new Object();

    /* JADX INFO: renamed from: g */
    private NuanceSDK f4400g;

    /* JADX INFO: renamed from: a */
    protected int mo4612a() {
        return R.string.word_list_settings_personal_learned_words_title;
    }

    /* JADX INFO: renamed from: b */
    protected int mo4613b() {
        return R.string.word_list_settings_personal_learned_words_title;
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment
    /* JADX INFO: renamed from: d */
    protected int mo5401d() {
        return R.string.user_dict_settings_learned_words_empty_text;
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment
    /* JADX INFO: renamed from: e */
    protected int mo5402e() {
        return R.string.user_dict_settings_learned_words_explain;
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment
    /* JADX INFO: renamed from: f */
    protected boolean mo5403f() {
        return true;
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment
    /* JADX INFO: renamed from: g */
    protected int mo5404g() {
        return R.menu.user_dictionary_restrict;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (getActivity() == null) {
            return;
        }
        this.f4400g = C0732s.m4875a();
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.add(0, 1, 0, R.string.user_dict_settings_learned_words_clear).setIcon(R.drawable.ic_delete_sweep_white_24dp).setShowAsAction(2);
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        m5421i();
        new AsyncTaskC0848b().execute(new Void[0]);
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            return false;
        }
        m5397m();
        return true;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords$b */
    private class AsyncTaskC0848b extends AsyncTask<Void, Void, Void> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            return null;
        }

        private AsyncTaskC0848b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            UserDictionaryLearnedWords.this.m5400c();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords$a */
    private class AsyncTaskC0847a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: b */
        private final List<String> f4406b;

        /* JADX INFO: renamed from: c */
        private final boolean f4407c;

        AsyncTaskC0847a(List<String> list, boolean z) {
            this.f4406b = list;
            this.f4407c = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            UserDictionaryLearnedWords userDictionaryLearnedWords = UserDictionaryLearnedWords.this;
            boolean z = userDictionaryLearnedWords instanceof WorkLearnedWords;
            synchronized (userDictionaryLearnedWords.f4399f) {
                try {
                    if (z) {
                        UserDictionaryLearnedWords.this.f4400g.deleteWorkDLMWordsExplicitly(new ArrayList<>(this.f4406b));
                    } else {
                        boolean z2 = false;
                        for (String str : this.f4406b) {
                            if (UserDictionaryLearnedWords.this.f4400g.deleteDLMWord(str)) {
                                z2 = true;
                            }
                            if (!z2) {
                                C1146b.m8056d(UserDictionaryLearnedWords.f4394b, "Could not find " + str + " in learned word list");
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            if (UserDictionaryLearnedWords.this.isVisible() && this.f4407c) {
                UserDictionaryLearnedWords.this.m5400c();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m5400c() {
        C0624a.m3831b().m3849a(new C0624a.a() { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords.1
            @Override // com.blackberry.inputmethod.p051b.C0624a.a
            /* JADX INFO: renamed from: a */
            public void mo3866a(List<String> list) {
                UserDictionaryLearnedWords.super.m5417a(list);
                UserDictionaryLearnedWords.this.f4395a = list;
            }
        }, this instanceof WorkLearnedWords);
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment
    /* JADX INFO: renamed from: a */
    protected void mo5399a(List<String> list, MenuItem menuItem) {
        Snackbar snackbar = this.f4398e;
        if (snackbar != null && snackbar.isShown()) {
            if (this.f4397d.getItemId() == R.id.execute_secondary) {
                new AsyncTaskC0847a(this.f4396c, false).execute(new Void[0]);
            }
            m5419b(this.f4396c);
            this.f4396c = C0877ar.m5657a(getListView());
        } else {
            this.f4396c = list;
        }
        this.f4397d = menuItem;
        m5421i();
        m5420c(this.f4396c);
        m5422j();
        m5398n();
    }

    /* JADX INFO: renamed from: m */
    private void m5397m() {
        new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(getActivity())).setMessage(R.string.user_dict_settings_learned_words_clear_confirm).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.user_dict_settings_learned_words_clear_all_confirmation, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                UserDictionaryLearnedWords.this.m5421i();
                UserDictionaryLearnedWords userDictionaryLearnedWords = UserDictionaryLearnedWords.this;
                userDictionaryLearnedWords.new AsyncTaskC0847a(userDictionaryLearnedWords.f4395a, true).execute(new Void[0]);
            }
        }).create().show();
    }

    /* JADX INFO: renamed from: n */
    private void m5398n() {
        String quantityString;
        if (this.f4397d.getItemId() == R.id.execute) {
            quantityString = getActivity().getResources().getQuantityString(R.plurals.user_dict_settings_learned_words_blocked, this.f4396c.size());
        } else {
            quantityString = getActivity().getResources().getQuantityString(R.plurals.user_dict_settings_learned_words_deleted, this.f4396c.size());
        }
        this.f4398e = Snackbar.make(m5424l(), quantityString, 0);
        this.f4398e = this.f4398e.setAction(R.string.user_dict_settings_learned_words_undo, new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserDictionaryLearnedWords.this.m5421i();
                UserDictionaryLearnedWords.this.m5423k();
                UserDictionaryLearnedWords.this.m5422j();
            }
        });
        this.f4398e.setActionTextColor(ContextCompat.getColor(getActivity(), R.color.highlight_color_ics));
        this.f4398e.setCallback(new Snackbar.Callback() { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords.4
            @Override // android.support.design.widget.Snackbar.Callback, android.support.design.widget.BaseTransientBottomBar.BaseCallback
            /* JADX INFO: renamed from: a */
            public void onDismissed(Snackbar snackbar, int i) {
                if (i == 1 || i == 4 || UserDictionaryLearnedWords.this.f4397d.getItemId() != R.id.execute_secondary) {
                    return;
                }
                UserDictionaryLearnedWords userDictionaryLearnedWords = UserDictionaryLearnedWords.this;
                userDictionaryLearnedWords.new AsyncTaskC0847a(userDictionaryLearnedWords.f4396c, true).execute(new Void[0]);
            }
        });
        this.f4398e.show();
    }

    @Override // com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment, android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
