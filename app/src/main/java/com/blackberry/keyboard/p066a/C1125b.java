package com.blackberry.keyboard.p066a;

import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import com.blackberry.inputmethod.keyboard.inputboard.FccFloatingButtonMenu;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.keyboard.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C1125b extends AbstractC1124a {

    /* JADX INFO: renamed from: g */
    private static final ViewDataBinding.IncludedLayouts f6708g = null;

    /* JADX INFO: renamed from: h */
    private static final SparseIntArray f6709h = new SparseIntArray();

    /* JADX INFO: renamed from: i */
    private long f6710i;

    // Restored for compilation: removed from the released build as unused.
    @Override // android.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        return true;
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: a */
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        f6709h.put(R.id.cut, 1);
        f6709h.put(R.id.select_all, 2);
        f6709h.put(R.id.more, 3);
    }

    public C1125b(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, f6708g, f6709h));
    }

    private C1125b(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (FccFloatingButtonMenu) objArr[0], (ImageView) objArr[3], (ImageView) objArr[2]);
        this.f6710i = -1L;
        this.f6705d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: d */
    public void invalidateAll() {
        synchronized (this) {
            this.f6710i = 1L;
        }
        requestRebind();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: e */
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f6710i != 0;
        }
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: c */
    protected void executeBindings() {
        synchronized (this) {
            long j = this.f6710i;
            this.f6710i = 0L;
        }
    }
}
