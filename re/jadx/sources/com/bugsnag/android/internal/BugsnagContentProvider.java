package com.bugsnag.android.internal;

import android.app.Application;
import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: BugsnagContentProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/internal/BugsnagContentProvider;", "Lcom/bugsnag/android/internal/AbstractStartupProvider;", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BugsnagContentProvider extends AbstractStartupProvider {
    @Override // com.bugsnag.android.internal.AbstractStartupProvider, android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application == null) {
            return true;
        }
        ForegroundDetector.registerOn(application);
        return true;
    }
}
