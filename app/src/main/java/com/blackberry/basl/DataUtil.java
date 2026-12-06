package com.blackberry.basl;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class DataUtil {
    private DataUtil() {
    }

    static <T> void moveObjectToFrontOfList(T t, List<T> list) {
        Preconditions.checkNotNull(t);
        Preconditions.checkNotNull(list);
        int iIndexOf = list.indexOf(t);
        if (iIndexOf != -1) {
            list.add(0, list.remove(iIndexOf));
        }
    }

    static <T> void checkCollectionNotEmptyOrNull(Collection<T> collection) {
        Preconditions.checkNotNull(collection);
        int i = 0;
        Preconditions.checkArgument(collection.size() > 0);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Preconditions.checkNotNull(it.next(), "Index " + i + " in collection is null");
            i++;
        }
    }
}
