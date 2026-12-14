package com.amazon.rabbit.android.presentation.returns.revy;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionContract;
import com.amazon.rabbit.returns.business.revy.adolselection.taskhandler.ADOLSelectionAction;
import com.amazon.rabbit.returns.business.revy.adolselection.taskhandler.ADOLSelectionActivityLauncher;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ADOLSelectionActivityLauncherImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u001a\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010$\u001a\u00020 H\u0016J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returns/revy/ADOLSelectionActivityLauncherImpl;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/taskhandler/ADOLSelectionActivityLauncher;", "Landroid/app/Application$ActivityLifecycleCallbacks;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "currentActivity", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "pendingCallback", "Lkotlin/Function1;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/taskhandler/ADOLSelectionAction;", "", "launchingActivity", "launch", "contract", "Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;", "onResult", "launchFrom", "activity", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onActivityResumed", "onActivityPaused", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class ADOLSelectionActivityLauncherImpl implements ADOLSelectionActivityLauncher, Application.ActivityLifecycleCallbacks {
    public static final int REQUEST_CODE = 9876;
    private final Application application;
    private final AtomicReference<WeakReference<Activity>> currentActivity;
    private final AtomicReference<WeakReference<Activity>> launchingActivity;
    private final AtomicReference<Function1<ADOLSelectionAction, Unit>> pendingCallback;
    public static final int $stable = 8;

    @Inject
    public ADOLSelectionActivityLauncherImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.currentActivity = new AtomicReference<>(new WeakReference(null));
        this.pendingCallback = new AtomicReference<>(null);
        this.launchingActivity = new AtomicReference<>(new WeakReference(null));
        application.registerActivityLifecycleCallbacks(this);
    }

    private final void launchFrom(Activity activity, ADOLSelectionContract contract) {
        RLog.i("ADOLSelectionActivityLauncherImpl", "[Revy][ADOL] launchFrom() - launching ADOLSelectionMapActivity from ".concat(activity.getClass().getSimpleName()), (Throwable) null);
        Intent intent = ADOLSelectionMapActivity.INSTANCE.getIntent(activity, contract);
        this.launchingActivity.set(new WeakReference<>(activity));
        activity.startActivityForResult(intent, REQUEST_CODE);
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.taskhandler.ADOLSelectionActivityLauncher
    public void launch(ADOLSelectionContract contract, Function1<? super ADOLSelectionAction, Unit> onResult) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        RLog.i("ADOLSelectionActivityLauncherImpl", Camera2CameraImpl$$ExternalSyntheticOutline1.m("[Revy][ADOL] launch() called with contract: serviceAreaId=", contract.getServiceAreaId(), ", routeId=", contract.getRouteId()), (Throwable) null);
        this.pendingCallback.set(onResult);
        Activity activity = this.currentActivity.get().get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            launchFrom(activity, contract);
            return;
        }
        RLog.e("ADOLSelectionActivityLauncherImpl", "[Revy][ADOL] launch() - no valid foreground Activity available", (Throwable) null);
        this.pendingCallback.set(null);
        onResult.invoke(ADOLSelectionAction.RETURN_NOW);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AtomicReference<WeakReference<Activity>> atomicReference = this.currentActivity;
        atomicReference.compareAndSet(atomicReference.get(), new WeakReference<>(null));
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        ADOLSelectionAction aDOLSelectionActionValueOf;
        Activity activity = null;
        RLog.i("ADOLSelectionActivityLauncherImpl", EventListener$Factory$$ExternalSyntheticLambda0.m(requestCode, resultCode, "[Revy][ADOL] onActivityResult() requestCode=", ", resultCode="), (Throwable) null);
        if (requestCode != 9876) {
            RLog.i("ADOLSelectionActivityLauncherImpl", "[Revy][ADOL] onActivityResult() - ignoring, not our requestCode (expected 9876)", (Throwable) null);
            return;
        }
        Function1<ADOLSelectionAction, Unit> andSet = this.pendingCallback.getAndSet(null);
        Activity activity2 = this.launchingActivity.getAndSet(new WeakReference<>(null)).get();
        if (resultCode != -1 || data == null) {
            aDOLSelectionActionValueOf = null;
        } else {
            String stringExtra = data.getStringExtra(ADOLSelectionMapActivity.EXTRA_ACTION);
            if (stringExtra == null) {
                stringExtra = "";
            }
            try {
                aDOLSelectionActionValueOf = ADOLSelectionAction.valueOf(stringExtra);
            } catch (IllegalArgumentException unused) {
                aDOLSelectionActionValueOf = null;
            }
        }
        if (aDOLSelectionActionValueOf != null) {
            RLog.i("ADOLSelectionActivityLauncherImpl", "[Revy][ADOL] onActivityResult() - parsed action=" + aDOLSelectionActionValueOf + ", invoking callback", (Throwable) null);
            if (andSet != null) {
                andSet.invoke(aDOLSelectionActionValueOf);
                return;
            }
            return;
        }
        if (activity2 != null) {
            if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                activity = activity2;
            }
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.currentActivity.set(new WeakReference<>(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.currentActivity.set(new WeakReference<>(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
