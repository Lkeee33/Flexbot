package com.amazon.rabbit.android.data.provider;

import androidx.annotation.NonNull;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class CachingDataProvider<T> implements DataProvider<T>, DataSubscriber<T> {
    private final DataProvider<T> mBaseProvider;
    private final LinkedList<T> mCache;
    private int mElementsToCache;
    private final Set<DataSubscriber<T>> mSubscribers = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final Object mLock = new Object();

    public CachingDataProvider(DataProvider<T> dataProvider, int i2) {
        Preconditions.checkArgument(i2 > 0, "elementsToCache must be positive");
        this.mBaseProvider = dataProvider;
        this.mElementsToCache = i2;
        this.mCache = Lists.newLinkedList();
        dataProvider.subscribe(this);
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void begin() {
        this.mBaseProvider.begin();
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void cancel() {
        this.mBaseProvider.cancel();
        synchronized (this.mLock) {
            this.mCache.clear();
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataSubscriber
    public void onDataLoadFailed(@NonNull Throwable th) {
        Iterator<DataSubscriber<T>> it = this.mSubscribers.iterator();
        while (it.hasNext()) {
            it.next().onDataLoadFailed(th);
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataSubscriber
    public void onNext(T t2) {
        synchronized (this.mLock) {
            try {
                this.mCache.add(t2);
                while (this.mCache.size() > this.mElementsToCache) {
                    this.mCache.removeFirst();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator<DataSubscriber<T>> it = this.mSubscribers.iterator();
        while (it.hasNext()) {
            it.next().onNext(t2);
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void subscribe(DataSubscriber<T> dataSubscriber) {
        this.mSubscribers.add(dataSubscriber);
        synchronized (this.mLock) {
            try {
                Iterator<T> it = this.mCache.iterator();
                while (it.hasNext()) {
                    dataSubscriber.onNext(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void unsubscribe(DataSubscriber<T> dataSubscriber) {
        this.mSubscribers.remove(dataSubscriber);
    }
}
