package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.infer.annotation.Nullsafe;
import com.facebook.infer.annotation.ThreadSafe;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
@ThreadSafe
public class BucketMap<T> {

    @VisibleForTesting
    LinkedEntry<T> mHead;
    protected final SparseArray<LinkedEntry<T>> mMap = new SparseArray<>();

    @VisibleForTesting
    LinkedEntry<T> mTail;

    @VisibleForTesting
    public static class LinkedEntry<I> {
        int key;
        LinkedEntry<I> next;
        LinkedEntry<I> prev;
        LinkedList<I> value;

        public /* synthetic */ LinkedEntry(int i2, LinkedList linkedList) {
            this(null, i2, linkedList, null);
        }

        private LinkedEntry(LinkedEntry<I> linkedEntry, int i2, LinkedList<I> linkedList, LinkedEntry<I> linkedEntry2) {
            this.prev = linkedEntry;
            this.key = i2;
            this.value = linkedList;
            this.next = linkedEntry2;
        }

        public String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.key, new StringBuilder("LinkedEntry(key: "));
        }
    }

    private void maybePrune(LinkedEntry<T> linkedEntry) {
        if (linkedEntry == null || !linkedEntry.value.isEmpty()) {
            return;
        }
        prune(linkedEntry);
        this.mMap.remove(linkedEntry.key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void moveToFront(LinkedEntry<T> linkedEntry) {
        if (this.mHead == linkedEntry) {
            return;
        }
        prune(linkedEntry);
        LinkedEntry<T> linkedEntry2 = this.mHead;
        if (linkedEntry2 == 0) {
            this.mHead = linkedEntry;
            this.mTail = linkedEntry;
        } else {
            linkedEntry.next = linkedEntry2;
            linkedEntry2.prev = linkedEntry;
            this.mHead = linkedEntry;
        }
    }

    private synchronized void prune(LinkedEntry<T> linkedEntry) {
        try {
            LinkedEntry linkedEntry2 = (LinkedEntry<T>) linkedEntry.prev;
            LinkedEntry linkedEntry3 = (LinkedEntry<T>) linkedEntry.next;
            if (linkedEntry2 != null) {
                linkedEntry2.next = linkedEntry3;
            }
            if (linkedEntry3 != null) {
                linkedEntry3.prev = linkedEntry2;
            }
            linkedEntry.prev = null;
            linkedEntry.next = null;
            if (linkedEntry == this.mHead) {
                this.mHead = linkedEntry3;
            }
            if (linkedEntry == this.mTail) {
                this.mTail = linkedEntry2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized T acquire(int i2) {
        LinkedEntry<T> linkedEntry = this.mMap.get(i2);
        if (linkedEntry == null) {
            return null;
        }
        T tPollFirst = linkedEntry.value.pollFirst();
        moveToFront(linkedEntry);
        return tPollFirst;
    }

    public synchronized void release(int i2, T t2) {
        try {
            LinkedEntry<T> linkedEntry = this.mMap.get(i2);
            if (linkedEntry == null) {
                linkedEntry = new LinkedEntry<>(i2, new LinkedList());
                this.mMap.put(i2, linkedEntry);
            }
            linkedEntry.value.addLast(t2);
            moveToFront(linkedEntry);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized T removeFromEnd() {
        LinkedEntry<T> linkedEntry = this.mTail;
        if (linkedEntry == null) {
            return null;
        }
        T tPollLast = linkedEntry.value.pollLast();
        maybePrune(linkedEntry);
        return tPollLast;
    }

    @VisibleForTesting
    public synchronized int valueCount() {
        int size;
        try {
            size = 0;
            for (LinkedEntry linkedEntry = this.mHead; linkedEntry != null; linkedEntry = linkedEntry.next) {
                LinkedList<I> linkedList = linkedEntry.value;
                if (linkedList != 0) {
                    size += linkedList.size();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return size;
    }
}
