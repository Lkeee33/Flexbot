package com.amazon.rabbit.android.data.dao;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
public interface DaoEncryptionManager {

    public interface KeyLifecycleCallback {
        @WorkerThread
        void onRefreshKey(@Nullable String str, @NonNull String str2);
    }

    String getKey();

    void initializeOrRotateDatabaseKeys();

    void registerKeyLifecycleListener(KeyLifecycleCallback keyLifecycleCallback);
}
