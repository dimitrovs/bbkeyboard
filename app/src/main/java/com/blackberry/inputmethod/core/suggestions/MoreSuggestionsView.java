package com.blackberry.inputmethod.core.suggestions;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardActionListener;
import com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class MoreSuggestionsView extends MoreKeysKeyboardView {

    /* JADX INFO: renamed from: e */
    private static final String f4295e = "MoreSuggestionsView";

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.MoreSuggestionsView$a */
    public static abstract class AbstractC0827a extends KeyboardActionListener.a {
        /* JADX INFO: renamed from: a */
        public abstract void mo5307a(SuggestedWords.SuggestedWordInfo suggestedWordInfo);
    }

    public MoreSuggestionsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.moreKeysKeyboardViewStyle);
    }

    public MoreSuggestionsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView, com.blackberry.inputmethod.keyboard.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        super.setKeyboard(keyboard);
        if (this.f5080d != null) {
            this.f5080d.m3820b(R.string.spoken_open_more_suggestions);
            this.f5080d.m3821c(R.string.spoken_close_more_suggestions);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView
    protected int getDefaultCoordX() {
        return ((MoreSuggestions) getKeyboard()).f5309e / 2;
    }

    /* JADX INFO: renamed from: a */
    public void updateKeyboardGeometry(int i) {
        updateKeyDrawParams(i);
    }

    /* JADX INFO: renamed from: a */
    public void adjustVerticalCorrectionForModalMode() {
        this.f5078b.setKeyboard(getKeyboard(), -getPaddingLeft(), -getPaddingTop());
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView
    /* JADX INFO: renamed from: a */
    protected void mo5306a(Key key, int i, int i2, long j) {
        if (!(key instanceof MoreSuggestions.c)) {
            Log.e(f4295e, "Expected key is MoreSuggestionKey, but found " + key.getClass().getName());
            return;
        }
        Keyboard keyboard = getKeyboard();
        if (!(keyboard instanceof MoreSuggestions)) {
            Log.e(f4295e, "Expected keyboard is MoreSuggestions, but found " + keyboard.getClass().getName());
            return;
        }
        SuggestedWords suggestedWords = ((MoreSuggestions) keyboard).f4340a;
        int i3 = ((MoreSuggestions.c) key).f4346a;
        if (i3 < 0 || i3 >= suggestedWords.size()) {
            Log.e(f4295e, "Selected suggestion has an illegal index: " + i3);
            return;
        }
        if (!(this.f5079c instanceof AbstractC0827a)) {
            Log.e(f4295e, "Expected mListener is MoreSuggestionsListener, but found " + this.f5079c.getClass().getName());
            return;
        }
        ((AbstractC0827a) this.f5079c).mo5307a(suggestedWords.getInfo(i3));
    }
}
