package com.blackberry.inputmethod.core.userdictionary;

import android.R;
import android.app.Activity;
import android.app.ListFragment;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.content.ContextCompat;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.TextView;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.utils.C0877ar;
import com.blackberry.inputmethod.p062h.C0940h;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public abstract class UserDictionaryMultiSelectListFragment extends ListFragment {

    /* JADX INFO: renamed from: a */
    private C0852b<String> f4409a;

    /* JADX INFO: renamed from: b */
    private Handler f4410b;

    /* JADX INFO: renamed from: c */
    private CoordinatorLayout f4411c;

    /* JADX INFO: renamed from: a */
    protected abstract int mo4612a();

    /* JADX INFO: renamed from: a */
    abstract void mo5399a(List<String> list, MenuItem menuItem);

    /* JADX INFO: renamed from: b */
    protected abstract int mo4613b();

    /* JADX INFO: renamed from: d */
    abstract int mo5401d();

    /* JADX INFO: renamed from: e */
    abstract int mo5402e();

    /* JADX INFO: renamed from: f */
    abstract boolean mo5403f();

    /* JADX INFO: renamed from: g */
    abstract int mo5404g();

    @Override // android.app.ListFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        ListView listView = (ListView) viewOnCreateView.findViewById(R.id.list);
        ViewGroup viewGroup2 = (ViewGroup) listView.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(listView);
        viewGroup2.removeViewAt(iIndexOfChild);
        this.f4411c = (CoordinatorLayout) layoutInflater.inflate(com.blackberry.keyboard.R.layout.user_dictionary_words_list_fragment, viewGroup, false);
        viewGroup2.addView(this.f4411c, iIndexOfChild, listView.getLayoutParams());
        return viewOnCreateView;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setListShown(false);
        m5415c();
        setHasOptionsMenu(mo5403f());
        Activity activity = getActivity();
        activity.getActionBar().setTitle(getString(mo4612a()));
        View view = getView();
        TextView textView = (TextView) view.findViewById(R.id.empty);
        textView.setText(mo5401d());
        TextView textView2 = new TextView(activity);
        textView2.setText(getString(mo4613b()));
        textView2.setPaddingRelative(getResources().getDimensionPixelSize(com.blackberry.keyboard.R.dimen.settings_subtitle_horizontal_padding), textView2.getPaddingTop(), textView2.getPaddingEnd(), textView2.getPaddingBottom());
        textView2.setTextColor(ContextCompat.getColor(getActivity(), com.blackberry.keyboard.R.color.font_bright_tertiary));
        this.f4409a = new C0852b<>(getActivity());
        ListView listView = getListView();
        listView.addHeaderView(textView2);
        listView.setChoiceMode(3);
        listView.setFastScrollEnabled(true);
        listView.setEmptyView(textView);
        m5414a(listView);
        setListAdapter(this.f4409a);
        ((TextView) view.findViewById(com.blackberry.keyboard.R.id.explanation_text)).setText(getString(mo5402e()));
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.f4410b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5414a(final ListView listView) {
        listView.setMultiChoiceModeListener(new AbsListView.MultiChoiceModeListener() { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment.1
            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.widget.AbsListView.MultiChoiceModeListener
            public void onItemCheckedStateChanged(ActionMode actionMode, int i, long j, boolean z) {
                actionMode.setTitle(UserDictionaryMultiSelectListFragment.this.getString(com.blackberry.keyboard.R.string.user_dict_settings_restricted_words_selection, new Object[]{Integer.valueOf(listView.getCheckedItemCount())}));
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                switch (menuItem.getItemId()) {
                    case com.blackberry.keyboard.R.id.execute /* 2131361972 */:
                    case com.blackberry.keyboard.R.id.execute_secondary /* 2131361973 */:
                        UserDictionaryMultiSelectListFragment.this.mo5399a(C0877ar.m5657a(listView), menuItem);
                        break;
                }
                actionMode.finish();
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                actionMode.getMenuInflater().inflate(UserDictionaryMultiSelectListFragment.this.mo5404g(), menu);
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m5415c() {
        this.f4410b = new Handler(Looper.getMainLooper()) { // from class: com.blackberry.inputmethod.core.userdictionary.UserDictionaryMultiSelectListFragment.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                UserDictionaryMultiSelectListFragment.this.f4409a.m5430a((List) message.obj);
                UserDictionaryMultiSelectListFragment.this.setListShown(true);
            }
        };
    }

    /* JADX INFO: renamed from: i */
    protected void m5421i() {
        setListShown(false);
    }

    /* JADX INFO: renamed from: j */
    protected void m5422j() {
        setListShown(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a */
    public void m5417a(List<String> list) {
        Message message = new Message();
        message.obj = list;
        this.f4410b.sendMessage(message);
    }

    /* JADX INFO: renamed from: b */
    protected void m5419b(List<String> list) {
        this.f4409a.m5433c(list);
    }

    /* JADX INFO: renamed from: c */
    protected void m5420c(List<String> list) {
        this.f4409a.m5432b(list);
    }

    /* JADX INFO: renamed from: k */
    protected void m5423k() {
        this.f4409a.m5431b();
    }

    /* JADX INFO: renamed from: l */
    protected View m5424l() {
        return this.f4411c;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C0940h.m6151b(this);
    }
}
