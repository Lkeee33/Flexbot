package com.bugsnag.android.performance.internal.instrumentation;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.bugsnag.android.performance.internal.Loopers;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForegroundState.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000fj\u0002`\u00110\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R*\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b8\u0006@AX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/bugsnag/android/performance/internal/instrumentation/ForegroundState;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "", "BACKGROUND_TIMEOUT_MS", "J", "", "activityInstanceCount", "I", "startedActivityCount", "", "backgroundSent", "Z", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function1;", "", "Lcom/bugsnag/android/performance/internal/instrumentation/InForegroundCallback;", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/lang/Runnable;", "sendInBackground", "Ljava/lang/Runnable;", "value", "isInForeground", "()Z", "setInForeground$bugsnag_android_performance_impl_release", "(Z)V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ForegroundState implements Application.ActivityLifecycleCallbacks {
    public static final long BACKGROUND_TIMEOUT_MS = 700;
    private static int activityInstanceCount;
    private static boolean isInForeground;
    private static int startedActivityCount;
    public static final ForegroundState INSTANCE = new ForegroundState();
    private static boolean backgroundSent = true;
    private static final CopyOnWriteArraySet<Function1<Boolean, Unit>> listeners = new CopyOnWriteArraySet<>();
    private static final Runnable sendInBackground = new ForegroundState$$ExternalSyntheticLambda0();

    private ForegroundState() {
    }

    public static void addForegroundChangedCallback(Function1 inForegroundCallback) {
        Intrinsics.checkNotNullParameter(inForegroundCallback, "inForegroundCallback");
        listeners.add(inForegroundCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendInBackground$lambda$0() {
        if (backgroundSent) {
            return;
        }
        INSTANCE.getClass();
        setInForeground$bugsnag_android_performance_impl_release(false);
        backgroundSent = true;
    }

    @VisibleForTesting
    public static void setInForeground$bugsnag_android_performance_impl_release(boolean z2) {
        if (z2 != isInForeground) {
            isInForeground = z2;
            Iterator<T> it = listeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(Boolean.valueOf(z2));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityInstanceCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityInstanceCount = Math.max(0, activityInstanceCount - 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        startedActivityCount++;
        Loopers.INSTANCE.getClass();
        Loopers.getMainHandler().removeCallbacks(sendInBackground);
        setInForeground$bugsnag_android_performance_impl_release(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iMax = Math.max(0, startedActivityCount - 1);
        startedActivityCount = iMax;
        if (iMax == 0) {
            backgroundSent = false;
            Loopers.INSTANCE.getClass();
            Loopers.getMainHandler().postDelayed(sendInBackground, 700L);
        }
    }
}
