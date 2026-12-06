package com.blackberry.widget.viewCarousel;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ViewCarouselOverlay extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private ImageButton f7055a;

    /* JADX INFO: renamed from: b */
    private ImageButton f7056b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f7057c;

    /* JADX INFO: renamed from: d */
    private TextView f7058d;

    /* JADX INFO: renamed from: e */
    private TextView f7059e;

    /* JADX INFO: renamed from: f */
    private ArrayList<Integer> f7060f;

    /* JADX INFO: renamed from: g */
    private ViewOnClickListenerC1176e f7061g;

    /* JADX INFO: renamed from: h */
    private boolean f7062h;

    /* JADX INFO: renamed from: i */
    private boolean f7063i;

    /* JADX INFO: renamed from: j */
    private boolean f7064j;

    /* JADX INFO: renamed from: k */
    private boolean f7065k;

    /* JADX INFO: renamed from: l */
    private boolean f7066l;

    /* JADX INFO: renamed from: m */
    private int mIndex;

    /* JADX INFO: renamed from: n */
    private int mIntroSlideIndex;

    public ViewCarouselOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIndex = 0;
        m8220a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m8220a(Context context) {
        addView(((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C1173b.d.view_carousel_overlay, (ViewGroup) null));
        this.f7060f = new ArrayList<>();
        this.f7055a = (ImageButton) findViewById(C1173b.c.slidesOverlayButtonNext);
        this.f7056b = (ImageButton) findViewById(C1173b.c.slidesOverlayButtonPrevious);
        this.f7058d = (TextView) findViewById(C1173b.c.slidesOverlayButtonOkGotIt);
        this.f7057c = (LinearLayout) findViewById(C1173b.c.slidesOverlayDots);
        this.f7059e = (TextView) findViewById(C1173b.c.slidesOverlayButtonSkip);
        this.f7061g = null;
        this.f7064j = true;
        this.f7063i = true;
        this.f7062h = true;
        this.f7065k = true;
        this.f7066l = true;
        this.mIntroSlideIndex = 0;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            this.f7055a.setImageDrawable(getResources().getDrawable(C1173b.b.view_carousel_left));
            this.f7056b.setImageDrawable(getResources().getDrawable(C1173b.b.view_carousel_right));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            m8221a(this.f7055a, C1173b.b.view_carousel_ripple);
            m8221a(this.f7056b, C1173b.b.view_carousel_ripple);
            m8221a(this.f7058d, C1173b.b.view_carousel_ripple);
            m8221a(this.f7059e, C1173b.b.view_carousel_ripple);
            return;
        }
        this.f7055a.setBackgroundColor(0);
        this.f7056b.setBackgroundColor(0);
        this.f7058d.setBackgroundColor(0);
        this.f7059e.setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    private void m8221a(View view, int i) {
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        view.setBackgroundResource(i);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public void setListener(ViewOnClickListenerC1176e viewOnClickListenerC1176e) {
        this.f7061g = viewOnClickListenerC1176e;
        this.f7055a.setOnClickListener(viewOnClickListenerC1176e);
        this.f7056b.setOnClickListener(viewOnClickListenerC1176e);
        this.f7058d.setOnClickListener(viewOnClickListenerC1176e);
        this.f7059e.setOnClickListener(viewOnClickListenerC1176e);
    }

    public void setPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setPaddingDp(int i) {
        setPadding((int) ((getResources().getDisplayMetrics().density * i) + 0.5f));
    }

    public void setDisplayOptions(int i) {
        if (i < 0) {
            i = 0;
        }
        if ((i & 2) == 2) {
            this.f7063i = true;
            this.f7055a.setVisibility(0);
        } else {
            this.f7063i = false;
            this.f7055a.setVisibility(4);
        }
        if ((i & 8) == 8) {
            this.f7065k = true;
        } else {
            this.f7065k = false;
        }
        if ((i & 16) == 16) {
            this.f7066l = true;
        } else {
            this.f7066l = false;
        }
        if ((i & 1) == 1) {
            this.f7062h = true;
            this.f7056b.setVisibility(0);
        } else {
            this.f7062h = false;
            this.f7056b.setVisibility(4);
        }
        if ((i & 4) == 4) {
            this.f7064j = true;
            this.f7057c.setVisibility(0);
        } else {
            this.f7064j = false;
            this.f7057c.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: a */
    void m8222a(int i, int i2) {
        if (i2 < i || i2 < 0) {
            return;
        }
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            if (this.f7063i) {
                if (i >= i2 - 1) {
                    this.f7055a.setVisibility(8);
                } else {
                    this.f7055a.setVisibility(0);
                }
            }
            if (this.f7065k) {
                if (i >= i2 - 1) {
                    this.f7058d.setVisibility(0);
                } else {
                    this.f7058d.setVisibility(8);
                }
            }
            if (this.f7062h) {
                if (i == 0) {
                    this.f7056b.setVisibility(4);
                } else {
                    this.f7056b.setVisibility(0);
                }
            }
            if (this.f7066l && i == this.mIntroSlideIndex) {
                this.f7059e.setVisibility(0);
            } else {
                this.f7059e.setVisibility(4);
            }
        } else {
            if (this.f7063i) {
                if (i > 0) {
                    this.f7055a.setVisibility(0);
                } else {
                    this.f7055a.setVisibility(8);
                }
            }
            if (this.f7065k) {
                if (i == 0) {
                    this.f7058d.setVisibility(0);
                } else {
                    this.f7058d.setVisibility(8);
                }
            }
            if (this.f7062h) {
                if (i >= i2 - 1) {
                    this.f7056b.setVisibility(4);
                } else {
                    this.f7056b.setVisibility(0);
                }
            }
            if (this.f7066l && i == (i2 - 1) - this.mIntroSlideIndex) {
                this.f7059e.setVisibility(0);
            } else {
                this.f7059e.setVisibility(4);
            }
        }
        m8223b(i, i2);
    }

    /* JADX INFO: renamed from: b */
    void m8223b(int i, int i2) {
        if (i >= i2 || i2 < 0) {
            return;
        }
        int i3 = this.mIndex;
        this.mIndex = i;
        if (!this.f7064j) {
            if (this.f7057c.getChildCount() != 0) {
                this.f7057c.removeAllViews();
                this.f7060f.clear();
                return;
            }
            return;
        }
        while (this.f7057c.getChildCount() > i2) {
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
                LinearLayout linearLayout = this.f7057c;
                linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
                this.f7060f.remove(this.f7057c.getChildCount() - 1);
            } else {
                this.f7057c.removeViewAt(0);
                this.f7060f.remove(0);
            }
        }
        while (this.f7057c.getChildCount() < i2) {
            C1172a c1172a = new C1172a(getContext());
            c1172a.setImageDrawable(getResources().getDrawable(C1173b.b.view_carousel_dot));
            Integer numValueOf = Integer.valueOf(generateViewId());
            this.f7060f.add(numValueOf);
            c1172a.setId(numValueOf.intValue());
            c1172a.m8225a(this.f7057c.getChildCount());
            c1172a.setOnClickListener(this.f7061g);
            c1172a.setContentDescription(getResources().getString(C1173b.e.view_carousel_button_description, Integer.valueOf(c1172a.m8224a() + 1)));
            if (Build.VERSION.SDK_INT >= 21) {
                m8221a(c1172a, C1173b.b.view_carousel_ripple);
            } else {
                c1172a.setBackgroundColor(0);
            }
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C1173b.a.view_carousel_overlay_horizontal_spacing);
            c1172a.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
                this.f7057c.addView(c1172a);
            } else {
                this.f7057c.addView(c1172a, 0);
            }
        }
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            if (i3 < i2 && i3 >= 0) {
                C1172a c1172a2 = (C1172a) this.f7057c.getChildAt(i3);
                c1172a2.setImageResource(C1173b.b.view_carousel_dot);
                c1172a2.setContentDescription(getResources().getString(C1173b.e.view_carousel_button_description, Integer.valueOf(i3 + 1)));
            }
            int i4 = this.mIndex;
            if (i4 >= 0) {
                C1172a c1172a3 = (C1172a) this.f7057c.getChildAt(i4);
                c1172a3.setImageResource(C1173b.b.view_carousel_selected_dot);
                c1172a3.setContentDescription(getResources().getString(C1173b.e.view_carousel_button_description_selected, Integer.valueOf(this.mIndex + 1)));
                return;
            }
            return;
        }
        if (i3 < i2 && i3 >= 0) {
            LinearLayout linearLayout2 = this.f7057c;
            C1172a c1172a4 = (C1172a) linearLayout2.getChildAt((linearLayout2.getChildCount() - i3) - 1);
            c1172a4.setImageResource(C1173b.b.view_carousel_dot);
            c1172a4.setContentDescription(getResources().getString(C1173b.e.view_carousel_button_description, Integer.valueOf(i3 + 1)));
        }
        if (this.mIndex >= 0) {
            LinearLayout linearLayout3 = this.f7057c;
            C1172a c1172a5 = (C1172a) linearLayout3.getChildAt((linearLayout3.getChildCount() - this.mIndex) - 1);
            c1172a5.setImageResource(C1173b.b.view_carousel_selected_dot);
            c1172a5.setContentDescription(getResources().getString(C1173b.e.view_carousel_button_description_selected, Integer.valueOf(this.mIndex + 1)));
        }
    }

    void setIntroSlideIndex(int i) {
        this.mIntroSlideIndex = i;
    }

    int getIndex() {
        return this.mIndex;
    }

    int getMax() {
        return this.f7057c.getChildCount();
    }
}
