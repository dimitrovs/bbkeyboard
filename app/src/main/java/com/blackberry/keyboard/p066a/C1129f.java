package com.blackberry.keyboard.p066a;

import android.databinding.DataBindingComponent;
import android.databinding.ObservableField;
import android.databinding.ViewDataBinding;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.blackberry.inputmethod.core.settings.C0807g;
import com.blackberry.inputmethod.core.settings.StatsListEntry;

/* JADX INFO: renamed from: com.blackberry.keyboard.a.f */
/* JADX INFO: loaded from: classes.dex */
public class C1129f extends AbstractC1128e {

    /* JADX INFO: renamed from: n */
    private static final ViewDataBinding.IncludedLayouts f6736n = null;

    /* JADX INFO: renamed from: o */
    private static final SparseIntArray f6737o = null;

    /* JADX INFO: renamed from: p */
    private final ScrollView f6738p;

    /* JADX INFO: renamed from: q */
    private final View f6739q;

    /* JADX INFO: renamed from: r */
    private final TextView f6740r;

    /* JADX INFO: renamed from: s */
    private long f6741s;

    public C1129f(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, f6736n, f6737o));
    }

    private C1129f(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (StatsListEntry) objArr[7], (StatsListEntry) objArr[5], (StatsListEntry) objArr[2], (StatsListEntry) objArr[12], (StatsListEntry) objArr[6], (StatsListEntry) objArr[11], (StatsListEntry) objArr[4], (StatsListEntry) objArr[3], (StatsListEntry) objArr[9], (StatsListEntry) objArr[1]);
        this.f6741s = -1L;
        this.f6725c.setTag(null);
        this.f6726d.setTag(null);
        this.f6727e.setTag(null);
        this.f6728f.setTag(null);
        this.f6729g.setTag(null);
        this.f6738p = (ScrollView) objArr[0];
        this.f6738p.setTag(null);
        this.f6739q = (View) objArr[10];
        this.f6739q.setTag(null);
        this.f6740r = (TextView) objArr[8];
        this.f6740r.setTag(null);
        this.f6730h.setTag(null);
        this.f6731i.setTag(null);
        this.f6732j.setTag(null);
        this.f6733k.setTag(null);
        this.f6734l.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: d */
    public void invalidateAll() {
        synchronized (this) {
            this.f6741s = 2048L;
        }
        requestRebind();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: e */
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f6741s != 0;
        }
    }

    @Override // com.blackberry.keyboard.p066a.AbstractC1128e
    /* JADX INFO: renamed from: a */
    public void mo7947a(C0807g c0807g) {
        this.f6735m = c0807g;
        synchronized (this) {
            this.f6741s |= 1024;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    // Restored for compilation: removed from the released build as unused.
    @Override // android.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        if (variableId == 1) {
            mo7947a((C0807g) variable);
            return true;
        }
        return false;
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: a */
    protected boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return m7948a((ObservableField<String>) obj, i2);
            case 1:
                return m7949b((ObservableField<String>) obj, i2);
            case 2:
                return m7950c((ObservableField) obj, i2);
            case 3:
                return m7951d((ObservableField) obj, i2);
            case 4:
                return m7952e((ObservableField) obj, i2);
            case 5:
                return m7953f((ObservableField) obj, i2);
            case 6:
                return m7954g((ObservableField) obj, i2);
            case 7:
                return m7955h((ObservableField) obj, i2);
            case 8:
                return m7956i((ObservableField) obj, i2);
            case 9:
                return m7957j((ObservableField) obj, i2);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m7948a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m7949b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m7950c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 4;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m7951d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 8;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m7952e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 16;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m7953f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 32;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m7954g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 64;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private boolean m7955h(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 128;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m7956i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 256;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m7957j(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f6741s |= 512;
        }
        return true;
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: c */
    protected void executeBindings() {
        long j;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        long j2;
        long j3;
        long j4;
        long j5;
        String str11;
        String str12;
        int i2;
        long j6;
        long j7;
        String str13;
        synchronized (this) {
            j = this.f6741s;
            this.f6741s = 0L;
        }
        C0807g c0807g = this.f6735m;
        if ((4095 & j) != 0) {
            if ((j & 3073) == 0) {
                str11 = null;
            } else {
                ObservableField<String> observableField = c0807g != null ? c0807g.f4194g : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str11 = observableField.get();
                } else {
                    str11 = null;
                }
            }
            if ((j & 3074) == 0) {
                str2 = null;
            } else {
                ObservableField<String> observableField2 = c0807g != null ? c0807g.f4192e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 3076) == 0) {
                str4 = null;
            } else {
                ObservableField<String> observableField3 = c0807g != null ? c0807g.f4195h : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str4 = observableField3.get();
                } else {
                    str4 = null;
                }
            }
            if ((j & 3080) == 0) {
                str12 = null;
            } else {
                ObservableField<String> observableField4 = c0807g != null ? c0807g.f4191d : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str12 = observableField4.get();
                } else {
                    str12 = null;
                }
            }
            long j8 = j & 3072;
            if (j8 != 0) {
                boolean zM5211a = c0807g != null ? c0807g.m5211a() : false;
                if (j8 != 0) {
                    j = zM5211a ? j | 8192 : j | 4096;
                }
                i2 = zM5211a ? 0 : 8;
            } else {
                i2 = 0;
            }
            if ((j & 3088) == 0) {
                str8 = null;
            } else {
                ObservableField<String> observableField5 = c0807g != null ? c0807g.f4193f : null;
                updateRegistration(4, observableField5);
                if (observableField5 != null) {
                    str8 = observableField5.get();
                } else {
                    str8 = null;
                }
            }
            if ((j & 3104) == 0) {
                str9 = null;
            } else {
                ObservableField<String> observableField6 = c0807g != null ? c0807g.f4197j : null;
                updateRegistration(5, observableField6);
                if (observableField6 != null) {
                    str9 = observableField6.get();
                } else {
                    str9 = null;
                }
            }
            if ((j & 3136) == 0) {
                str5 = null;
                j6 = 3200;
            } else {
                ObservableField<String> observableField7 = c0807g != null ? c0807g.f4189b : null;
                updateRegistration(6, observableField7);
                if (observableField7 != null) {
                    str5 = observableField7.get();
                    j6 = 3200;
                } else {
                    str5 = null;
                    j6 = 3200;
                }
            }
            if ((j & j6) == 0) {
                str6 = null;
                j7 = 3328;
            } else {
                ObservableField<String> observableField8 = c0807g != null ? c0807g.f4196i : null;
                updateRegistration(7, observableField8);
                if (observableField8 != null) {
                    str6 = observableField8.get();
                    j7 = 3328;
                } else {
                    str6 = null;
                    j7 = 3328;
                }
            }
            if ((j & j7) == 0) {
                str13 = null;
            } else {
                ObservableField<String> observableField9 = c0807g != null ? c0807g.f4188a : null;
                updateRegistration(8, observableField9);
                if (observableField9 != null) {
                    str13 = observableField9.get();
                } else {
                    str13 = null;
                }
            }
            if ((j & 3584) == 0) {
                str10 = str13;
                str = null;
                str7 = str12;
                str3 = str11;
                i = i2;
            } else {
                ObservableField<String> observableField10 = c0807g != null ? c0807g.f4190c : null;
                updateRegistration(9, observableField10);
                if (observableField10 != null) {
                    str = observableField10.get();
                    str10 = str13;
                    str7 = str12;
                    str3 = str11;
                    i = i2;
                } else {
                    str10 = str13;
                    str = null;
                    str7 = str12;
                    str3 = str11;
                    i = i2;
                }
            }
        } else {
            str = null;
            i = 0;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
        }
        if ((j & 3104) != 0) {
            this.f6725c.setStatCount(str9);
        }
        if ((j & 3584) != 0) {
            this.f6726d.setStatCount(str);
        }
        if ((j & 3076) != 0) {
            this.f6727e.setStatCount(str4);
        }
        if ((j & 3088) != 0) {
            this.f6728f.setStatCount(str8);
            j2 = 3200;
        } else {
            j2 = 3200;
        }
        if ((j2 & j) != 0) {
            this.f6729g.setStatCount(str6);
            j3 = 3072;
        } else {
            j3 = 3072;
        }
        if ((j3 & j) != 0) {
            this.f6739q.setVisibility(i);
            this.f6740r.setVisibility(i);
            this.f6730h.setVisibility(i);
            this.f6733k.setVisibility(i);
        }
        if ((j & 3074) != 0) {
            this.f6730h.setStatCount(str2);
            j4 = 3136;
        } else {
            j4 = 3136;
        }
        if ((j4 & j) != 0) {
            this.f6731i.setStatCount(str5);
        }
        if ((j & 3073) != 0) {
            this.f6732j.setStatCount(str3);
        }
        if ((j & 3080) != 0) {
            this.f6733k.setStatCount(str7);
            j5 = 3328;
        } else {
            j5 = 3328;
        }
        if ((j & j5) != 0) {
            this.f6734l.setStatCount(str10);
        }
    }
}
