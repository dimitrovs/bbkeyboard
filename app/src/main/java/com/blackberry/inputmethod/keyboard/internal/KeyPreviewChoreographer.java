package com.blackberry.inputmethod.keyboard.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.ViewLayoutUtils;
import com.blackberry.inputmethod.keyboard.Key;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.u */
/* JADX INFO: loaded from: classes.dex */
public final class KeyPreviewChoreographer {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque<KeyPreviewView> mFreeKeyPreviewViews = new ArrayDeque<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<Key, KeyPreviewView> mShowingKeyPreviewViews = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final KeyPreviewDrawParams mParams;

    public KeyPreviewChoreographer(KeyPreviewDrawParams keyPreviewDrawParams) {
        this.mParams = keyPreviewDrawParams;
    }

    /* JADX INFO: renamed from: a */
    public KeyPreviewView getKeyPreviewView(Key key, ViewGroup viewGroup) {
        KeyPreviewView keyPreviewViewRemove = this.mShowingKeyPreviewViews.remove(key);
        if (keyPreviewViewRemove != null) {
            return keyPreviewViewRemove;
        }
        KeyPreviewView keyPreviewViewPoll = this.mFreeKeyPreviewViews.poll();
        if (keyPreviewViewPoll != null) {
            return keyPreviewViewPoll;
        }
        KeyPreviewView keyPreviewView = new KeyPreviewView(viewGroup.getContext(), null);
        keyPreviewView.setBackgroundResource(this.mParams.mPreviewBackgroundResId);
        viewGroup.addView(keyPreviewView, ViewLayoutUtils.newLayoutParam(viewGroup, 0, 0));
        return keyPreviewView;
    }

    /* JADX INFO: renamed from: a */
    public void dismissAllKeyPreviews() {
        Iterator it = new HashSet(this.mShowingKeyPreviewViews.keySet()).iterator();
        while (it.hasNext()) {
            dismissKeyPreview((Key) it.next(), false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void dismissKeyPreview(Key key, boolean z) {
        KeyPreviewView keyPreviewView;
        if (key == null || (keyPreviewView = this.mShowingKeyPreviewViews.get(key)) == null) {
            return;
        }
        Object tag = keyPreviewView.getTag();
        if (z && (tag instanceof a)) {
            ((a) tag).m7429b();
            return;
        }
        this.mShowingKeyPreviewViews.remove(key);
        if (tag instanceof Animator) {
            ((Animator) tag).cancel();
        }
        keyPreviewView.setTag(null);
        keyPreviewView.setVisibility(4);
        this.mFreeKeyPreviewViews.add(keyPreviewView);
    }

    /* JADX INFO: renamed from: a */
    public void placeAndShowKeyPreview(Key key, KeyboardIconsSet keyboardIconsSet, KeyDrawParams keyDrawParams, int i, int[] iArr, ViewGroup viewGroup, boolean z) {
        KeyPreviewView keyPreviewView = getKeyPreviewView(key, viewGroup);
        placeKeyPreview(key, keyPreviewView, keyboardIconsSet, keyDrawParams, i, iArr);
        showKeyPreview(key, keyPreviewView, z);
    }

    /* JADX INFO: renamed from: a */
    private void placeKeyPreview(Key key, KeyPreviewView keyPreviewView, KeyboardIconsSet keyboardIconsSet, KeyDrawParams keyDrawParams, int i, int[] iArr) {
        int i2;
        keyPreviewView.setPreviewVisual(key, keyboardIconsSet, keyDrawParams);
        keyPreviewView.measure(-2, -2);
        this.mParams.setGeometry(keyPreviewView);
        int measuredWidth = keyPreviewView.getMeasuredWidth();
        int i3 = this.mParams.mPreviewHeight;
        int i4 = 2;
        int iM6218ad = (key.m6218ad() - ((measuredWidth - key.m6219ae()) / 2)) + C0887g.m5682a(iArr);
        if (iM6218ad < 0) {
            i2 = 0;
            i4 = 1;
        } else {
            i2 = i - measuredWidth;
            if (iM6218ad <= i2) {
                i2 = iM6218ad;
                i4 = 0;
            }
        }
        keyPreviewView.setPreviewBackground(key.getMoreKeys() != null, i4);
        ViewLayoutUtils.placeViewAt(keyPreviewView, i2, (key.mo6217ac() - i3) + this.mParams.mPreviewOffset + C0887g.m5690b(iArr), measuredWidth, i3);
        keyPreviewView.setPivotX(measuredWidth / 2.0f);
        keyPreviewView.setPivotY(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void showKeyPreview(Key key, KeyPreviewView keyPreviewView, boolean z) {
        if (!z) {
            keyPreviewView.setVisibility(0);
            this.mShowingKeyPreviewViews.put(key, keyPreviewView);
        } else {
            a aVar = new a(m7423a(key, keyPreviewView), m7422b(key, keyPreviewView));
            keyPreviewView.setTag(aVar);
            aVar.m7428a();
        }
    }

    /* JADX INFO: renamed from: a */
    public Animator m7423a(final Key key, final KeyPreviewView keyPreviewView) {
        Animator animatorM7436b = this.mParams.m7436b(keyPreviewView);
        animatorM7436b.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.keyboard.internal.u.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                KeyPreviewChoreographer.this.showKeyPreview(key, keyPreviewView, false);
            }
        });
        return animatorM7436b;
    }

    /* JADX INFO: renamed from: b */
    private Animator m7422b(final Key key, KeyPreviewView keyPreviewView) {
        Animator animatorM7438c = this.mParams.m7438c(keyPreviewView);
        animatorM7438c.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.keyboard.internal.u.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                KeyPreviewChoreographer.this.dismissKeyPreview(key, false);
            }
        });
        return animatorM7438c;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.u$a */
    private static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private final Animator f6265a;

        /* JADX INFO: renamed from: b */
        private final Animator f6266b;

        public a(Animator animator, Animator animator2) {
            this.f6265a = animator;
            this.f6266b = animator2;
        }

        /* JADX INFO: renamed from: a */
        public void m7428a() {
            this.f6265a.start();
        }

        /* JADX INFO: renamed from: b */
        public void m7429b() {
            if (this.f6265a.isRunning()) {
                this.f6265a.addListener(this);
            } else {
                this.f6266b.start();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6266b.start();
        }
    }
}
