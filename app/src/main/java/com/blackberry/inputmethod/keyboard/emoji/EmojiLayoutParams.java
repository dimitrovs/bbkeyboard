package com.blackberry.inputmethod.keyboard.emoji;

import android.content.res.Resources;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.d */
/* JADX INFO: loaded from: classes.dex */
final class EmojiLayoutParams {

    /* JADX INFO: renamed from: a */
    public final int f5437a;

    /* JADX INFO: renamed from: b */
    public final int f5438b;

    /* JADX INFO: renamed from: c */
    public final int f5439c;

    /* JADX INFO: renamed from: d */
    public final int f5440d;

    /* JADX INFO: renamed from: e */
    public final int f5441e;

    /* JADX INFO: renamed from: f */
    private final int f5442f;

    /* JADX INFO: renamed from: g */
    private final int f5443g;

    /* JADX INFO: renamed from: h */
    private final int f5444h;

    /* JADX INFO: renamed from: i */
    private final int f5445i;

    /* JADX INFO: renamed from: j */
    private final int f5446j;

    public EmojiLayoutParams(Resources resources) {
        int iM5592b = ResourceUtils.m5592b(resources);
        int iM5585a = ResourceUtils.m5585a(resources);
        this.f5443g = (int) resources.getDimension(R.dimen.config_emoji_category_page_id_height);
        this.f5438b = ResourceUtils.m5595c(resources);
        this.f5437a = (iM5592b - resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height)) - this.f5443g;
        this.f5442f = 0;
        this.f5439c = (this.f5437a - this.f5442f) - 1;
        this.f5444h = (int) resources.getFraction(R.fraction.config_keyboard_bottom_padding_holo, iM5592b, iM5592b);
        this.f5446j = (int) resources.getFraction(R.fraction.config_keyboard_top_padding_holo, iM5592b, iM5592b);
        this.f5445i = (int) resources.getFraction(R.fraction.config_key_horizontal_gap_holo, iM5585a, iM5585a);
        this.f5441e = (int) resources.getFraction(R.fraction.config_key_vertical_gap_holo, iM5592b, iM5592b);
        int i = this.f5444h;
        int i2 = (iM5592b - i) - this.f5446j;
        int i3 = this.f5441e;
        this.f5440d = ((i2 + i3) / 4) - ((i3 - i) / 2);
    }

    /* JADX INFO: renamed from: a */
    public void setPagerProperties(ViewPager viewPager) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewPager.getLayoutParams();
        layoutParams.height = this.f5439c;
        layoutParams.bottomMargin = this.f5442f;
        viewPager.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public void m6688a(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = this.f5443g;
        view.setLayoutParams(layoutParams);
    }
}
