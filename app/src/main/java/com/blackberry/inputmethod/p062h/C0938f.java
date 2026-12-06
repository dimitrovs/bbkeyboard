package com.blackberry.inputmethod.p062h;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.C0713o;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.RichInputConnection;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.keyboard.PointerTracker;
import com.blackberry.inputmethod.p059e.C0914a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.f */
/* JADX INFO: loaded from: classes.dex */
public class C0938f {

    /* JADX INFO: renamed from: b */
    private static final String f4868b = "f";

    /* JADX INFO: renamed from: c */
    private long f4870c;

    /* JADX INFO: renamed from: d */
    private long f4871d;

    /* JADX INFO: renamed from: e */
    private int f4872e;

    /* JADX INFO: renamed from: f */
    private int f4873f;

    /* JADX INFO: renamed from: g */
    private String f4874g;

    /* JADX INFO: renamed from: h */
    private int f4875h;

    /* JADX INFO: renamed from: i */
    private String f4876i;

    /* JADX INFO: renamed from: m */
    private long f4880m;

    /* JADX INFO: renamed from: a */
    b f4869a = new b();

    /* JADX INFO: renamed from: j */
    private Set<String> f4877j = new HashSet();

    /* JADX INFO: renamed from: k */
    private Map<String, a> f4878k = new HashMap();

    /* JADX INFO: renamed from: l */
    private C0937e f4879l = new C0937e(this);

    /* JADX INFO: renamed from: n */
    private C0934b f4881n = new C0934b();

    /* JADX INFO: renamed from: o */
    private StringBuilder f4882o = new StringBuilder();

    /* JADX INFO: renamed from: p */
    private StringBuilder f4883p = new StringBuilder();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.f$a */
    static class a {

        /* JADX INFO: renamed from: a */
        long f4885a;

        a() {
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.f$b */
    class b implements RichInputConnection.a {

        /* JADX INFO: renamed from: a */
        int f4886a;

        b() {
        }

        @Override // com.blackberry.inputmethod.core.RichInputConnection.a
        /* JADX INFO: renamed from: a */
        public void mo4535a(CharSequence charSequence) {
            this.f4886a = charSequence.length();
        }

        @Override // com.blackberry.inputmethod.core.RichInputConnection.a
        /* JADX INFO: renamed from: a */
        public void mo4534a(int i, int i2, CharSequence charSequence, RichInputConnection.b bVar) {
            int i3;
            if (bVar == RichInputConnection.b.COMPOSING) {
                if (charSequence != null && charSequence.length() < i2 && (i3 = this.f4886a) > 0) {
                    this.f4886a = i3 - 1;
                    C0938f.this.m6124d(-1);
                }
                if (charSequence == null && this.f4886a == 0) {
                    C0938f.this.m6124d(-1);
                    return;
                }
                return;
            }
            int length = charSequence.length() - this.f4886a;
            if (length > 0) {
                C0938f.this.m6121c(length);
            } else if (length < 0) {
                C0938f.this.m6124d(length);
            }
            this.f4886a = 0;
        }

        @Override // com.blackberry.inputmethod.core.RichInputConnection.a
        /* JADX INFO: renamed from: a */
        public void mo4533a(int i, int i2) {
            C0938f.this.m6124d(-Math.min(i2, i));
            this.f4886a = 0;
        }

        @Override // com.blackberry.inputmethod.core.RichInputConnection.a
        /* JADX INFO: renamed from: a */
        public void mo4532a(int i) {
            C0938f.this.f4879l.m6091a();
        }
    }

    C0938f() {
    }

    /* JADX INFO: renamed from: a */
    void m6113a(String str, long j) {
        a aVar = this.f4878k.get(str);
        if (aVar == null) {
            aVar = new a();
            this.f4878k.put(str, aVar);
        }
        aVar.f4885a += j;
    }

    /* JADX INFO: renamed from: a */
    void m6104a(EditorInfo editorInfo, InputMethodSubtype inputMethodSubtype) {
        m6105a(editorInfo, inputMethodSubtype, SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: a */
    void m6105a(EditorInfo editorInfo, InputMethodSubtype inputMethodSubtype, long j) {
        this.f4870c = j;
        this.f4872e = editorInfo.inputType;
        this.f4873f = editorInfo.imeOptions;
        this.f4874g = editorInfo.packageName;
        this.f4875h = editorInfo.fieldId;
        this.f4876i = C0859a.m5502a(inputMethodSubtype);
        this.f4871d = j;
        this.f4880m = j;
        m6098a();
    }

    /* JADX INFO: renamed from: a */
    public void m6098a() {
        this.f4878k.clear();
        this.f4881n.m6078a();
        this.f4877j.clear();
        this.f4882o.setLength(0);
        this.f4883p.setLength(0);
        this.f4879l.f4865a = false;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, Object> m6115b() {
        HashMap map = new HashMap();
        map.put("startTime", Long.valueOf(this.f4870c));
        map.put("endTime", Long.valueOf(this.f4871d));
        map.put("duration", Long.valueOf(this.f4871d - this.f4870c));
        map.put("editorInfo.inputType", Integer.valueOf(this.f4872e));
        map.put("editorInfo.imeOptions", Integer.valueOf(this.f4873f));
        map.put("editorInfo.packageName", this.f4874g);
        map.put("editorInfo.fieldId", Integer.valueOf(this.f4875h));
        map.put("subtype", this.f4876i);
        for (Map.Entry<String, a> entry : this.f4878k.entrySet()) {
            map.put(entry.getKey(), Long.valueOf(entry.getValue().f4885a));
        }
        Iterator<String> it = this.f4877j.iterator();
        int i = 1;
        while (it.hasNext()) {
            map.put("subtype_" + i, it.next());
            i++;
        }
        m6095a(map, "symbolTypes", this.f4882o.toString());
        m6095a(map, "symbolsFromMapped", this.f4883p.toString());
        if (!this.f4881n.m6083e()) {
            map.put("durationActivity", Long.valueOf(this.f4881n.m6081c()));
            map.put("eventCountActivity", Integer.valueOf(this.f4881n.m6082d()));
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public void m6120c() {
        m6102a(SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m6102a(long j) {
        this.f4871d = j;
        this.f4881n.m6080b();
        m6112a("textAdd");
        m6112a("textRemove");
        this.f4879l.m6091a();
    }

    /* JADX INFO: renamed from: d */
    public boolean m6126d() {
        return this.f4878k.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public void m6109a(RichInputConnection richInputConnection) {
        richInputConnection.m5820a(this.f4869a);
    }

    /* JADX INFO: renamed from: a */
    public void m6106a(InputMethodSubtype inputMethodSubtype) {
        m6113a("currentInputMethodSubtypeChangeCount", 1L);
        this.f4877j.add(C0859a.m5502a(inputMethodSubtype));
    }

    /* JADX INFO: renamed from: a */
    public void m6114a(boolean z, long j) {
        if (z) {
            m6113a(C0933a.m6075a(C0933a.b.GESTURE_FCC_ON_COUNT, EnumC0690f.HARDWARE), 1L);
        } else {
            m6113a(C0933a.m6075a(C0933a.b.GESTURE_FCC_OFF_COUNT, EnumC0690f.HARDWARE), 1L);
        }
        this.f4881n.m6079a(j, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m6100a(int i, MotionEvent motionEvent) {
        EnumC0690f enumC0690fM4637a = EnumC0690f.m4637a(motionEvent);
        switch (i) {
            case -19:
                m6113a(C0933a.m6075a(C0933a.b.GESTURE_SWIPE_SYMBOL_COUNT, enumC0690fM4637a), 1L);
                break;
            case -18:
                m6113a(C0933a.m6075a(C0933a.b.GESTURE_SWIPE_DELETE_COUNT, enumC0690fM4637a), 1L);
                break;
            case -17:
                m6113a(C0933a.m6075a(C0933a.b.GESTURE_SWIPE_PREDICTION_COUNT, enumC0690fM4637a), 1L);
                break;
            default:
                C0861ab.m5533d(f4868b, "Unknown code: " + i);
                break;
        }
        this.f4881n.m6079a(motionEvent.getEventTime(), 1);
    }

    /* JADX INFO: renamed from: a */
    public void m6103a(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            if (m6126d()) {
                return;
            }
            m6113a(C0933a.m6075a(C0933a.b.KEY_BACK_COUNT, EnumC0690f.EXTERNAL), 1L);
        } else {
            m6113a(C0933a.m6075a(C0933a.b.KEY_PRESSED_COUNT, EnumC0690f.EXTERNAL), 1L);
            if (keyEvent.getKeyCode() == 67) {
                m6097j(EnumC0690f.EXTERNAL);
            } else {
                this.f4879l.m6092a(EnumC0690f.EXTERNAL);
            }
            this.f4880m = keyEvent.getEventTime();
            this.f4881n.m6079a(keyEvent.getEventTime(), 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6118b(KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            m6113a(C0933a.m6075a(C0933a.b.KEY_PRESSED_COUNT, EnumC0690f.HARDWARE), 1L);
        } else {
            m6113a(C0933a.m6075a(C0933a.b.KEY_REPEAT_COUNT, EnumC0690f.HARDWARE), 1L);
        }
        if (keyEvent.getKeyCode() == 67) {
            m6097j(EnumC0690f.HARDWARE);
        } else {
            this.f4879l.m6092a(EnumC0690f.HARDWARE);
        }
        this.f4880m = keyEvent.getEventTime();
        m6096c(keyEvent);
        this.f4881n.m6079a(keyEvent.getEventTime(), 1);
    }

    /* JADX INFO: renamed from: a */
    public void m6110a(C0914a c0914a, PointerTracker.DrawingProxy.a aVar) {
        m6113a(C0933a.m6075a(C0933a.b.KEY_PRESSED_COUNT, EnumC0690f.SOFTWARE), 1L);
        if (c0914a.f4626d == -6) {
            m6113a(C0933a.m6075a(C0933a.b.KEY_PRESSED_FROM_NUMERIC_SLIDEBOARD_COUNT, EnumC0690f.SOFTWARE), 1L);
        }
        if (c0914a.f4626d != -6 && (aVar == PointerTracker.DrawingProxy.a.OPEN_LEFT || aVar == PointerTracker.DrawingProxy.a.OPEN_RIGHT)) {
            m6113a(C0933a.m6075a(C0933a.b.KEY_PRESSED_WHILE_SLIDEBOARD_OPENED_COUNT, EnumC0690f.SOFTWARE), 1L);
        }
        if (c0914a.f4625c == -5) {
            m6097j(EnumC0690f.SOFTWARE);
        } else {
            this.f4879l.m6092a(EnumC0690f.SOFTWARE);
        }
        this.f4880m = c0914a.m5921b();
        this.f4881n.m6079a(c0914a.m5921b(), 1);
    }

    /* JADX INFO: renamed from: a */
    public void m6107a(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.PICK_SUGGESTION_FROM_BAR_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: b */
    public void m6119b(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.BACKSPACE_UNDO_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: j */
    private void m6097j(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.BACKSPACE_COUNT, enumC0690f), 1L);
        this.f4879l.f4866b = enumC0690f;
    }

    /* JADX INFO: renamed from: c */
    public void m6123c(EnumC0690f enumC0690f) {
        this.f4879l.f4865a = true;
        m6113a(C0933a.m6075a(C0933a.b.BACKSPACE_DELETE_WORD, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: a */
    public void m6099a(int i) {
        m6113a(C0933a.m6075a(C0933a.b.SCROLL_COUNT, EnumC0690f.HARDWARE), Math.abs(i));
    }

    /* JADX INFO: renamed from: b */
    public void m6116b(int i) {
        m6113a("virtualArrowKeyCount", Math.abs(i));
    }

    /* JADX INFO: renamed from: a */
    public void m6101a(int i, boolean z) {
        StringBuilder sb = this.f4882o;
        sb.append(Character.getType(i));
        sb.append(',');
        this.f4883p.append(z ? '1' : '0');
    }

    /* JADX INFO: renamed from: d */
    public void m6125d(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.SYMBOL_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: e */
    public void m6127e() {
        m6113a(C0933a.m6075a(C0933a.b.SYMBOL_KEY_COUNT, EnumC0690f.HARDWARE), 1L);
    }

    /* JADX INFO: renamed from: e */
    public void m6129e(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.EMOJI_PREDICTED_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: f */
    public void m6131f(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.EMOJI_TYPED_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: c */
    public void m6121c(int i) {
        m6113a("textAdd", i);
    }

    /* JADX INFO: renamed from: d */
    public void m6124d(int i) {
        m6113a("textRemove", i);
    }

    /* JADX INFO: renamed from: b */
    public void m6117b(long j) {
        m6113a(C0933a.m6075a(C0933a.b.BATCH_INPUT_DISTANCE, EnumC0690f.SOFTWARE), j);
    }

    /* JADX INFO: renamed from: c */
    public void m6122c(long j) {
        m6113a(C0933a.m6075a(C0933a.b.BATCH_INPUT_DISTANCE, EnumC0690f.HARDWARE), j);
    }

    /* JADX INFO: renamed from: a */
    public void m6108a(C0713o.a aVar, EnumC0690f enumC0690f, int i, SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        if (enumC0690f == EnumC0690f.UNKNOWN || i <= 0) {
            return;
        }
        switch (aVar) {
            case USER_TYPED_WORD:
                m6113a(C0933a.m6075a(C0933a.b.COMMIT_TYPE_WORD_COUNT, enumC0690f), i);
                break;
            case MANUAL_PICK:
                m6113a(C0933a.m6075a(C0933a.b.COMMIT_PICK_WORD_COUNT, enumC0690f), i);
                break;
            case DECIDED_WORD:
                m6113a(C0933a.m6075a(C0933a.b.COMMIT_TYPE_DECIDED_WORD_COUNT, enumC0690f), i);
                m6094a(enumC0690f, suggestedWordInfo);
                break;
            case BATCH_INPUT_WORD:
                m6113a(C0933a.m6075a(C0933a.b.COMMIT_FLOW_WORD_COUNT, enumC0690f), i);
                if (i > 1) {
                    m6113a(C0933a.m6075a(C0933a.b.COMMIT_FLOW_THROUGH_SPACE_COUNT, enumC0690f), i - 1);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6094a(EnumC0690f enumC0690f, SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        if (suggestedWordInfo == null) {
            return;
        }
        if (suggestedWordInfo.isKindOf(0)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_TYPED_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(1)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_CORRECTION_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(2)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_COMPLETION_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(3)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_WHITELIST_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(4)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_BLACKLIST_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(5)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_HARDCODED_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(6)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_APP_DEFINED_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(7)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_SHORTCUT_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(8)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_PREDICTION_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(9)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_RESUMED_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(10)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_OOV_CORRECTION_COUNT, enumC0690f), 1L);
        } else if (suggestedWordInfo.isKindOf(11)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_EMOJI_COUNT, enumC0690f), 1L);
        }
        if (suggestedWordInfo.isKindOf(Integer.MIN_VALUE)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_FLAG_POSSIBLY_OFFENSIVE_COUNT, enumC0690f), 1L);
        }
        if (suggestedWordInfo.isKindOf(1073741824)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_FLAG_EXACT_MATCH_COUNT, enumC0690f), 1L);
        }
        if (suggestedWordInfo.isKindOf(536870912)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_FLAG_DYNAMIC_PREDICTION_COUNT, enumC0690f), 1L);
        }
        if (suggestedWordInfo.isKindOf(268435456)) {
            m6113a(C0933a.m6075a(C0933a.b.COMMIT_KIND_FLAG_CONTACTS_PREDICTION_COUNT, enumC0690f), 1L);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6133g(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.INVOKE_QUICK_SWITCHER_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: h */
    public void m6135h(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.SWITCH_TO_NEXT_SUBTYPE_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: f */
    public void m6130f() {
        m6113a("inputBoardInvokeViaSwipeCount", 1L);
    }

    /* JADX INFO: renamed from: i */
    public void m6136i(EnumC0690f enumC0690f) {
        m6113a(C0933a.m6075a(C0933a.b.INPUT_BOARD_INVOKE_VIA_ELLIPSIS_LONG_PRESS_COUNT, enumC0690f), 1L);
    }

    /* JADX INFO: renamed from: g */
    public void m6132g() {
        m6113a("inputBoardClipboardOpenGraphMetadataFoundCount", 1L);
    }

    /* JADX INFO: renamed from: h */
    public void m6134h() {
        m6113a("inputBoardClipboardDownloadedImageCount", 1L);
    }

    /* JADX INFO: renamed from: e */
    public void m6128e(int i) {
        m6113a("inputBoardFccArrowCount", Math.abs(i));
    }

    /* JADX INFO: renamed from: a */
    public void m6111a(C0933a.a aVar) {
        m6113a(aVar.m6076a(), 1L);
    }

    /* JADX INFO: renamed from: a */
    void m6112a(String str) {
        a aVar = this.f4878k.get(str);
        if (aVar == null || aVar.f4885a != 0) {
            return;
        }
        this.f4878k.remove(str);
    }

    /* JADX INFO: renamed from: a */
    static void m6095a(Map<String, Object> map, String str, String str2) {
        if (str2.length() != 0) {
            map.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m6096c(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 11 && Character.getType(keyEvent.getUnicodeChar()) == 26) {
            if (keyEvent.getRepeatCount() == 0) {
                if (keyEvent.hasNoModifiers() || Character.isLetter(keyEvent.getUnicodeChar(0))) {
                    m6113a(C0933a.m6075a(C0933a.b.CURRENCY_KEY_PRIMARY_COUNT, EnumC0690f.HARDWARE), 1L);
                    return;
                } else {
                    m6113a(C0933a.m6075a(C0933a.b.CURRENCY_KEY_SECONDARY_COUNT, EnumC0690f.HARDWARE), 1L);
                    return;
                }
            }
            if (keyEvent.getRepeatCount() == 1) {
                m6113a(C0933a.m6075a(C0933a.b.CURRENCY_BAR_COUNT, EnumC0690f.HARDWARE), 1L);
            }
        }
    }
}
