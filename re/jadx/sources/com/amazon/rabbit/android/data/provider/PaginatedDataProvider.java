package com.amazon.rabbit.android.data.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PaginatedDataProvider<T> extends AbstractDataProvider<T> {
    private boolean mIsComplete;
    private final Object mLock;
    private String mNextPageToken;

    public static class Page<T> {

        @NonNull
        public final T items;

        @Nullable
        public final String nextPageToken;

        public Page(@Nullable String str, @NonNull T t2) {
            this.nextPageToken = str;
            this.items = t2;
        }
    }

    public PaginatedDataProvider() {
        this.mLock = new Object();
    }

    public PaginatedDataProvider(Executor executor) {
        super(executor);
        this.mLock = new Object();
    }

    @Override // com.amazon.rabbit.android.data.provider.AbstractDataProvider, com.amazon.rabbit.android.data.provider.DataProvider
    public void begin() {
        synchronized (this.mLock) {
            try {
                if (this.mNextPageToken == null && !isComplete()) {
                    reset();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void beginNextPage() {
        synchronized (this.mLock) {
            try {
                if (!isLoading() && !isComplete()) {
                    startLoadTask();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isComplete() {
        return this.mIsComplete;
    }

    @Override // com.amazon.rabbit.android.data.provider.AbstractDataProvider
    public final T loadData() throws DataLoadException {
        Page<T> pageLoadPage = loadPage(this.mNextPageToken);
        String str = pageLoadPage.nextPageToken;
        this.mNextPageToken = str;
        if (str == null) {
            this.mIsComplete = true;
        }
        return pageLoadPage.items;
    }

    @NonNull
    public abstract Page<T> loadPage(@Nullable String str) throws DataLoadException;

    public void reset() {
        synchronized (this.mLock) {
            cancel();
            this.mNextPageToken = null;
            this.mIsComplete = false;
            startLoadTask();
        }
    }
}
