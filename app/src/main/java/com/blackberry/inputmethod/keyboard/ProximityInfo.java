package com.blackberry.inputmethod.keyboard;

import com.blackberry.inputmethod.keyboard.internal.TouchPositionCorrection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.o */
/* JADX INFO: loaded from: classes.dex */
public class ProximityInfo {

    /* JADX INFO: renamed from: a */
    private static final List<Key> EMPTY_KEY_LIST = Collections.emptyList();

    /* JADX INFO: renamed from: b */
    private final int f6318b;

    /* JADX INFO: renamed from: c */
    private final int f6319c;

    /* JADX INFO: renamed from: d */
    private final int f6320d;

    /* JADX INFO: renamed from: e */
    private final int f6321e;

    /* JADX INFO: renamed from: f */
    private final int f6322f;

    /* JADX INFO: renamed from: g */
    private final int f6323g;

    /* JADX INFO: renamed from: h */
    private final int f6324h;

    /* JADX INFO: renamed from: i */
    private final int f6325i;

    /* JADX INFO: renamed from: j */
    private final List<Key> mSortedKeys;

    /* JADX INFO: renamed from: k */
    private final List<Key>[] mGridNeighbors;

    ProximityInfo(String str, int i, int i2, int i3, int i4, int i5, int i6, List<Key> list, TouchPositionCorrection touchPositionCorrection) {
        this.f6318b = i;
        this.f6319c = i2;
        int i7 = this.f6318b;
        int i8 = this.f6319c;
        this.f6320d = i7 * i8;
        this.f6321e = ((i3 + i7) - 1) / i7;
        this.f6322f = ((i4 + i8) - 1) / i8;
        this.f6323g = i3;
        this.f6324h = i4;
        this.f6325i = i5;
        this.mSortedKeys = list;
        this.mGridNeighbors = new List[this.f6320d];
        if (i3 == 0 || i4 == 0) {
            return;
        }
        m7483a();
    }

    /* JADX INFO: renamed from: a */
    public void m7483a() {
        int size = this.mSortedKeys.size();
        int length = this.mGridNeighbors.length;
        int i = (int) (this.f6325i * 1.2f);
        int i2 = i * i;
        int i3 = (this.f6318b * this.f6321e) - 1;
        int i4 = (this.f6319c * this.f6322f) - 1;
        HashMap map = new HashMap();
        int[] iArr = new int[length];
        int i5 = this.f6321e / 2;
        int i6 = this.f6322f / 2;
        Iterator<Key> it = this.mSortedKeys.iterator();
        while (it.hasNext()) {
            Key next = it.next();
            if (!next.m6250n()) {
                int iMo6216ab = next.mo6216ab();
                int iMo6217ac = next.mo6217ac();
                int i7 = iMo6217ac - i;
                int i8 = this.f6322f;
                Iterator<Key> it2 = it;
                int i9 = i7 % i8;
                int i10 = (i7 - i9) + i6;
                if (i9 <= i6) {
                    i8 = 0;
                }
                int iMax = Math.max(i6, i10 + i8);
                int iMin = Math.min(i4, iMo6217ac + next.m6215aa() + i);
                int i11 = iMo6216ab - i;
                int i12 = i4;
                int i13 = this.f6321e;
                int i14 = i6;
                int i15 = i11 % i13;
                int iMax2 = Math.max(i5, (i11 - i15) + i5 + (i15 <= i5 ? 0 : i13));
                int iMin2 = Math.min(i3, iMo6216ab + next.m6204Z() + i);
                int i16 = ((iMax / this.f6322f) * this.f6318b) + (iMax2 / this.f6321e);
                while (iMax <= iMin) {
                    int i17 = iMax2;
                    int i18 = i16;
                    while (i17 <= iMin2) {
                        int i19 = i;
                        if (next.squaredDistanceToEdge(i17, iMax) < i2) {
                            map.put(Integer.valueOf((i18 * size) + iArr[i18]), next);
                            iArr[i18] = iArr[i18] + 1;
                        }
                        i18++;
                        i17 += this.f6321e;
                        i = i19;
                    }
                    i16 += this.f6318b;
                    iMax += this.f6322f;
                    i = i;
                }
                i4 = i12;
                it = it2;
                i6 = i14;
            }
        }
        for (int i20 = 0; i20 < length; i20++) {
            int i21 = i20 * size;
            int i22 = iArr[i20] + i21;
            ArrayList arrayList = new ArrayList(i22 - i21);
            while (i21 < i22) {
                arrayList.add(map.get(Integer.valueOf(i21)));
                i21++;
            }
            this.mGridNeighbors[i20] = Collections.unmodifiableList(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public List<Key> getNearestKeys(int i, int i2) {
        int i3;
        List<Key>[] listArr = this.mGridNeighbors;
        if (listArr == null) {
            return EMPTY_KEY_LIST;
        }
        if (i >= 0 && i < this.f6323g && i2 >= 0 && i2 < this.f6324h && (i3 = ((i2 / this.f6322f) * this.f6318b) + (i / this.f6321e)) < this.f6320d) {
            return listArr[i3];
        }
        return EMPTY_KEY_LIST;
    }
}
