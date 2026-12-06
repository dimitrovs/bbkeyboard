package com.blackberry.inputmethod.core;

import android.inputmethodservice.InputMethodService;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.InputConnection;
import com.blackberry.basl.BlackBerryTokenizer;
import com.blackberry.inputmethod.compat.InputConnectionCompatUtils;
import com.blackberry.inputmethod.core.settings.SpacingAndPunctuations;
import com.blackberry.inputmethod.core.utils.C0875ap;
import com.blackberry.inputmethod.core.utils.C0885e;
import com.blackberry.inputmethod.core.utils.EmojiUtils;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.SpannableStringUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.x */
/* JADX INFO: loaded from: classes.dex */
public class RichInputConnection {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "x";

    /* JADX INFO: renamed from: k */
    private final InputMethodService mParent;

    /* JADX INFO: renamed from: b */
    private int mExpectedSelStart = -1;

    /* JADX INFO: renamed from: c */
    private int mExpectedSelEnd = -1;

    /* JADX INFO: renamed from: d */
    private final StringBuilder f4587d = new StringBuilder();

    /* JADX INFO: renamed from: e */
    private final StringBuilder f4588e = new StringBuilder();

    /* JADX INFO: renamed from: f */
    private final StringBuilder f4589f = new StringBuilder();

    /* JADX INFO: renamed from: g */
    private int f4590g = 0;

    /* JADX INFO: renamed from: h */
    private ArrayList<a> f4591h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    private SpannableStringBuilder mTempObjectForCommitText = new SpannableStringBuilder();

    /* JADX INFO: renamed from: j */
    private boolean mLastCommittedTextHasBackgroundColor = false;

    /* JADX INFO: renamed from: n */
    private CharSequence f4597n = null;

    /* JADX INFO: renamed from: o */
    private int f4598o = 0;

    /* JADX INFO: renamed from: p */
    private boolean f4599p = false;

    /* JADX INFO: renamed from: q */
    private int f4600q = 0;

    /* JADX INFO: renamed from: r */
    private boolean f4601r = false;

    /* JADX INFO: renamed from: l */
    private InputConnection mIC = null;

    /* JADX INFO: renamed from: m */
    private int f4596m = 0;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.x$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4532a(int i);

        /* JADX INFO: renamed from: a */
        void mo4533a(int i, int i2);

        /* JADX INFO: renamed from: a */
        void mo4534a(int i, int i2, CharSequence charSequence, b bVar);

        /* JADX INFO: renamed from: a */
        void mo4535a(CharSequence charSequence);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.x$b */
    public enum b {
        COMPOSING,
        COMMIT,
        FINISH
    }

    public RichInputConnection(InputMethodService inputMethodService) {
        this.mParent = inputMethodService;
    }

    /* JADX INFO: renamed from: a */
    public void m5820a(a aVar) {
        if (aVar == null || this.f4591h.indexOf(aVar) != -1) {
            return;
        }
        this.f4591h.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    private void m5806b(CharSequence charSequence) {
        Iterator<a> it = this.f4591h.iterator();
        while (it.hasNext()) {
            it.next().mo4535a(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5804a(int i, int i2, CharSequence charSequence, b bVar) {
        Iterator<a> it = this.f4591h.iterator();
        while (it.hasNext()) {
            it.next().mo4534a(i, i2, charSequence, bVar);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m5808f(int i, int i2) {
        Iterator<a> it = this.f4591h.iterator();
        while (it.hasNext()) {
            it.next().mo4533a(i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m5807c(int i) {
        Iterator<a> it = this.f4591h.iterator();
        while (it.hasNext()) {
            it.next().mo4532a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5816a() {
        int i = this.f4596m + 1;
        this.f4596m = i;
        if (i == 1) {
            this.mIC = this.mParent.getCurrentInputConnection();
            InputConnection inputConnection = this.mIC;
            if (inputConnection != null) {
                inputConnection.beginBatchEdit();
                return;
            }
            return;
        }
        Log.e(TAG, "Nest level too deep : " + this.f4596m);
    }

    /* JADX INFO: renamed from: b */
    public void m5831b() {
        InputConnection inputConnection;
        if (this.f4596m <= 0) {
            Log.e(TAG, "Batch edit not in progress!");
        }
        int i = this.f4596m - 1;
        this.f4596m = i;
        if (i != 0 || (inputConnection = this.mIC) == null) {
            return;
        }
        inputConnection.endBatchEdit();
    }

    /* JADX INFO: renamed from: a */
    public boolean resetCachesUponCursorMoveAndReturnSuccess(int i, int i2, boolean z) {
        if (this.f4590g > 0) {
            m5804a(this.mExpectedSelStart - this.f4589f.length(), this.f4590g, this.f4589f, b.FINISH);
        }
        this.mExpectedSelStart = i;
        this.mExpectedSelEnd = i2;
        this.f4589f.setLength(0);
        this.f4590g = 0;
        if (!m5809x()) {
            Log.d(TAG, "Will try to retrieve text later.");
            return false;
        }
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null && z) {
            inputConnection.finishComposingText();
        }
        if (i == i2) {
            m5852p();
        }
        if (this.mIC == null) {
            return true;
        }
        m5807c(this.mExpectedSelStart);
        return true;
    }

    /* JADX INFO: renamed from: x */
    private boolean m5809x() {
        this.f4587d.setLength(0);
        this.mIC = this.mParent.getCurrentInputConnection();
        InputConnection inputConnection = this.mIC;
        CharSequence textBeforeCursor = inputConnection == null ? null : inputConnection.getTextBeforeCursor(NuanceSDK.MAX_CONTEXT_LENGTH, 1);
        if (textBeforeCursor == null) {
            this.mExpectedSelStart = -1;
            this.mExpectedSelEnd = -1;
            Log.e(TAG, "Unable to connect to the editor to retrieve text before cursor.");
            return false;
        }
        this.f4587d.append(textBeforeCursor);
        return m5810y();
    }

    /* JADX INFO: renamed from: c */
    public void m5835c() {
        this.mIC = null;
        this.f4597n = null;
        this.f4588e.setLength(0);
        this.f4587d.setLength(0);
        this.mExpectedSelStart = -1;
        this.mExpectedSelEnd = -1;
        this.f4598o = 0;
        this.f4599p = false;
        this.f4600q = 0;
    }

    /* JADX INFO: renamed from: y */
    private boolean m5810y() {
        this.f4588e.setLength(0);
        InputConnection inputConnection = this.mIC;
        CharSequence textAfterCursor = inputConnection == null ? null : inputConnection.getTextAfterCursor(NuanceSDK.MAX_CONTEXT_LENGTH, 1);
        if (textAfterCursor == null) {
            this.mExpectedSelStart = -1;
            this.mExpectedSelEnd = -1;
            Log.e(TAG, "Unable to connect to the editor to retrieve text after cursor.");
            return false;
        }
        this.f4588e.append(textAfterCursor);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5839d() {
        return this.f4589f.length() == this.f4590g;
    }

    /* JADX INFO: renamed from: e */
    public void m5840e() {
        int length;
        if (!m5839d()) {
            m5810y();
        }
        int i = this.f4590g;
        if (i > 0 && (length = i - this.f4589f.length()) >= 0 && this.f4588e.length() >= length) {
            m5804a(this.mExpectedSelStart - this.f4589f.length(), this.f4590g, ((Object) this.f4589f) + this.f4588e.substring(0, length), b.FINISH);
        }
        this.f4587d.append((CharSequence) this.f4589f);
        this.f4589f.setLength(0);
        this.f4590g = 0;
        this.mLastCommittedTextHasBackgroundColor = false;
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.finishComposingText();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5821a(CharSequence charSequence, int i) {
        commitTextWithBackgroundColor(charSequence, i, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: a */
    public void commitTextWithBackgroundColor(CharSequence charSequence, int i, int i2, int i3) {
        if (this.mIC != null) {
            m5804a(this.mExpectedSelStart - this.f4589f.length(), this.f4590g, charSequence, b.COMMIT);
        }
        this.f4587d.append(charSequence);
        this.mExpectedSelStart += charSequence.length() - this.f4589f.length();
        this.mExpectedSelEnd = this.mExpectedSelStart;
        this.f4589f.setLength(0);
        this.f4590g = 0;
        this.mLastCommittedTextHasBackgroundColor = false;
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            if (i2 == 0) {
                inputConnection.commitText(charSequence, i);
                return;
            }
            this.mTempObjectForCommitText.clear();
            this.mTempObjectForCommitText.append(charSequence);
            this.mTempObjectForCommitText.setSpan(new BackgroundColorSpan(i2), 0, Math.min(i3, charSequence.length()), 289);
            this.mIC.commitText(this.mTempObjectForCommitText, i);
            this.mLastCommittedTextHasBackgroundColor = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m5842f() {
        if (this.mLastCommittedTextHasBackgroundColor) {
            if (this.f4589f.length() > 0) {
                Log.e(TAG, "clearSpansWithComposingFlags should be called when composing text is empty.");
            } else {
                m5840e();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public CharSequence getSelectedText(int i) {
        InputConnection inputConnection = this.mIC;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection.getSelectedText(i);
    }

    /* JADX INFO: renamed from: g */
    public boolean m5843g() {
        return this.mExpectedSelStart > 0;
    }

    /* JADX INFO: renamed from: a */
    public int getCursorCapsMode(int i, SpacingAndPunctuations spacingAndPunctuations, boolean z) {
        CharSequence charSequence;
        this.mIC = this.mParent.getCurrentInputConnection();
        if (this.mIC == null) {
            return 0;
        }
        if (!TextUtils.isEmpty(this.f4589f)) {
            return z ? i & 12288 : i & 4096;
        }
        if (TextUtils.isEmpty(this.f4587d) && this.mExpectedSelStart != 0 && !m5809x()) {
            Log.w(TAG, "Unable to connect to the editor. Setting caps mode without knowing text.");
        }
        try {
            CharSequence charSequenceSubSequence = this.f4587d.subSequence(0, this.f4587d.length());
            if (this.f4598o == i && this.f4599p == z && (charSequence = this.f4597n) != null && charSequence.equals(charSequenceSubSequence)) {
                return this.f4600q;
            }
            this.f4598o = i;
            this.f4599p = z;
            this.f4597n = charSequenceSubSequence;
            this.f4600q = C0885e.m5678a(charSequenceSubSequence, i, spacingAndPunctuations, z);
            return this.f4600q;
        } catch (IndexOutOfBoundsException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public int m5844h() {
        int length = this.f4587d.length();
        if (length < 1) {
            return -1;
        }
        return Character.codePointBefore(this.f4587d, length);
    }

    /* JADX INFO: renamed from: i */
    public int m5845i() {
        CharSequence charSequenceM5830b = m5830b(2, 0);
        if (charSequenceM5830b != null && charSequenceM5830b.length() >= 1) {
            return Character.codePointAt(charSequenceM5830b, 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m5815a(int i, int i2) {
        int length = this.f4587d.length() + this.f4589f.length();
        int i3 = this.mExpectedSelStart;
        if (-1 != i3 && (length >= i || length >= i3)) {
            StringBuilder sb = new StringBuilder(this.f4587d);
            sb.append(this.f4589f.toString());
            if (sb.length() > i) {
                sb.delete(0, sb.length() - i);
            }
            return sb;
        }
        this.mIC = this.mParent.getCurrentInputConnection();
        InputConnection inputConnection = this.mIC;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection.getTextBeforeCursor(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public CharSequence m5830b(int i, int i2) {
        if (-1 != this.mExpectedSelStart) {
            if (this.f4588e.length() > i) {
                return this.f4588e.substring(0, i);
            }
            return this.f4588e.toString();
        }
        this.mIC = this.mParent.getCurrentInputConnection();
        InputConnection inputConnection = this.mIC;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection.getTextAfterCursor(i, i2);
    }

    /* JADX INFO: renamed from: c */
    public void m5836c(int i, int i2) {
        if (this.mIC != null) {
            if (i > 0) {
                m5808f(this.mExpectedSelStart, i);
            }
            if (i2 > 0) {
                m5804a(this.mExpectedSelStart, i2, (CharSequence) null, b.COMPOSING);
            }
        }
        int length = this.f4589f.length() - i;
        if (length >= 0) {
            this.f4589f.setLength(length);
            this.f4590g = this.f4589f.length();
        } else {
            this.f4589f.setLength(0);
            this.f4590g = 0;
            this.f4587d.setLength(Math.max(this.f4587d.length() + length, 0));
        }
        if (i2 > 0) {
            this.f4588e.delete(0, i2);
        }
        int i3 = this.mExpectedSelStart;
        if (i3 > i) {
            this.mExpectedSelStart = i3 - i;
            this.mExpectedSelEnd -= i;
        } else {
            this.mExpectedSelEnd -= i3;
            this.mExpectedSelStart = 0;
        }
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.deleteSurroundingText(i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5832b(int i) {
        this.mIC = this.mParent.getCurrentInputConnection();
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.performEditorAction(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void sendKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 0) {
                switch (keyCode) {
                    case 66:
                        this.f4587d.append("\n");
                        this.mExpectedSelStart++;
                        this.mExpectedSelEnd = this.mExpectedSelStart;
                        break;
                    case 67:
                        if (this.f4589f.length() == 0) {
                            if (this.f4587d.length() > 0) {
                                StringBuilder sb = this.f4587d;
                                sb.delete(sb.length() - 1, this.f4587d.length());
                            }
                        } else {
                            StringBuilder sb2 = this.f4589f;
                            sb2.delete(sb2.length() - 1, this.f4589f.length());
                        }
                        int i = this.mExpectedSelStart;
                        if (i > 0 && i == this.mExpectedSelEnd) {
                            this.mExpectedSelStart = i - 1;
                        }
                        this.mExpectedSelEnd = this.mExpectedSelStart;
                        break;
                    default:
                        int unicodeChar = keyEvent.getUnicodeChar();
                        if (Character.isValidCodePoint(unicodeChar) && unicodeChar != 0) {
                            String strNewSingleCodePointString = StringUtils.newSingleCodePointString(unicodeChar);
                            this.f4587d.append(strNewSingleCodePointString);
                            this.mExpectedSelStart += strNewSingleCodePointString.length();
                            this.mExpectedSelEnd = this.mExpectedSelStart;
                        }
                        break;
                }
            } else if (keyEvent.getCharacters() != null) {
                this.f4587d.append(keyEvent.getCharacters());
                this.mExpectedSelStart += keyEvent.getCharacters().length();
                this.mExpectedSelEnd = this.mExpectedSelStart;
            }
        }
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(keyEvent);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m5838d(int i, int i2) {
        int i3 = i2 - i;
        CharSequence charSequenceM5815a = m5815a(i3 + NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        this.f4587d.setLength(0);
        if (!TextUtils.isEmpty(charSequenceM5815a)) {
            int iMax = Math.max(charSequenceM5815a.length() - (this.mExpectedSelStart - i), 0);
            this.f4589f.append(charSequenceM5815a.subSequence(iMax, charSequenceM5815a.length()));
            m5806b(this.f4589f);
            this.f4587d.append(charSequenceM5815a.subSequence(0, iMax));
        }
        this.f4590g = i3;
        CharSequence charSequenceM5830b = m5830b(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        this.f4588e.setLength(0);
        if (!TextUtils.isEmpty(charSequenceM5830b)) {
            this.f4588e.append(charSequenceM5830b.subSequence(Math.max(i2 - this.mExpectedSelStart, 0), charSequenceM5830b.length()));
        }
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.setComposingRegion(i, i2);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m5846j() {
        if (this.f4589f.length() < 0 || this.f4590g <= this.f4589f.length()) {
            return;
        }
        this.f4590g = this.f4589f.length();
        m5810y();
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            int i = this.f4590g;
            if (i > 0) {
                int i2 = this.mExpectedSelStart;
                inputConnection.setComposingRegion(i2 - i, i2);
            } else {
                inputConnection.finishComposingText();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5833b(CharSequence charSequence, int i) {
        if (this.mIC != null) {
            m5804a(this.mExpectedSelStart - this.f4589f.length(), this.f4590g, charSequence, b.COMPOSING);
        }
        this.mExpectedSelStart += charSequence.length() - this.f4589f.length();
        this.mExpectedSelEnd = this.mExpectedSelStart;
        this.f4589f.setLength(0);
        this.f4589f.append(charSequence);
        this.f4590g = this.f4589f.length();
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.setComposingText(charSequence, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean setSelection(int i, int i2) {
        if (i < 0 || i2 < 0) {
            return false;
        }
        this.mExpectedSelStart = i;
        this.mExpectedSelEnd = i2;
        InputConnection inputConnection = this.mIC;
        if (inputConnection == null || inputConnection.setSelection(i, i2)) {
            return m5809x();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void commitCorrection(CorrectionInfo correctionInfo) {
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.commitCorrection(correctionInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public void commitCompletion(CompletionInfo completionInfo) {
        CharSequence text = completionInfo.getText();
        if (text == null) {
            text = "";
        }
        this.f4587d.append(text);
        this.mExpectedSelStart += text.length() - this.f4589f.length();
        this.mExpectedSelEnd = this.mExpectedSelStart;
        this.f4589f.setLength(0);
        this.f4590g = 0;
        InputConnection inputConnection = this.mIC;
        if (inputConnection != null) {
            inputConnection.commitCompletion(completionInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public PrevWordsInfo getPrevWordsInfoFromNthPreviousWord(SpacingAndPunctuations spacingAndPunctuations, int i) {
        PrevWordsInfo prevWordsInfo = PrevWordsInfo.EMPTY_PREV_WORDS_INFO;
        prevWordsInfo.m4218a(m5858v());
        prevWordsInfo.m4219b(m5859w());
        return prevWordsInfo;
    }

    /* JADX INFO: renamed from: a */
    private static boolean isPartOfCompositionForScript(int i, SpacingAndPunctuations spacingAndPunctuations, int i2) {
        return spacingAndPunctuations.m5195c(i) || (!spacingAndPunctuations.m5191a(i) && ScriptUtils.isLetterPartOfScript(i, i2));
    }

    /* JADX INFO: renamed from: a */
    public C0875ap m5813a(CharSequence charSequence, SpacingAndPunctuations spacingAndPunctuations, int i) {
        if (charSequence == null) {
            return null;
        }
        if (sameAsTextBeforeCursor(charSequence)) {
            int length = charSequence.length();
            return new C0875ap(SpannableStringUtils.concatWithNonParagraphSuggestionSpansOnly(charSequence), 0, length, length, false);
        }
        return m5829b(spacingAndPunctuations, i);
    }

    /* JADX INFO: renamed from: b */
    public C0875ap m5829b(SpacingAndPunctuations spacingAndPunctuations, int i) {
        int i2;
        int i3;
        int length;
        CharSequence charSequenceM5815a = m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 1);
        CharSequence charSequenceM5830b = m5830b(NuanceSDK.MAX_CONTEXT_LENGTH, 1);
        if (charSequenceM5815a == null || charSequenceM5830b == null) {
            return null;
        }
        int iM5739a = charSequenceM5815a.length() > 0 ? EmojiUtils.m5739a(true, charSequenceM5815a, Character.codePointBefore(charSequenceM5815a, charSequenceM5815a.length())) : 0;
        if (charSequenceM5815a.length() > 0 && !spacingAndPunctuations.mCurrentLanguageHasSpaces && iM5739a == 0) {
            List<String> sequence = BlackBerryTokenizer.toSequence(new BlackBerryTokenizer(C0732s.m4875a().getPrimaryLanguage()).split(charSequenceM5815a.toString()));
            int size = sequence.size();
            if (size <= 0 || (length = sequence.get(size - 1).length()) <= 0) {
                return null;
            }
            int length2 = charSequenceM5815a.length() - length;
            return new C0875ap(charSequenceM5815a, length2, charSequenceM5815a.length(), charSequenceM5815a.length(), SpannableStringUtils.hasUrlSpans(charSequenceM5815a, length2, charSequenceM5815a.length()));
        }
        int length3 = charSequenceM5815a.length();
        while (true) {
            if (length3 <= 0) {
                i2 = 0;
                break;
            }
            int iCodePointBefore = Character.codePointBefore(charSequenceM5815a, length3);
            if (iM5739a == 0) {
                if (!isPartOfCompositionForScript(iCodePointBefore, spacingAndPunctuations, i) && !Character.isDigit(iCodePointBefore)) {
                    i2 = (Character.isWhitespace(iCodePointBefore) ? 1 : 0) + 0;
                    break;
                }
                length3--;
                if (Character.isSupplementaryCodePoint(iCodePointBefore)) {
                    length3--;
                }
            } else {
                i2 = (Character.isWhitespace(iCodePointBefore) ? 1 : 0) + 0;
                break;
            }
        }
        int i4 = i2 + (length3 == 0 ? 1 : 0);
        int i5 = -1;
        while (true) {
            i5++;
            if (i5 >= charSequenceM5830b.length()) {
                break;
            }
            int iCodePointAt = Character.codePointAt(charSequenceM5830b, i5);
            if (!isPartOfCompositionForScript(iCodePointAt, spacingAndPunctuations, i) && !Character.isDigit(iCodePointAt)) {
                i4 += Character.isWhitespace(iCodePointAt) ? 1 : 0;
                break;
            }
            if (Character.isSupplementaryCodePoint(iCodePointAt)) {
                i5++;
            }
        }
        boolean z = i4 + (i5 == charSequenceM5830b.length() ? 1 : 0) < 2;
        int length4 = z ? charSequenceM5815a.length() : 0;
        while (length4 > 0) {
            int iCodePointBefore2 = Character.codePointBefore(charSequenceM5815a, length4);
            if (Character.isWhitespace(iCodePointBefore2)) {
                break;
            }
            length4--;
            if (Character.isSupplementaryCodePoint(iCodePointBefore2)) {
                length4--;
            }
        }
        int length5 = z ? -1 : charSequenceM5830b.length();
        while (true) {
            length5++;
            if (length5 >= charSequenceM5830b.length()) {
                break;
            }
            int iCodePointAt2 = Character.codePointAt(charSequenceM5830b, length5);
            if (Character.isWhitespace(iCodePointAt2)) {
                break;
            }
            if (Character.isSupplementaryCodePoint(iCodePointAt2)) {
                length5++;
            }
        }
        if (!z || (length3 == length4 && i5 == length5)) {
            i3 = length3;
            length5 = i5;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequenceM5815a.subSequence(length4, charSequenceM5815a.length()));
            sb.append(charSequenceM5830b.subSequence(0, length5));
            if (StringUtils.m5480b(sb) || StringUtils.m5485c(sb)) {
                i3 = length4;
            } else {
                i3 = length3;
                length5 = i5;
            }
        }
        return new C0875ap(SpannableStringUtils.concatWithNonParagraphSuggestionSpansOnly(charSequenceM5815a, charSequenceM5830b), i3, charSequenceM5815a.length() + length5, charSequenceM5815a.length(), SpannableStringUtils.hasUrlSpans(charSequenceM5815a, i3, charSequenceM5815a.length()) || SpannableStringUtils.hasUrlSpans(charSequenceM5830b, 0, length5));
    }

    /* JADX INFO: renamed from: a */
    public boolean m5825a(SpacingAndPunctuations spacingAndPunctuations) {
        if (m5834b(spacingAndPunctuations)) {
            return true;
        }
        String string = this.f4587d.toString();
        int length = string.length();
        int iCodePointBefore = length == 0 ? -1 : string.codePointBefore(length);
        if (spacingAndPunctuations.m5195c(iCodePointBefore)) {
            int iCharCount = length - Character.charCount(iCodePointBefore);
            iCodePointBefore = iCharCount == 0 ? -1 : string.codePointBefore(iCharCount);
        }
        return (-1 == iCodePointBefore || spacingAndPunctuations.m5191a(iCodePointBefore) || spacingAndPunctuations.m5195c(iCodePointBefore)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5834b(SpacingAndPunctuations spacingAndPunctuations) {
        CharSequence charSequenceM5830b = m5830b(1, 0);
        if (TextUtils.isEmpty(charSequenceM5830b)) {
            return false;
        }
        int iCodePointAt = Character.codePointAt(charSequenceM5830b, 0);
        return (spacingAndPunctuations.m5191a(iCodePointAt) || spacingAndPunctuations.m5195c(iCodePointAt)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5827a(String str) {
        CharSequence charSequenceM5830b = m5830b(1, 0);
        if (TextUtils.isEmpty(charSequenceM5830b)) {
            return false;
        }
        return (str == null || str.indexOf(Character.codePointAt(charSequenceM5830b, 0)) == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m5837c(SpacingAndPunctuations spacingAndPunctuations) {
        CharSequence charSequenceM5815a = m5815a(1, 0);
        if (TextUtils.isEmpty(charSequenceM5815a)) {
            return false;
        }
        int iCodePointAt = Character.codePointAt(charSequenceM5815a, 0);
        return (spacingAndPunctuations.m5191a(iCodePointAt) || spacingAndPunctuations.m5195c(iCodePointAt)) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public void m5847k() {
        if (32 == m5844h()) {
            m5836c(1, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean sameAsTextBeforeCursor(CharSequence charSequence) {
        return TextUtils.equals(charSequence, m5815a(charSequence.length(), 0));
    }

    /* JADX INFO: renamed from: l */
    public boolean m5848l() {
        if (!TextUtils.equals(". ", m5815a(2, 0))) {
            Log.d(TAG, "Tried to revert double-space combo but we didn't find \". \" just before the cursor.");
            return false;
        }
        m5836c(2, 0);
        m5821a(" ", 1);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean m5849m() {
        CharSequence charSequenceM5815a = m5815a(2, 0);
        if (TextUtils.isEmpty(charSequenceM5815a) || ' ' != charSequenceM5815a.charAt(1)) {
            Log.d(TAG, "Tried to revert a swap of punctuation but we didn't find a space just before the cursor.");
            return false;
        }
        m5836c(2, 0);
        m5821a(" " + ((Object) charSequenceM5815a.subSequence(0, 1)), 1);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean isBelatedExpectedUpdate(int i, int i2, int i3, int i4) {
        if (this.mExpectedSelStart == i2 && this.mExpectedSelEnd == i4) {
            return true;
        }
        return !(this.mExpectedSelStart == i && this.mExpectedSelEnd == i3 && (i != i2 || i3 != i4)) && i2 == i4 && (i2 - i) * (this.mExpectedSelStart - i2) >= 0 && (i4 - i3) * (this.mExpectedSelEnd - i4) >= 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m5850n() {
        return StringUtils.m5480b(this.f4587d);
    }

    /* JADX INFO: renamed from: o */
    public boolean m5851o() {
        return StringUtils.m5490f(this.f4587d);
    }

    /* JADX INFO: renamed from: p */
    public void m5852p() {
        CharSequence charSequenceM5815a = m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        if (charSequenceM5815a == null) {
            this.mExpectedSelEnd = -1;
            this.mExpectedSelStart = -1;
            return;
        }
        int length = charSequenceM5815a.length();
        if (length < 1024) {
            int i = this.mExpectedSelStart;
            if (length > i || i < 1024) {
                boolean z = this.mExpectedSelStart == this.mExpectedSelEnd;
                this.mExpectedSelStart = length;
                if (z || this.mExpectedSelStart > this.mExpectedSelEnd) {
                    this.mExpectedSelEnd = this.mExpectedSelStart;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public int getExpectedSelStart() {
        return this.mExpectedSelStart;
    }

    /* JADX INFO: renamed from: r */
    public int getExpectedSelEnd() {
        return this.mExpectedSelEnd;
    }

    /* JADX INFO: renamed from: s */
    public boolean m5855s() {
        return this.mExpectedSelEnd != this.mExpectedSelStart;
    }

    /* JADX INFO: renamed from: t */
    public boolean m5856t() {
        return -1 != this.mExpectedSelStart;
    }

    /* JADX INFO: renamed from: a */
    public boolean requestCursorUpdates(boolean z, boolean z2) {
        this.mIC = this.mParent.getCurrentInputConnection();
        InputConnection inputConnection = this.mIC;
        boolean z3 = false;
        boolean zRequestCursorUpdates = inputConnection != null ? InputConnectionCompatUtils.requestCursorUpdates(inputConnection, z, z2) : false;
        if (zRequestCursorUpdates && z) {
            z3 = true;
        }
        this.f4601r = z3;
        return zRequestCursorUpdates;
    }

    /* JADX INFO: renamed from: u */
    public boolean m5857u() {
        return this.f4601r;
    }

    /* JADX INFO: renamed from: v */
    public String m5858v() {
        StringBuilder sb = new StringBuilder(this.f4587d.toString());
        int length = sb.length();
        if (length <= 0) {
            return null;
        }
        if (length > 146) {
            return sb.substring(length - 146);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    public String m5859w() {
        return this.f4588e.toString();
    }
}
