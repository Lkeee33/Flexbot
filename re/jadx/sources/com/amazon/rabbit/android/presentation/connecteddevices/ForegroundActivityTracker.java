package com.amazon.rabbit.android.presentation.connecteddevices;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.compose.material.BottomSheetState$$ExternalSyntheticLambda1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflow$render$3$$ExternalSyntheticLambda0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForegroundActivityTracker.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u001a\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0002J\f\u0010\u001e\u001a\u00020\u000f*\u00020\tH\u0002R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/connecteddevices/ForegroundActivityTracker;", "Landroid/app/Application$ActivityLifecycleCallbacks;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "startedActivities", "", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "resumedActivity", "topActivity", "getTopActivity", "()Landroid/app/Activity;", "isForeground", "", "()Z", "onActivityStarted", "", "activity", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivityDestroyed", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivitySaveInstanceState", "outState", "forget", "isUsable", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ForegroundActivityTracker implements Application.ActivityLifecycleCallbacks {
    public static final int $stable = 8;
    private WeakReference<Activity> resumedActivity;
    private final List<WeakReference<Activity>> startedActivities;

    @Inject
    public ForegroundActivityTracker(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.startedActivities = new ArrayList();
        application.registerActivityLifecycleCallbacks(this);
    }

    private final void forget(Activity activity) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.startedActivities, (Function1) new BottomSheetState$$ExternalSyntheticLambda1(activity, 1));
        WeakReference<Activity> weakReference = this.resumedActivity;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            this.resumedActivity = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forget$lambda$0(Activity activity, WeakReference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get() == null || it.get() == activity;
    }

    private final boolean isUsable(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityStarted$lambda$0(Activity activity, WeakReference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get() == null || it.get() == activity;
    }

    @MainThread
    public Activity getTopActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.resumedActivity;
        if (weakReference == null || (activity = weakReference.get()) == null || !isUsable(activity)) {
            activity = null;
        }
        if (activity != null) {
            return activity;
        }
        Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(this.startedActivities).iterator();
        while (it.hasNext()) {
            Activity activity2 = (Activity) ((WeakReference) it.next()).get();
            if (activity2 == null || !isUsable(activity2)) {
                activity2 = null;
            }
            if (activity2 != null) {
                return activity2;
            }
        }
        return null;
    }

    @MainThread
    public boolean isForeground() {
        List<WeakReference<Activity>> list = this.startedActivities;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        forget(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.resumedActivity;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            this.resumedActivity = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.resumedActivity = new WeakReference<>(activity);
        List<WeakReference<Activity>> list = this.startedActivities;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == activity) {
                    return;
                }
            }
        }
        this.startedActivities.add(new WeakReference<>(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.startedActivities, (Function1) new GovernmentIdWorkflow$render$3$$ExternalSyntheticLambda0(activity, 3));
        this.startedActivities.add(new WeakReference<>(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        forget(activity);
    }
}
