package com.blackberry.keyboard;

import android.databinding.DataBinderMapper;
import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseIntArray;
import android.view.View;
import com.blackberry.keyboard.p066a.C1125b;
import com.blackberry.keyboard.p066a.C1127d;
import com.blackberry.keyboard.p066a.C1129f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a */
    private static final SparseIntArray f6696a = new SparseIntArray(3);

    static {
        f6696a.put(R.layout.fcc_floating_button_menu, 1);
        f6696a.put(R.layout.fcc_view, 2);
        f6696a.put(R.layout.stats_list_fragment, 3);
    }

    @Override // android.databinding.DataBinderMapper
    /* JADX INFO: renamed from: a */
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = f6696a.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/fcc_floating_button_menu_0".equals(tag)) {
                    return new C1125b(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fcc_floating_button_menu is invalid. Received: " + tag);
            case 2:
                if ("layout/fcc_view_0".equals(tag)) {
                    return new C1127d(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fcc_view is invalid. Received: " + tag);
            case 3:
                if ("layout/stats_list_fragment_0".equals(tag)) {
                    return new C1129f(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for stats_list_fragment is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // android.databinding.DataBinderMapper
    /* JADX INFO: renamed from: a */
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f6696a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    // Restored for compilation: removed from the released build as unused.
    @Override // android.databinding.DataBinderMapper
    public int getLayoutId(String tag) {
        if (tag == null) {
            return 0;
        }
        switch (tag) {
            case "layout/fcc_floating_button_menu_0":
                return R.layout.fcc_floating_button_menu;
            case "layout/fcc_view_0":
                return R.layout.fcc_view;
            case "layout/stats_list_fragment_0":
                return R.layout.stats_list_fragment;
            default:
                return 0;
        }
    }

    // Restored for compilation: removed from the released build as unused.
    @Override // android.databinding.DataBinderMapper
    public String convertBrIdToString(int localId) {
        return localId == 0 ? "_all" : null;
    }

    @Override // android.databinding.DataBinderMapper
    /* JADX INFO: renamed from: a */
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.android.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }
}
