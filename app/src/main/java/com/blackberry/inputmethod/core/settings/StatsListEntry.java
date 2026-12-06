package com.blackberry.inputmethod.core.settings;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class StatsListEntry extends RelativeLayout {

    /* JADX INFO: renamed from: d */
    private static final String f3891d = "com.blackberry.inputmethod.core.settings.StatsListEntry";

    /* JADX INFO: renamed from: a */
    ImageView mStatsEntryIcon;

    /* JADX INFO: renamed from: b */
    TextView mStatsEntryTitle;

    /* JADX INFO: renamed from: c */
    TextView mStatsEntryCount;

    public StatsListEntry(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4941a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m4941a(Context context, AttributeSet attributeSet) {
        View.inflate(context, R.layout.stats_list_entry, this);
        setDescendantFocusability(393216);
        this.mStatsEntryIcon = (ImageView) findViewById(R.id.statsEntryIcon);
        this.mStatsEntryTitle = (TextView) findViewById(R.id.statsEntryTitle);
        this.mStatsEntryCount = (TextView) findViewById(R.id.statsEntryCount);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1123a.a.StatsListEntry, 0, 0);
            Drawable drawable = null;
            String string = "";
            String string2 = "";
            try {
                try {
                    drawable = typedArrayObtainStyledAttributes.getDrawable(1);
                    string = typedArrayObtainStyledAttributes.getString(2);
                    string2 = typedArrayObtainStyledAttributes.getString(0);
                } catch (Exception unused) {
                    C0861ab.m5527a(f3891d, "Error loading attributes.");
                }
                typedArrayObtainStyledAttributes.recycle();
                setStatTitle(string);
                setStatCount(string2);
                setStatIcon(drawable);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
    }

    public void setStatIcon(Drawable drawable) {
        if (drawable != null) {
            this.mStatsEntryIcon.setImageDrawable(drawable);
        }
    }

    public void setStatCount(String str) {
        this.mStatsEntryCount.setText(str);
    }

    public void setStatTitle(String str) {
        this.mStatsEntryTitle.setText(str);
    }
}
