package com.blackberry.inputmethod.core.inputlogic;

import android.util.Log;
import com.blackberry.inputmethod.core.RichInputConnection;
import com.blackberry.inputmethod.core.settings.SpacingAndPunctuations;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c.d */
/* JADX INFO: loaded from: classes.dex */
public class C0677d implements RichInputConnection.a {

    /* JADX INFO: renamed from: a */
    private static final String f3508a = "d";

    /* JADX INFO: renamed from: b */
    private InputLogic f3509b;

    /* JADX INFO: renamed from: c */
    private Locale f3510c = null;

    /* JADX INFO: renamed from: d */
    private SpacingAndPunctuations f3511d = null;

    /* JADX INFO: renamed from: e */
    private BreakIterator f3512e = null;

    /* JADX INFO: renamed from: f */
    private boolean f3513f = false;

    /* JADX INFO: renamed from: g */
    private StringBuilder f3514g = new StringBuilder();

    /* JADX INFO: renamed from: h */
    private int f3515h = 0;

    /* JADX INFO: renamed from: i */
    private int f3516i = -1;

    /* JADX INFO: renamed from: j */
    private boolean f3517j = false;

    /* JADX INFO: renamed from: k */
    private boolean f3518k = false;

    @Override // com.blackberry.inputmethod.core.RichInputConnection.a
    /* JADX INFO: renamed from: a */
    public void mo4535a(CharSequence charSequence) {
    }

    public C0677d(InputLogic inputLogic) {
        this.f3509b = null;
        this.f3509b = inputLogic;
    }

    @Override // com.blackberry.inputmethod.core.RichInputConnection.a
    /* JADX INFO: renamed from: a */
    public void mo4534a(int i, int i2, CharSequence charSequence, RichInputConnection.b bVar) {
        int i3;
        if (m4538b() && m4530d()) {
            if (charSequence == null) {
                charSequence = "";
            }
            int i4 = i + i2;
            int i5 = this.f3515h;
            if (i4 < i5 || (i4 == i5 && i2 > 0)) {
                this.f3515h += charSequence.length() - i2;
                return;
            }
            if (i < this.f3515h) {
                Log.e(f3508a, "Error replacing text beyond current context. Invalidate context.");
                m4528c();
                return;
            }
            m4527b(i, i2);
            if (m4530d()) {
                this.f3516i = i - this.f3515h;
                if (i2 < 0 || (i3 = this.f3516i) < 0 || i3 + i2 > this.f3514g.length()) {
                    Log.e(f3508a, "Bad argument values. Invalidate context.");
                    m4528c();
                    return;
                }
                StringBuilder sb = this.f3514g;
                int i6 = this.f3516i;
                sb.replace(i6, i2 + i6, charSequence.toString());
                this.f3516i += charSequence.length();
                if (charSequence.length() > 0) {
                    this.f3518k = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m4527b(int i, int i2) {
        int i3 = this.f3515h;
        int i4 = i - i3;
        if (i < i3 || i4 > this.f3514g.length() || i2 <= 0 || i4 + i2 <= this.f3514g.length() || this.f3517j) {
            return;
        }
        CharSequence charSequenceM5830b = this.f3509b.f3472h.m5830b(512, 0);
        if (charSequenceM5830b == null) {
            m4528c();
            return;
        }
        String string = charSequenceM5830b.toString();
        boolean z = string.length() < 512;
        int i5 = (this.f3516i + this.f3515h) - i;
        if (i5 > 0) {
            string = this.f3514g.substring(i4, i5 + i4) + string;
        } else if (i5 < 0) {
            string = string.substring(-i5);
        }
        if (i2 > string.length()) {
            if (z) {
                StringBuilder sb = this.f3514g;
                sb.append(string.substring(sb.length() - i4));
                this.f3517j = true;
                return;
            }
            m4528c();
            return;
        }
        this.f3512e.setText(string);
        int iFollowing = this.f3512e.following(i2);
        if (iFollowing == string.length() || iFollowing == -1) {
            iFollowing = z ? string.length() : -1;
        }
        if (iFollowing != -1) {
            StringBuilder sb2 = this.f3514g;
            sb2.append(string.substring(sb2.length() - i4, iFollowing));
            this.f3517j = z;
            return;
        }
        m4528c();
    }

    @Override // com.blackberry.inputmethod.core.RichInputConnection.a
    /* JADX INFO: renamed from: a */
    public void mo4533a(int i, int i2) {
        if (m4538b() && m4530d()) {
            int i3 = this.f3515h;
            if (i < i3) {
                this.f3515h = i3 - i2;
                return;
            }
            if (i > i3 + this.f3514g.length()) {
                Log.e(f3508a, "Error deleting text beyond current context. Invalidate context.");
                m4528c();
                return;
            }
            m4529c(i, i2);
            if (m4530d()) {
                this.f3516i = i - this.f3515h;
                int i4 = this.f3516i;
                if (i2 <= i4) {
                    i4 = i2;
                }
                StringBuilder sb = this.f3514g;
                int i5 = this.f3516i;
                sb.delete(i5 - i4, i5);
                this.f3516i -= i4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m4529c(int i, int i2) {
        int i3 = this.f3515h;
        int i4 = i - i3;
        if (i4 < 0 || i2 <= i4 || i2 <= 0 || i3 == 0) {
            return;
        }
        CharSequence charSequenceM5815a = this.f3509b.f3472h.m5815a(512, 0);
        if (charSequenceM5815a == null) {
            m4528c();
            return;
        }
        if (i4 != this.f3516i) {
            Log.w(f3508a, "Cursor positions not in sync: cursorPosition = " + i4 + ", mCursorPosition = " + this.f3516i);
        }
        String string = charSequenceM5815a.toString();
        int length = i - string.length();
        if (i2 >= string.length()) {
            if (length == 0) {
                try {
                    this.f3514g.insert(0, string.substring(0, string.length() - i4));
                    this.f3515h = 0;
                    this.f3516i = string.length();
                    return;
                } catch (StringIndexOutOfBoundsException e) {
                    Log.e(f3508a, e.getMessage());
                    m4528c();
                    return;
                }
            }
            m4528c();
            return;
        }
        this.f3512e.setText(string);
        int iPreceding = this.f3512e.preceding(string.length() - i2);
        if (iPreceding == 0 || iPreceding == -1) {
            iPreceding = length == 0 ? 0 : -1;
        }
        if (iPreceding != -1) {
            try {
                this.f3514g.insert(0, string.substring(iPreceding, string.length() - i4));
                this.f3515h = length + iPreceding;
                this.f3516i = string.length() - iPreceding;
                return;
            } catch (StringIndexOutOfBoundsException e2) {
                Log.e(f3508a, e2.getMessage());
                m4528c();
                return;
            }
        }
        m4528c();
    }

    @Override // com.blackberry.inputmethod.core.RichInputConnection.a
    /* JADX INFO: renamed from: a */
    public void mo4532a(int i) {
        int i2;
        if (m4538b() && m4530d() && (i2 = i - this.f3515h) >= 0 && i2 <= this.f3514g.length()) {
            CharSequence charSequenceM5815a = this.f3509b.f3472h.m5815a(i2, 0);
            CharSequence charSequenceM5830b = this.f3509b.f3472h.m5830b(this.f3514g.length() - i2, 0);
            if (charSequenceM5815a == null || charSequenceM5830b == null) {
                m4528c();
                return;
            }
            if (this.f3514g.toString().equals(charSequenceM5815a.toString() + charSequenceM5830b.toString())) {
                this.f3516i = i2;
                return;
            }
            m4528c();
        }
        m4526b(i);
    }

    /* JADX INFO: renamed from: a */
    public void m4531a() {
        m4528c();
    }

    /* JADX INFO: renamed from: b */
    private void m4526b(int i) {
        boolean zM5196d;
        if (m4538b()) {
            if (i < 0) {
                m4528c();
                return;
            }
            CharSequence charSequenceM5815a = this.f3509b.f3472h.m5815a(512, 0);
            CharSequence charSequenceM5830b = this.f3509b.f3472h.m5830b(512, 0);
            if (charSequenceM5815a == null || charSequenceM5830b == null) {
                m4528c();
                return;
            }
            if (charSequenceM5815a.length() == 0 && i != 0) {
                i = 0;
            }
            if (i == 0 && charSequenceM5815a.length() > 0) {
                if (charSequenceM5815a.length() == 512) {
                    m4528c();
                    return;
                }
                i = charSequenceM5815a.length();
            }
            this.f3514g.setLength(0);
            StringBuilder sb = this.f3514g;
            sb.append(charSequenceM5815a);
            sb.append(charSequenceM5830b);
            this.f3512e.setText(this.f3514g.toString());
            this.f3515h = i - charSequenceM5815a.length();
            this.f3516i = i - this.f3515h;
            boolean zM5196d2 = true;
            this.f3517j = charSequenceM5830b.length() < 512;
            this.f3518k = false;
            if (this.f3512e.isBoundary(this.f3516i)) {
                int i2 = this.f3516i;
                if (i2 == 0) {
                    if (charSequenceM5830b.length() > 0) {
                        zM5196d2 = this.f3511d.m5196d(Character.codePointAt(charSequenceM5830b, 0));
                        zM5196d = false;
                    } else {
                        zM5196d = false;
                        zM5196d2 = false;
                    }
                } else if (i2 != this.f3514g.length() || charSequenceM5815a.length() <= 0) {
                    zM5196d = false;
                    zM5196d2 = false;
                } else {
                    zM5196d = this.f3511d.m5196d(Character.codePointAt(charSequenceM5815a, charSequenceM5815a.length() - 1));
                    zM5196d2 = false;
                }
            } else {
                zM5196d = true;
            }
            int iPreceding = zM5196d ? this.f3512e.preceding(this.f3516i) : this.f3516i;
            if (iPreceding == 0 || iPreceding == -1) {
                iPreceding = this.f3515h == 0 ? 0 : -1;
            }
            int iFollowing = zM5196d2 ? this.f3512e.following(this.f3516i) : this.f3516i;
            if (iFollowing == this.f3514g.length() || iFollowing == -1) {
                iFollowing = this.f3517j ? this.f3514g.length() : -1;
            }
            if (iPreceding == -1 || iFollowing == -1) {
                m4528c();
                return;
            }
            this.f3516i -= iPreceding;
            this.f3515h += iPreceding;
            String strSubstring = this.f3514g.substring(iPreceding, iFollowing);
            this.f3514g.setLength(0);
            this.f3514g.append(strSubstring);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4537a(boolean z) {
        this.f3513f = z;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4538b() {
        return this.f3513f;
    }

    /* JADX INFO: renamed from: a */
    public void m4536a(Locale locale, SpacingAndPunctuations spacingAndPunctuations) {
        if (spacingAndPunctuations != null) {
            this.f3511d = spacingAndPunctuations;
        }
        if (locale != null) {
            Locale locale2 = this.f3510c;
            if (locale2 == null || !locale.equals(locale2)) {
                this.f3510c = locale;
                this.f3512e = BreakIterator.getSentenceInstance(this.f3510c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m4528c() {
        this.f3514g.setLength(0);
        this.f3516i = -1;
        this.f3518k = false;
    }

    /* JADX INFO: renamed from: d */
    private boolean m4530d() {
        return this.f3516i != -1;
    }
}
