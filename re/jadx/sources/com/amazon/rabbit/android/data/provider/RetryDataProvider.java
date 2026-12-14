package com.amazon.rabbit.android.data.provider;

import androidx.annotation.NonNull;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class RetryDataProvider<T> implements DataProvider<T>, DataSubscriber<T> {
    private final DataProvider<T> mBaseProvider;
    private final AtomicInteger mFailureCount;
    private final int mMaxRetries;
    private final Set<DataSubscriber<T>> mSubscribers = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    public RetryDataProvider(DataProvider<T> dataProvider, int i2) {
        Preconditions.checkArgument(i2 >= 0, "maxRetries must be non-negative");
        this.mBaseProvider = dataProvider;
        this.mMaxRetries = i2;
        this.mFailureCount = new AtomicInteger();
        dataProvider.subscribe(this);
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void begin() {
        this.mBaseProvider.begin();
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void cancel() {
        this.mBaseProvider.cancel();
        this.mFailureCount.set(0);
    }

    @Override // com.amazon.rabbit.android.data.provider.DataSubscriber
    public void onDataLoadFailed(@NonNull Throwable th) {
        if (this.mFailureCount.incrementAndGet() <= this.mMaxRetries) {
            this.mBaseProvider.cancel();
            this.mBaseProvider.begin();
        } else {
            Iterator<DataSubscriber<T>> it = this.mSubscribers.iterator();
            while (it.hasNext()) {
                it.next().onDataLoadFailed(th);
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataSubscriber
    public void onNext(T t2) {
        this.mFailureCount.set(0);
        Iterator<DataSubscriber<T>> it = this.mSubscribers.iterator();
        while (it.hasNext()) {
            it.next().onNext(t2);
        }
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void subscribe(DataSubscriber<T> dataSubscriber) {
        this.mSubscribers.add(dataSubscriber);
    }

    @Override // com.amazon.rabbit.android.data.provider.DataProvider
    public void unsubscribe(DataSubscriber<T> dataSubscriber) {
        this.mSubscribers.remove(dataSubscriber);
    }
}
