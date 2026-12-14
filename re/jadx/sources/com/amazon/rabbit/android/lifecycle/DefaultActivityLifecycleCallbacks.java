package com.amazon.rabbit.android.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultActivityLifecycleCallbacks.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lifecycle/DefaultActivityLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DefaultActivityLifecycleCallbacks extends Application.ActivityLifecycleCallbacks {

    /* JADX INFO: compiled from: DefaultActivityLifecycleCallbacks.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onActivityCreated(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityCreated(activity, bundle);
        }

        @Deprecated
        public static void onActivityDestroyed(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityDestroyed(activity);
        }

        @Deprecated
        public static void onActivityPaused(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityPaused(activity);
        }

        @Deprecated
        public static void onActivityResumed(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityResumed(activity);
        }

        @Deprecated
        public static void onActivitySaveInstanceState(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
            DefaultActivityLifecycleCallbacks.super.onActivitySaveInstanceState(activity, outState);
        }

        @Deprecated
        public static void onActivityStarted(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityStarted(activity);
        }

        @Deprecated
        public static void onActivityStopped(DefaultActivityLifecycleCallbacks defaultActivityLifecycleCallbacks, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DefaultActivityLifecycleCallbacks.super.onActivityStopped(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    default void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
