package com.blackberry.keyboard.p066a;

import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.view.View;
import com.blackberry.inputmethod.core.settings.C0807g;
import com.blackberry.inputmethod.core.settings.StatsListEntry;

/* JADX INFO: renamed from: com.blackberry.keyboard.a.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1128e extends ViewDataBinding {

    /* JADX INFO: renamed from: c */
    public final StatsListEntry f6725c;

    /* JADX INFO: renamed from: d */
    public final StatsListEntry f6726d;

    /* JADX INFO: renamed from: e */
    public final StatsListEntry f6727e;

    /* JADX INFO: renamed from: f */
    public final StatsListEntry f6728f;

    /* JADX INFO: renamed from: g */
    public final StatsListEntry f6729g;

    /* JADX INFO: renamed from: h */
    public final StatsListEntry f6730h;

    /* JADX INFO: renamed from: i */
    public final StatsListEntry f6731i;

    /* JADX INFO: renamed from: j */
    public final StatsListEntry f6732j;

    /* JADX INFO: renamed from: k */
    public final StatsListEntry f6733k;

    /* JADX INFO: renamed from: l */
    public final StatsListEntry f6734l;

    /* JADX INFO: renamed from: m */
    protected C0807g f6735m;

    /* JADX INFO: renamed from: a */
    public abstract void mo7947a(C0807g c0807g);

    protected AbstractC1128e(DataBindingComponent dataBindingComponent, View view, int i, StatsListEntry statsListEntry, StatsListEntry statsListEntry2, StatsListEntry statsListEntry3, StatsListEntry statsListEntry4, StatsListEntry statsListEntry5, StatsListEntry statsListEntry6, StatsListEntry statsListEntry7, StatsListEntry statsListEntry8, StatsListEntry statsListEntry9, StatsListEntry statsListEntry10) {
        super(dataBindingComponent, view, i);
        this.f6725c = statsListEntry;
        this.f6726d = statsListEntry2;
        this.f6727e = statsListEntry3;
        this.f6728f = statsListEntry4;
        this.f6729g = statsListEntry5;
        this.f6730h = statsListEntry6;
        this.f6731i = statsListEntry7;
        this.f6732j = statsListEntry8;
        this.f6733k = statsListEntry9;
        this.f6734l = statsListEntry10;
    }
}
