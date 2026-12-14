package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes14.dex */
public final class SharedPreferencesQueue {

    @GuardedBy("internalQueue")
    @VisibleForTesting
    public final ArrayDeque<String> internalQueue = new ArrayDeque<>();
    public final String itemSeparator;
    public final String queueName;
    public final SharedPreferences sharedPreferences;
    public final Executor syncExecutor;

    public SharedPreferencesQueue(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.sharedPreferences = sharedPreferences;
        this.queueName = str;
        this.itemSeparator = str2;
        this.syncExecutor = executor;
    }

    @WorkerThread
    public static SharedPreferencesQueue createInstance(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        SharedPreferencesQueue sharedPreferencesQueue = new SharedPreferencesQueue(sharedPreferences, str, str2, executor);
        synchronized (sharedPreferencesQueue.internalQueue) {
            try {
                sharedPreferencesQueue.internalQueue.clear();
                String string = sharedPreferencesQueue.sharedPreferences.getString(sharedPreferencesQueue.queueName, "");
                if (!TextUtils.isEmpty(string) && string.contains(sharedPreferencesQueue.itemSeparator)) {
                    String[] strArrSplit = string.split(sharedPreferencesQueue.itemSeparator, -1);
                    if (strArrSplit.length == 0) {
                        Log.e(Constants.TAG, "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str3 : strArrSplit) {
                        if (!TextUtils.isEmpty(str3)) {
                            sharedPreferencesQueue.internalQueue.add(str3);
                        }
                    }
                    return sharedPreferencesQueue;
                }
                return sharedPreferencesQueue;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
