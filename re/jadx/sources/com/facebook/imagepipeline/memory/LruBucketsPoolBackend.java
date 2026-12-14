package com.facebook.imagepipeline.memory;

import androidx.annotation.VisibleForTesting;
import com.facebook.infer.annotation.Nullsafe;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class LruBucketsPoolBackend<T> implements PoolBackend<T> {
    private final Set<T> mCurrentItems = new HashSet();
    private final BucketMap<T> mMap = new BucketMap<>();

    private T maybeRemoveFromCurrentItems(T t2) {
        if (t2 == null) {
            return t2;
        }
        synchronized (this) {
            this.mCurrentItems.remove(t2);
        }
        return t2;
    }

    @Override // com.facebook.imagepipeline.memory.PoolBackend
    public T get(int i2) {
        return maybeRemoveFromCurrentItems(this.mMap.acquire(i2));
    }

    @Override // com.facebook.imagepipeline.memory.PoolBackend
    public T pop() {
        return maybeRemoveFromCurrentItems(this.mMap.removeFromEnd());
    }

    @Override // com.facebook.imagepipeline.memory.PoolBackend
    public void put(T t2) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.mCurrentItems.add(t2);
        }
        if (zAdd) {
            this.mMap.release(getSize(t2), t2);
        }
    }

    @VisibleForTesting
    public int valueCount() {
        return this.mMap.valueCount();
    }
}
