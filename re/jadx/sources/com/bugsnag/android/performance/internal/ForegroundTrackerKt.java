package com.bugsnag.android.performance.internal;

import android.app.ActivityManager;
import android.app.Application;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ForegroundTracker.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ForegroundTrackerKt {
    private static final ActivityManager.RunningAppProcessInfo getProcessInfo() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Boolean isInForeground(Application application) {
        List<ActivityManager.AppTask> appTasks;
        boolean z2 = true;
        try {
            if (application == null) {
                if (getProcessInfo().importance > 125) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
            ActivityManager activityManagerFrom = ContextExtensionsKt.getActivityManagerFrom(application);
            if (activityManagerFrom == null || (appTasks = activityManagerFrom.getAppTasks()) == null) {
                z2 = false;
            } else {
                List<ActivityManager.AppTask> list = appTasks;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((ActivityManager.AppTask) it.next()).getTaskInfo().numActivities > 0) {
                        }
                    }
                }
                z2 = false;
            }
            return Boolean.valueOf(z2);
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static /* synthetic */ Boolean isInForeground$default(Application application, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            application = null;
        }
        return isInForeground(application);
    }
}
