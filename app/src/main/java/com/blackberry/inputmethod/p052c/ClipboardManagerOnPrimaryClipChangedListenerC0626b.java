package com.blackberry.inputmethod.p052c;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import com.blackberry.inputmethod.keyboard.inputboard.C1004b;
import com.blackberry.keyboard.R;
import com.blackberry.util.C1146b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.c.b */
/* JADX INFO: loaded from: classes.dex */
public class ClipboardManagerOnPrimaryClipChangedListenerC0626b implements ClipboardManager.OnPrimaryClipChangedListener {

    /* JADX INFO: renamed from: a */
    private static final String f3121a = "b";

    /* JADX INFO: renamed from: b */
    private final ClipboardManager f3122b;

    /* JADX INFO: renamed from: e */
    private b f3125e;

    /* JADX INFO: renamed from: h */
    private final Context f3128h;

    /* JADX INFO: renamed from: f */
    private boolean f3126f = false;

    /* JADX INFO: renamed from: i */
    private boolean f3129i = false;

    /* JADX INFO: renamed from: g */
    private int f3127g = 7;

    /* JADX INFO: renamed from: c */
    private final List<a> f3123c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final List<c> f3124d = new ArrayList();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.c.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3888a(ClipData clipData);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.c.b$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3889a();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.c.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final ClipData f3130a;

        /* JADX INFO: renamed from: b */
        public final boolean f3131b;

        a(ClipData clipData, boolean z) {
            this.f3130a = clipData;
            this.f3131b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3131b == aVar.f3131b) {
                ClipData clipData = this.f3130a;
                if (clipData != null) {
                    if (clipData.equals(aVar.f3130a)) {
                        return true;
                    }
                } else if (aVar.f3130a == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            ClipData clipData = this.f3130a;
            return ((clipData != null ? clipData.hashCode() : 0) * 31) + (this.f3131b ? 1 : 0);
        }
    }

    public ClipboardManagerOnPrimaryClipChangedListenerC0626b(Context context) {
        this.f3122b = (ClipboardManager) context.getSystemService("clipboard");
        this.f3122b.addPrimaryClipChangedListener(this);
        this.f3128h = context;
    }

    /* JADX INFO: renamed from: a */
    public List<a> m3879a() {
        return this.f3123c;
    }

    /* JADX INFO: renamed from: a */
    public void m3884a(boolean z) {
        this.f3129i = z;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        ClipData primaryClip = this.f3122b.getPrimaryClip();
        if (primaryClip == null || this.f3129i) {
            return;
        }
        m3868a(primaryClip, false);
    }

    /* JADX INFO: renamed from: a */
    public void m3880a(ClipData clipData) {
        if (this.f3129i) {
            m3868a(clipData, true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m3868a(ClipData clipData, boolean z) {
        if (!this.f3126f) {
            m3870b(clipData, z);
            m3872c();
        }
        this.f3126f = false;
    }

    /* JADX INFO: renamed from: a */
    public void m3883a(c cVar) {
        this.f3124d.add(cVar);
    }

    /* JADX INFO: renamed from: b */
    public void m3887b(c cVar) {
        this.f3124d.remove(cVar);
    }

    /* JADX INFO: renamed from: a */
    public void m3882a(b bVar) {
        this.f3125e = bVar;
    }

    /* JADX INFO: renamed from: c */
    private void m3872c() {
        Iterator<c> it = this.f3124d.iterator();
        while (it.hasNext()) {
            it.next().mo3889a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3886b(ClipData clipData) {
        this.f3126f = true;
        this.f3122b.setPrimaryClip(clipData);
    }

    /* JADX INFO: renamed from: a */
    public void m3881a(a aVar) {
        this.f3123c.remove(aVar);
        if (this.f3123c.size() > 0) {
            String strM6964a = C1004b.a.m6964a(aVar.f3130a);
            String strM6964a2 = C1004b.a.m6964a(this.f3122b.getPrimaryClip());
            if (strM6964a == null || !strM6964a.equals(strM6964a2)) {
                return;
            }
            this.f3122b.setPrimaryClip(this.f3123c.get(0).f3130a);
            return;
        }
        ClipData clipDataNewPlainText = ClipData.newPlainText("", "");
        this.f3126f = true;
        this.f3122b.setPrimaryClip(clipDataNewPlainText);
    }

    /* JADX INFO: renamed from: b */
    private void m3870b(ClipData clipData, boolean z) {
        ClipData.Item itemAt;
        if (clipData == null || (itemAt = clipData.getItemAt(0)) == null || itemAt.getText() == null) {
            return;
        }
        m3875d();
        if (m3876d(clipData)) {
            return;
        }
        int size = this.f3123c.size();
        a aVar = new a(clipData, z);
        if (!m3871b(aVar)) {
            if (size >= this.f3127g) {
                this.f3125e.mo3888a(this.f3123c.remove(size - 1).f3130a);
            }
            m3873c(aVar);
        }
        this.f3126f = false;
    }

    /* JADX INFO: renamed from: b */
    public void m3885b() {
        this.f3122b.removePrimaryClipChangedListener(this);
    }

    /* JADX INFO: renamed from: b */
    private boolean m3871b(a aVar) {
        String strM6964a = C1004b.a.m6964a(aVar.f3130a);
        boolean z = false;
        int i = 0;
        while (i < this.f3123c.size()) {
            String strM6964a2 = C1004b.a.m6964a(this.f3123c.get(i).f3130a);
            if (strM6964a != null && strM6964a2 != null && strM6964a.equals(strM6964a2) && !m3874c(aVar.f3130a)) {
                C1146b.m8050a(f3121a, "Duplicated clip list item: " + strM6964a);
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            m3873c(this.f3123c.remove(i));
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    private void m3873c(a aVar) {
        this.f3123c.add(0, aVar);
    }

    /* JADX INFO: renamed from: d */
    private void m3875d() {
        Iterator<a> it = this.f3123c.iterator();
        while (it.hasNext()) {
            if (m3874c(it.next().f3130a)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m3874c(ClipData clipData) {
        return m3869a(clipData, m3877e());
    }

    /* JADX INFO: renamed from: e */
    private String m3877e() {
        return this.f3128h.getString(R.string.clip_password_keeper_add);
    }

    /* JADX INFO: renamed from: d */
    private boolean m3876d(ClipData clipData) {
        return m3869a(clipData, m3878f());
    }

    /* JADX INFO: renamed from: f */
    private String m3878f() {
        return this.f3128h.getString(R.string.clip_password_keeper_clear);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3869a(ClipData clipData, String str) {
        ClipDescription description;
        return (clipData == null || (description = clipData.getDescription()) == null || !str.equals(description.getLabel())) ? false : true;
    }
}
