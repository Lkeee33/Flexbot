package com.amazon.rabbit.android.log.crash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class AppForegroundDetector implements Application.ActivityLifecycleCallbacks {
    private static AppForegroundDetector appForegroundDetector;
    private boolean foreground;

    @Inject
    public AppForegroundDetector() {
    }

    public static synchronized AppForegroundDetector getAppForegroundDetector() {
        try {
            if (appForegroundDetector == null) {
                appForegroundDetector = new AppForegroundDetector();
            }
        } catch (Throwable th) {
            throw th;
        }
        return appForegroundDetector;
    }

    public static synchronized void init(Application application) {
        if (appForegroundDetector == null) {
            AppForegroundDetector appForegroundDetector2 = new AppForegroundDetector();
            appForegroundDetector = appForegroundDetector2;
            application.registerActivityLifecycleCallbacks(appForegroundDetector2);
        }
    }

    public boolean isForeground() {
        return getAppForegroundDetector().foreground;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.foreground = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.foreground = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
