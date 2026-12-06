package com.blackberry.inputmethod.keyboard.internal;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.at */
/* JADX INFO: loaded from: classes.dex */
public final class PointerTrackerQueue {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "at";

    /* JADX INFO: renamed from: b */
    private final ArrayList<Element> mExpandableArrayOfActivePointers = new ArrayList<>(10);

    /* JADX INFO: renamed from: c */
    private int mArraySize = 0;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.at$a */
    public interface Element {
        /* JADX INFO: renamed from: e */
        void onPhantomUpEvent(long j);

        /* JADX INFO: renamed from: e */
        boolean mo6404e();

        /* JADX INFO: renamed from: f */
        boolean mo6405f();

        /* JADX INFO: renamed from: g */
        void mo6406g();

        /* JADX INFO: renamed from: h */
        boolean mo6407h();

        /* JADX INFO: renamed from: i */
        void mo6408i();
    }

    /* JADX INFO: renamed from: a */
    public int size() {
        int i;
        synchronized (this.mExpandableArrayOfActivePointers) {
            i = this.mArraySize;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m7290a(Element element) {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            if (i < arrayList.size()) {
                arrayList.set(i, element);
            } else {
                arrayList.add(element);
            }
            this.mArraySize = i + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7292b(Element element) {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Element element2 = arrayList.get(i3);
                if (element2 != element) {
                    if (i2 != i3) {
                        arrayList.set(i2, element2);
                    }
                    i2++;
                } else if (i2 != i3) {
                    Log.w(TAG, "Found duplicated element in remove: " + element);
                }
            }
            this.mArraySize = i2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7291a(Element element, long j) {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                Element element2 = arrayList.get(i3);
                if (element2 == element) {
                    break;
                }
                if (element2.mo6404e()) {
                    if (i4 != i3) {
                        arrayList.set(i4, element2);
                    }
                    i4++;
                } else {
                    element2.onPhantomUpEvent(j);
                }
                i3++;
            }
            while (i3 < i) {
                if (arrayList.get(i3) == element && (i2 = i2 + 1) > 1) {
                    Log.w(TAG, "Found duplicated element in releaseAllPointersOlderThan: " + element);
                }
                if (i4 != i3) {
                    arrayList.set(i4, arrayList.get(i3));
                }
                i4++;
                i3++;
            }
            this.mArraySize = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    public void releaseAllPointers(long j) {
        m7293b(null, j);
    }

    /* JADX INFO: renamed from: b */
    public void m7293b(Element element, long j) {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                Element element2 = arrayList.get(i4);
                if (element2 == element) {
                    i3++;
                    if (i3 > 1) {
                        Log.w(TAG, "Found duplicated element in releaseAllPointersExcept: " + element);
                    }
                    if (i2 != i4) {
                        arrayList.set(i2, element2);
                    }
                    i2++;
                } else {
                    element2.onPhantomUpEvent(j);
                }
            }
            this.mArraySize = i2;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean hasModifierKeyOlderThan(Element element) {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            for (int i2 = 0; i2 < i; i2++) {
                Element element2 = arrayList.get(i2);
                if (element2 == element) {
                    return false;
                }
                if (element2.mo6404e()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean isAnyInDraggingFinger() {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            for (int i2 = 0; i2 < i; i2++) {
                if (arrayList.get(i2).mo6407h()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7295c() {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.get(i2).mo6408i();
            }
        }
    }

    public String toString() {
        String str;
        synchronized (this.mExpandableArrayOfActivePointers) {
            StringBuilder sb = new StringBuilder();
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            for (int i2 = 0; i2 < i; i2++) {
                Element element = arrayList.get(i2);
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(element.toString());
            }
            str = "[" + sb.toString() + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public void m7297d() {
        synchronized (this.mExpandableArrayOfActivePointers) {
            ArrayList<Element> arrayList = this.mExpandableArrayOfActivePointers;
            int i = this.mArraySize;
            for (int i2 = 0; i2 < i; i2++) {
                Element element = arrayList.get(i2);
                if (element.mo6405f()) {
                    element.mo6406g();
                    return;
                }
            }
        }
    }
}
