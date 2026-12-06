package com.blackberry.ddt.util;

import com.blackberry.ddt.uapi.Logger;
import java.util.Collection;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class FIFOConcurrentLinkedQueue<E> extends LinkedBlockingQueue<E> {

    /* JADX INFO: renamed from: a */
    private int mCapacity;

    public FIFOConcurrentLinkedQueue(int i) {
        this.mCapacity = i <= 0 ? 1 : i;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e) {
        if (!isEmpty() && size() >= this.mCapacity) {
            while (size() >= this.mCapacity) {
                Logger.m3674d(Logger.LOG_TAG, "Removing head of fifo queue");
                remove();
            }
        }
        return super.offer(e);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size >= this.mCapacity) {
            Logger.m3678i(Logger.LOG_TAG, "collection size exceeds capacity");
            return false;
        }
        if (!isEmpty()) {
            while (size() + size >= this.mCapacity) {
                Logger.m3674d(Logger.LOG_TAG, "Removing head of fifo queue");
                remove();
            }
        }
        return super.addAll(collection);
    }

    public int getCapacity() {
        return this.mCapacity;
    }
}
