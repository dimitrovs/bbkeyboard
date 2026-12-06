package com.blackberry.widget.p067a;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.widget.a.k */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
final class C1159k extends RelativeLayout implements InterfaceC1154f {

    /* JADX INFO: renamed from: b */
    private static final String f6953b = "k";

    /* JADX INFO: renamed from: a */
    C1161m f6954a;

    /* JADX INFO: renamed from: c */
    private final View f6955c;

    /* JADX INFO: renamed from: d */
    private final View f6956d;

    /* JADX INFO: renamed from: e */
    private final TextView f6957e;

    /* JADX INFO: renamed from: f */
    private boolean f6958f;

    /* JADX INFO: renamed from: g */
    private final boolean f6959g;

    /* JADX INFO: renamed from: h */
    private final ViewOnClickListenerC1151c f6960h;

    /* JADX INFO: renamed from: i */
    private int f6961i;

    /* JADX INFO: renamed from: j */
    private boolean f6962j;

    C1159k(Context context, C1158j c1158j, ViewOnClickListenerC1151c viewOnClickListenerC1151c, int[] iArr) {
        super(context);
        this.f6954a = null;
        setPadding(16, 16, 16, 16);
        this.f6959g = (context.getApplicationInfo().flags & 2) != 0;
        this.f6960h = viewOnClickListenerC1151c;
        this.f6960h.m8092d(this);
        int[] iArr2 = {0, 0, 0};
        m8140a(c1158j.m8116g(), iArr, iArr2);
        this.f6961i = iArr2[0];
        setBackgroundColor(iArr2[0]);
        C1157i c1157i = new C1157i(context);
        this.f6955c = m8138a(c1157i, c1158j.m8117h(), viewOnClickListenerC1151c);
        this.f6957e = m8139a(c1157i, c1158j.m8106f(), iArr2, this.f6955c);
        this.f6956d = m8136a(c1157i, c1158j.m8119j(), iArr2, viewOnClickListenerC1151c);
        TextView textView = this.f6957e;
        if (textView != null && this.f6956d != null) {
            ((RelativeLayout.LayoutParams) textView.getLayoutParams()).addRule(0, this.f6956d.getId());
        }
        this.f6962j = c1158j.m8106f().f6911c;
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        List<CharSequence> text = accessibilityEventObtain.getText();
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(R.string.dialog_alert_title));
        TextView textView2 = this.f6957e;
        sb.append((Object) (textView2 != null ? textView2.getText() : null));
        text.add(sb.toString());
        accessibilityEventObtain.setSource(this);
        accessibilityEventObtain.setClassName(getClass().getName());
        accessibilityEventObtain.setPackageName(getContext().getPackageName());
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(getContext().getString(R.string.dialog_alert_title));
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence text = this.f6957e.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        accessibilityEvent.getText().add(text);
    }

    /* JADX INFO: renamed from: a */
    private void m8140a(C1158j.j jVar, int[] iArr, int[] iArr2) {
        int i;
        int i2;
        int resourceId;
        if (jVar.f6949a == EnumC1152d.CUSTOM) {
            if (jVar.f6950b == 0) {
                iArr2[0] = jVar.f6952d;
                if (jVar.f6951c == C1158j.f.BRIGHT) {
                    i2 = C1160l.b.FontColors_Bright;
                    i = 0;
                } else if (jVar.f6951c == C1158j.f.DARK) {
                    i2 = C1160l.b.FontColors_Dark;
                    i = 0;
                } else {
                    throw new UnsupportedOperationException("Only dark or bright font colors allowed");
                }
            } else {
                i = jVar.f6950b;
                i2 = 0;
            }
        } else {
            i = iArr[jVar.f6949a.ordinal()];
            i2 = 0;
        }
        if (i != 0) {
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(i, C1160l.c.AlertAppearance);
            if (this.f6959g) {
                if (typedArrayObtainStyledAttributes.getIndexCount() == 0) {
                    throw new IllegalArgumentException("Assigned style " + i + " cannot be loaded");
                }
                if (!typedArrayObtainStyledAttributes.hasValue(C1160l.c.AlertAppearance_backgroundColor)) {
                    throw new IllegalArgumentException("Assigned style " + i + " does not have a background color. Please make sure the style matches R.styleable.AlertAppearance");
                }
                if (!typedArrayObtainStyledAttributes.hasValue(C1160l.c.AlertAppearance_fontColors)) {
                    throw new IllegalArgumentException("Assigned style " + i + " does not have a style for the font colors. Please make sure the style matches R.styleable.AlertAppearance");
                }
            }
            iArr2[0] = typedArrayObtainStyledAttributes.getColor(C1160l.c.AlertAppearance_backgroundColor, -1);
            resourceId = typedArrayObtainStyledAttributes.getResourceId(C1160l.c.AlertAppearance_fontColors, -1);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            resourceId = i2;
        }
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().getTheme().obtainStyledAttributes(resourceId, C1160l.c.FontColors);
            if (this.f6959g) {
                if (!typedArrayObtainStyledAttributes2.hasValue(C1160l.c.FontColors_primaryFontColor)) {
                    throw new IllegalArgumentException("Cannot find the primary font color in style " + resourceId);
                }
                if (!typedArrayObtainStyledAttributes2.hasValue(C1160l.c.FontColors_secondaryFontColor)) {
                    throw new IllegalArgumentException("Cannot find the secondary font color in style " + resourceId);
                }
            }
            iArr2[1] = typedArrayObtainStyledAttributes2.getColor(C1160l.c.FontColors_primaryFontColor, -1);
            iArr2[2] = typedArrayObtainStyledAttributes2.getColor(C1160l.c.FontColors_secondaryFontColor, -1);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (this.f6959g) {
            if (iArr2[2] == -1) {
                throw new IllegalArgumentException("Could not resolve the background color for the alert");
            }
            if (iArr2[1] == -1) {
                throw new IllegalArgumentException("Could not resolve the primary font color for the alert");
            }
            if (iArr2[2] == -1) {
                throw new IllegalArgumentException("Could not resolve the secondary font color for the alert");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private View m8138a(C1157i c1157i, C1158j.g gVar, ViewOnClickListenerC1151c viewOnClickListenerC1151c) {
        Drawable drawableM8108a = c1157i.m8108a(gVar.f6944a, gVar.f6945b);
        if (drawableM8108a == null) {
            return null;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setId(View.generateViewId());
        imageView.setImageDrawable(drawableM8108a);
        c1157i.m8111a(imageView);
        imageView.setContentDescription(gVar.f6946c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        addView(imageView, layoutParams);
        viewOnClickListenerC1151c.m8085a(imageView);
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    private TextView m8139a(C1157i c1157i, AbstractC1156h.a aVar, int[] iArr, View view) {
        CharSequence charSequenceM8109a = c1157i.m8109a(aVar.f6909a, aVar.f6910b);
        if (charSequenceM8109a == null) {
            throw new IllegalArgumentException("No text in the alert");
        }
        TextView textView = new TextView(getContext());
        textView.setId(View.generateViewId());
        textView.setText(charSequenceM8109a);
        textView.setTextColor(iArr[1]);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = 16;
        if (view != null) {
            layoutParams.addRule(1, view.getId());
        } else {
            layoutParams.addRule(9);
        }
        layoutParams.addRule(15);
        addView(textView, layoutParams);
        return textView;
    }

    /* JADX INFO: renamed from: a */
    private View m8136a(C1157i c1157i, C1158j.c cVar, int[] iArr, ViewOnClickListenerC1151c viewOnClickListenerC1151c) {
        if (cVar.f6919a == C1158j.c.a.NONE) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(0);
        if (cVar.f6919a == C1158j.c.a.SINGLE) {
            C1158j.d dVarM8134a = cVar.f6920b.m8134a();
            View viewM8137a = m8137a(c1157i, dVarM8134a, iArr[1]);
            viewOnClickListenerC1151c.m8086a(viewM8137a, dVarM8134a.f6929d == C1158j.d.a.DISMISS);
            linearLayout.addView(viewM8137a);
        } else if (cVar.f6919a == C1158j.c.a.DUAL) {
            View viewM8137a2 = m8137a(c1157i, cVar.f6921c.m8132b(), iArr[1]);
            if (viewM8137a2 != null) {
                viewM8137a2.setAlpha(0.8f);
                viewOnClickListenerC1151c.m8091c(viewM8137a2);
                linearLayout.addView(viewM8137a2);
            }
            View viewM8137a3 = m8137a(c1157i, cVar.f6921c.m8131a(), iArr[1]);
            if (viewM8137a3 != null) {
                viewOnClickListenerC1151c.m8090b(viewM8137a3);
                linearLayout.addView(viewM8137a3);
            }
        } else {
            throw new UnsupportedOperationException("Unsupported ButtonLayout: " + cVar.f6919a.name());
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        addView(linearLayout, layoutParams);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private View m8137a(C1157i c1157i, C1158j.d dVar, int i) {
        ImageButton imageButton;
        switch (dVar.f6929d) {
            case NONE:
                return null;
            case TEXT:
                CharSequence charSequenceM8109a = c1157i.m8109a(dVar.f6926a, dVar.f6928c);
                Button button = new Button(getContext());
                button.setText(charSequenceM8109a);
                button.setTextColor(i);
                button.setBackgroundColor(0);
                if (dVar.f6932g == null || dVar.f6932g.isEmpty()) {
                    if (charSequenceM8109a == null || charSequenceM8109a.length() <= 0) {
                        return button;
                    }
                    button.setContentDescription(charSequenceM8109a);
                    return button;
                }
                button.setContentDescription(dVar.f6932g);
                return button;
            case DRAWABLE:
                Drawable drawableM8108a = c1157i.m8108a(dVar.f6927b, dVar.f6928c);
                ImageButton imageButton2 = new ImageButton(getContext());
                imageButton2.setImageDrawable(drawableM8108a);
                c1157i.m8110a(imageButton2);
                if (dVar.f6932g == null || dVar.f6932g.isEmpty()) {
                    return imageButton2;
                }
                imageButton2.setContentDescription(dVar.f6932g);
                return imageButton2;
            case DISMISS:
                Drawable drawable = getContext().getResources().getDrawable(C1160l.a.ic_close_grey600_24dp);
                if (dVar.f6930e > 0) {
                    C1161m c1161m = new C1161m(getContext(), i, dVar.f6930e, dVar.f6931f);
                    imageButton = c1161m;
                    if (dVar.f6931f) {
                        this.f6954a = c1161m;
                        imageButton = c1161m;
                    }
                } else {
                    imageButton = new ImageButton(getContext());
                }
                imageButton.setImageDrawable(drawable);
                c1157i.m8110a(imageButton);
                imageButton.setColorFilter(i);
                imageButton.setPadding(12, 12, 12, 12);
                if (dVar.f6932g == null || dVar.f6932g.isEmpty()) {
                    imageButton.setContentDescription(getContext().getString(R.string.ok));
                    return imageButton;
                }
                imageButton.setContentDescription(dVar.f6932g);
                return imageButton;
            default:
                throw new UnsupportedOperationException("Unsupported button type: " + dVar.f6929d.name());
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f6958f) {
            return;
        }
        if (this.f6957e.getLineCount() > 1 && !this.f6962j) {
            View view = this.f6955c;
            if (view != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.removeRule(14);
                layoutParams.addRule(10);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f6957e.getLayoutParams();
            layoutParams2.removeRule(0);
            layoutParams2.removeRule(15);
            layoutParams2.addRule(10);
            View view2 = this.f6956d;
            if (view2 != null) {
                ((RelativeLayout.LayoutParams) view2.getLayoutParams()).addRule(3, this.f6957e.getId());
            }
            super.onMeasure(i, i2);
        }
        this.f6958f = true;
    }

    @Override // com.blackberry.widget.p067a.InterfaceC1154f
    /* JADX INFO: renamed from: a */
    public void mo8099a(InterfaceC1154f.a aVar) {
        this.f6961i = Color.argb((int) (aVar.m8100a() * 255.0f), Color.red(this.f6961i), Color.green(this.f6961i), Color.blue(this.f6961i));
        setBackgroundColor(this.f6961i);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setAlpha(aVar.m8102b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8141a() {
        C1161m c1161m = this.f6954a;
        if (c1161m != null) {
            c1161m.m8147b();
        }
    }
}
