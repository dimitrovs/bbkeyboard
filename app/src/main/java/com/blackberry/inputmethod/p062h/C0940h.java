package com.blackberry.inputmethod.p062h;

import android.app.Fragment;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.preference.PreferenceFragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.ddt.telemetry.ClientInfo;
import com.blackberry.ddt.telemetry.StructuredEventBuilder;
import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.DDT;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.settings.C0807g;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0896p;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.h */
/* JADX INFO: loaded from: classes.dex */
public class C0940h {

    /* JADX INFO: renamed from: a */
    static final String f4895a = "h";

    /* JADX INFO: renamed from: c */
    private static final Set<String> f4896c = new HashSet<String>() { // from class: com.blackberry.inputmethod.h.h.1
        {
            add("pref_key_preview_popup_dismiss_delay");
            add("pref_currency_key");
            add("emoji_recent_keys");
            add("control_mode");
            add("pref_currency_key");
            add("pref_show_on_keypress_mode");
            add("shake_x_action");
            add("shake_y_action");
            add("shake_z_action");
            add("shake_fallback_action");
            add("slideboard_numeric_location");
            add("slideboard_quick_phrases_location");
            add("voice_input_language_list");
        }
    };

    /* JADX INFO: renamed from: d */
    private static C0940h f4897d;

    /* JADX INFO: renamed from: b */
    private String f4898b;

    /* JADX INFO: renamed from: e */
    private a mListenerForTest;

    /* JADX INFO: renamed from: f */
    private final Context f4900f;

    /* JADX INFO: renamed from: g */
    private final SharedPrefsTelemetry f4901g;

    /* JADX INFO: renamed from: h */
    private final ClientInfo f4902h;

    /* JADX INFO: renamed from: i */
    private final C0938f f4903i;

    /* JADX INFO: renamed from: j */
    private String f4904j;

    /* JADX INFO: renamed from: k */
    private b f4905k;

    /* JADX INFO: renamed from: l */
    private String f4906l;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m6171a(String str, String str2, Map<String, ?> map);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.h$b */
    public enum b {
        ALPHABET("alphabet"),
        VKB_SYMBOLS("vkbSymbols"),
        EMOJI("emoji"),
        PKB_SYMBOLS("pkbSymbols"),
        UNIFIED_INPUT_MENU("uim");


        /* JADX INFO: renamed from: f */
        private final String f4942f;

        b(String str) {
            this.f4942f = str;
        }

        /* JADX INFO: renamed from: a */
        public String m6172a() {
            return this.f4942f;
        }
    }

    public C0940h(Context context) {
        this(context, new C0938f());
    }

    public C0940h(Context context, C0938f c0938f) {
        this.f4900f = context;
        this.f4902h = new ClientInfo("com.blackberry.keyboard", m6150b(context));
        this.f4901g = new SharedPrefsTelemetry(this, f4896c);
        this.f4901g.m6142a();
        this.f4903i = c0938f;
    }

    /* JADX INFO: renamed from: a */
    public void m6166a(String str, String str2, Map<String, ?> map) {
        StructuredEventBuilder structuredEventBuilder = new StructuredEventBuilder(this.f4902h, str, str2);
        if (map != null) {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                structuredEventBuilder.setAttribute(entry.getKey(), entry.getValue());
            }
        }
        m6161a(structuredEventBuilder);
        if (this.mListenerForTest != null) {
            if (map == null) {
                map = new HashMap<>();
            }
            this.mListenerForTest.m6171a(str, str2, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6148a(Fragment fragment) {
        if (C0896p.m5750b()) {
            return;
        }
        C0940h c0940hM6146a = m6146a(fragment.getActivity().getApplicationContext());
        StructuredEventBuilder structuredEventBuilder = new StructuredEventBuilder(c0940hM6146a.f4902h, "fragment", "paused");
        structuredEventBuilder.setSource(fragment.getClass().getName());
        structuredEventBuilder.setAttribute("id", c0940hM6146a.f4900f.getResources().getResourceName(fragment.getId()));
        structuredEventBuilder.setAttribute("PreferenceFragment", Boolean.valueOf(fragment instanceof PreferenceFragment));
        c0940hM6146a.m6161a(structuredEventBuilder);
    }

    /* JADX INFO: renamed from: b */
    public static void m6151b(Fragment fragment) {
        if (C0896p.m5750b()) {
            return;
        }
        C0940h c0940hM6146a = m6146a(fragment.getActivity().getApplicationContext());
        StructuredEventBuilder structuredEventBuilder = new StructuredEventBuilder(c0940hM6146a.f4902h, "fragment", "resumed");
        structuredEventBuilder.setSource(fragment.getClass().getName());
        structuredEventBuilder.setAttribute("id", c0940hM6146a.f4900f.getResources().getResourceName(fragment.getId()));
        structuredEventBuilder.setAttribute("PreferenceFragment", Boolean.valueOf(fragment instanceof PreferenceFragment));
        c0940hM6146a.m6161a(structuredEventBuilder);
    }

    /* JADX INFO: renamed from: a */
    public Context m6155a() {
        return this.f4900f;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C0940h m6146a(Context context) {
        if (context != context.getApplicationContext()) {
            throw new IllegalArgumentException("Application context required.");
        }
        if (f4897d == null) {
            DDT.init(context);
            f4897d = new C0940h(context);
            f4897d.f4901g.m6145c();
        }
        return f4897d;
    }

    /* JADX INFO: renamed from: b */
    public C0938f m6167b() {
        return this.f4903i;
    }

    /* JADX INFO: renamed from: b */
    static String m6150b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "err";
        }
    }

    @UsedForTesting
    public void fini() {
        this.f4901g.m6144b();
    }

    /* JADX INFO: renamed from: a */
    public void m6159a(InputMethodSubtype inputMethodSubtype) {
        final String strM5502a = C0859a.m5502a(inputMethodSubtype);
        if (TextUtils.equals(strM5502a, this.f4904j)) {
            return;
        }
        m6166a("input", "currentInputMethodSubtypeChanged", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.3
            {
                put("subtype", strM5502a);
                put("subtype_old", C0940h.this.f4904j);
            }
        });
        this.f4904j = strM5502a;
        m6167b().m6106a(inputMethodSubtype);
    }

    /* JADX INFO: renamed from: c */
    public void m6170c() {
        m6154d();
    }

    /* JADX INFO: renamed from: a */
    public void m6165a(String str, final String str2, final int i, final int i2) {
        m6166a("hint", str, new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.4
            {
                put("id", str2);
                put("fireCount", Integer.toString(i));
                put("defuseCount", Integer.toString(i2));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m6158a(EditorInfo editorInfo, boolean z, InputMethodSubtype inputMethodSubtype) {
        if (z) {
            return;
        }
        this.f4903i.m6104a(editorInfo, inputMethodSubtype);
    }

    /* JADX INFO: renamed from: a */
    public void m6162a(final b bVar, final String str) {
        if (bVar != this.f4905k || (!(str == null || str.equals(this.f4906l)) || (str == null && this.f4906l != null))) {
            if (this.f4905k != null) {
                m6166a("input", "view", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.5
                    {
                        put("view", bVar.m6172a());
                        put("page", str);
                        put("view-prev", C0940h.this.f4905k.m6172a());
                        put("page-prev", C0940h.this.f4906l);
                    }
                });
            }
            this.f4905k = bVar;
            this.f4906l = str;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m6154d() {
        this.f4903i.m6120c();
        if (!this.f4903i.m6126d()) {
            Map<String, Object> mapM6115b = this.f4903i.m6115b();
            C0807g.m5204a(this.f4900f).m5210a(mapM6115b);
            m6166a("session", "summary", (Map<String, ?>) mapM6115b);
        }
        this.f4903i.m6098a();
    }

    /* JADX INFO: renamed from: a */
    protected void m6161a(StructuredEventBuilder structuredEventBuilder) {
        try {
            structuredEventBuilder.build();
            structuredEventBuilder.sendEvent();
        } catch (RemoteException e) {
            Log.wtf(f4895a, "Could not send event using CustomEventBuilder " + e.getMessage());
        } catch (EventValidationException e2) {
            Log.wtf(f4895a, "Could not validate event, code: " + e2.getErrorCode());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6168b(final InputMethodSubtype inputMethodSubtype) {
        m6166a("input", "onCreateMultiLangFromQuickSwitcher", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.6
            {
                put("multi_lang_subtype", C0859a.m5502a(inputMethodSubtype));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m6160a(final InputMethodSubtype inputMethodSubtype, final InputMethodSubtype inputMethodSubtype2, final EnumC0690f enumC0690f) {
        m6166a("input", "onSwitchToNextSubtype", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.7
            {
                put("current_subtype", C0859a.m5502a(inputMethodSubtype));
                put("previous_subtype", C0859a.m5502a(inputMethodSubtype2));
                put("event_source", enumC0690f.m4638a());
            }
        });
        C0938f c0938f = this.f4903i;
        if (c0938f != null) {
            c0938f.m6135h(enumC0690f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6156a(int i, InputMethodSubtype inputMethodSubtype, InputMethodSubtype inputMethodSubtype2, Set<InputMethodSubtype> set, Set<InputMethodSubtype> set2, final long j, final EnumC0690f enumC0690f) {
        final String str = i >= 0 ? "Success" : "Canceled";
        final String strM5502a = C0859a.m5502a(inputMethodSubtype);
        final String strM5502a2 = C0859a.m5502a(inputMethodSubtype2);
        Sets.SetView<InputMethodSubtype> setViewDifference = Sets.difference(set, set2);
        Sets.SetView<InputMethodSubtype> setViewDifference2 = Sets.difference(set2, set);
        HashMap<String, Object> map = new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.8
            {
                put("dialog_result", str);
                put("dialog_duration", Long.toString(j));
                put("event_source", enumC0690f.m4638a());
                put("current_subtype", strM5502a);
                put("previous_subtype", strM5502a2);
            }
        };
        Iterator<InputMethodSubtype> it = set2.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            map.put("enabled_subtypes_" + i2, C0859a.m5502a(it.next()));
            i2++;
        }
        Iterator<InputMethodSubtype> it2 = setViewDifference.iterator();
        int i3 = 1;
        while (it2.hasNext()) {
            map.put("subtypes_removed_" + i3, C0859a.m5502a((InputMethodSubtype) it2.next()));
            i3++;
        }
        Iterator<InputMethodSubtype> it3 = setViewDifference2.iterator();
        int i4 = 1;
        while (it3.hasNext()) {
            map.put("subtypes_added_" + i4, C0859a.m5502a((InputMethodSubtype) it3.next()));
            i4++;
        }
        m6166a("input", "onQuickSubtypeSwitch", map);
    }

    /* JADX INFO: renamed from: a */
    public void m6163a(String str) {
        this.f4898b = str;
    }

    /* JADX INFO: renamed from: b */
    public void m6169b(final String str) {
        m6166a("input", "onEmojiTyped", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.9
            {
                put("text", str);
                put("emoji_category", C0940h.this.f4898b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m6157a(final int i, final boolean z) {
        m6166a("input", "quickPhraseUsed", new HashMap<String, Object>() { // from class: com.blackberry.inputmethod.h.h.10
            {
                put("quick_phrase_num", Integer.toString(i));
                put("is_default", Boolean.toString(z));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m6164a(final String str, final String str2) {
        m6166a("SlideBoard", "open", new HashMap<String, String>() { // from class: com.blackberry.inputmethod.h.h.2
            {
                put("slideboard_type", str);
                put("slideboard_side", str2);
            }
        });
    }

    @UsedForTesting
    public void setListenerForTest(a aVar) {
        this.mListenerForTest = aVar;
    }
}
