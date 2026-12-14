package com.bugsnag.android.internal.dag;

import android.app.ActivityManager;
import android.content.Context;
import android.os.storage.StorageManager;
import com.bugsnag.android.ContextExtensionsKt;

/* JADX INFO: compiled from: SystemServiceModule.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class SystemServiceModule {
    public final ActivityManager activityManager;
    public final StorageManager storageManager;

    public SystemServiceModule(ContextModule contextModule) {
        Context context = contextModule.ctx;
        this.storageManager = ContextExtensionsKt.getStorageManagerFrom(context);
        this.activityManager = ContextExtensionsKt.getActivityManagerFrom(context);
    }
}
