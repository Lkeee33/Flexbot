package com.amazon.rabbit.android.darkmode.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitDarkModeLifecycleHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/lifecycle/RabbitDarkModeLifecycleHandler;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "darkModeManager", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "getDarkModeManager$RabbitAndroidDarkMode_ProdRelease", "()Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "setDarkModeManager$RabbitAndroidDarkMode_ProdRelease", "(Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;)V", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onActivityCreated", "bundle", "Landroid/os/Bundle;", "onActivityStarted", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitDarkModeLifecycleHandler implements Application.ActivityLifecycleCallbacks {

    @Inject
    public RabbitDarkModeManager darkModeManager;

    @Inject
    public RabbitDarkModeLifecycleHandler() {
    }

    public final RabbitDarkModeManager getDarkModeManager$RabbitAndroidDarkMode_ProdRelease() {
        RabbitDarkModeManager rabbitDarkModeManager = this.darkModeManager;
        if (rabbitDarkModeManager != null) {
            return rabbitDarkModeManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("darkModeManager");
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getDarkModeManager$RabbitAndroidDarkMode_ProdRelease().applyDarkMode(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void setDarkModeManager$RabbitAndroidDarkMode_ProdRelease(RabbitDarkModeManager rabbitDarkModeManager) {
        Intrinsics.checkNotNullParameter(rabbitDarkModeManager, "<set-?>");
        this.darkModeManager = rabbitDarkModeManager;
    }
}
