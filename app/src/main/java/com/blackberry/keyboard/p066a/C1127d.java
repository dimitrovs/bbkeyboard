package com.blackberry.keyboard.p066a;

import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import com.blackberry.inputmethod.keyboard.inputboard.FccView;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.keyboard.a.d */
/* JADX INFO: loaded from: classes.dex */
public class C1127d extends AbstractC1126c {

    /* JADX INFO: renamed from: m */
    private static final ViewDataBinding.IncludedLayouts f6721m = new ViewDataBinding.IncludedLayouts(11);

    /* JADX INFO: renamed from: n */
    private static final SparseIntArray f6722n;

    /* JADX INFO: renamed from: o */
    private final AbstractC1124a f6723o;

    /* JADX INFO: renamed from: p */
    private long f6724p;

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
        f6721m.setIncludes(0, new String[]{"fcc_floating_button_menu"}, new int[]{1}, new int[]{R.layout.fcc_floating_button_menu});
        f6722n = new SparseIntArray();
        f6722n.put(R.id.fcc_target, 2);
        f6722n.put(R.id.up_fcc_caret, 3);
        f6722n.put(R.id.left_fcc_caret, 4);
        f6722n.put(R.id.down_fcc_caret, 5);
        f6722n.put(R.id.right_fcc_caret, 6);
        f6722n.put(R.id.fcc_nub, 7);
        f6722n.put(R.id.copy, 8);
        f6722n.put(R.id.paste, 9);
        f6722n.put(R.id.select, 10);
    }

    public C1127d(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, f6721m, f6722n));
    }

    private C1127d(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (ImageView) objArr[5], (ImageView) objArr[7], (ImageView) objArr[2], (FccView) objArr[0], (ImageView) objArr[4], (ImageView) objArr[9], (ImageView) objArr[6], (ImageView) objArr[10], (ImageView) objArr[3]);
        this.f6724p = -1L;
        this.f6715g.setTag(null);
        this.f6723o = (AbstractC1124a) objArr[1];
        setContainedBinding(this.f6723o);
        setRootTag(view);
        invalidateAll();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: d */
    public void invalidateAll() {
        synchronized (this) {
            this.f6724p = 1L;
        }
        this.f6723o.invalidateAll();
        requestRebind();
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: e */
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f6724p != 0) {
                return true;
            }
            return this.f6723o.hasPendingBindings();
        }
    }

    @Override // android.databinding.ViewDataBinding
    /* JADX INFO: renamed from: c */
    protected void executeBindings() {
        synchronized (this) {
            long j = this.f6724p;
            this.f6724p = 0L;
        }
        executeBindingsOn(this.f6723o);
    }
}
