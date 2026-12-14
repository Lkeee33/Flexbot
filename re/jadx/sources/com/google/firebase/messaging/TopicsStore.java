package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes14.dex */
public final class TopicsStore {
    private static final String DIVIDER_QUEUE_OPERATIONS = ",";

    @VisibleForTesting
    static final String KEY_TOPIC_OPERATIONS_QUEUE = "topic_operation_queue";

    @VisibleForTesting
    static final String PREFERENCES = "com.google.android.gms.appid";

    @GuardedBy("TopicsStore.class")
    private static WeakReference<TopicsStore> topicsStoreWeakReference;
    public final Executor syncExecutor;
    public SharedPreferencesQueue topicOperationsQueue;

    public TopicsStore(SharedPreferences sharedPreferences, Executor executor) {
        this.syncExecutor = executor;
    }

    @VisibleForTesting
    public static synchronized void clearCaches() {
        WeakReference<TopicsStore> weakReference = topicsStoreWeakReference;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @WorkerThread
    public static synchronized TopicsStore getInstance(Context context, Executor executor) {
        TopicsStore topicsStore;
        try {
            WeakReference<TopicsStore> weakReference = topicsStoreWeakReference;
            topicsStore = weakReference != null ? weakReference.get() : null;
            if (topicsStore == null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences(PREFERENCES, 0);
                topicsStore = new TopicsStore(sharedPreferences, executor);
                synchronized (topicsStore) {
                    topicsStore.topicOperationsQueue = SharedPreferencesQueue.createInstance(sharedPreferences, KEY_TOPIC_OPERATIONS_QUEUE, ",", executor);
                }
                topicsStoreWeakReference = new WeakReference<>(topicsStore);
            }
        } catch (Throwable th) {
            throw th;
        }
        return topicsStore;
    }

    @Nullable
    public final synchronized TopicOperation getNextTopicOperation() {
        String strPeek;
        SharedPreferencesQueue sharedPreferencesQueue = this.topicOperationsQueue;
        synchronized (sharedPreferencesQueue.internalQueue) {
            strPeek = sharedPreferencesQueue.internalQueue.peek();
        }
        return TopicOperation.from(strPeek);
    }
}
