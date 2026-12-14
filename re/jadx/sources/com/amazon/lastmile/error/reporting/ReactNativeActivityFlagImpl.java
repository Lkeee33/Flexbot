package com.amazon.lastmile.error.reporting;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.imagecapture.TakePictureRequest$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.grid.LazyGridState$$ExternalSyntheticLambda2;
import androidx.media3.common.MimeTypes;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.scanner.CameraScanEventTracker$$ExternalSyntheticLambda0;
import com.facebook.react.uimanager.ViewManagerRegistry$$ExternalSyntheticLambda5;
import com.swmansion.gesturehandler.core.GestureHandler$$ExternalSyntheticLambda0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactNativeActivityFlag.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR6\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/error/reporting/ReactNativeActivityFlagImpl;", "Lcom/amazon/lastmile/error/reporting/ReactNativeActivityFlag;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "scheduler", "Lkotlin/Function2;", "Ljava/lang/Runnable;", "", "", "getScheduler$impl_release$annotations", "()V", "getScheduler$impl_release", "()Lkotlin/jvm/functions/Function2;", "setScheduler$impl_release", "(Lkotlin/jvm/functions/Function2;)V", "activatedThisProcess", "", "markActive", "scheduleReset", "previousRunCrashed", "isActive", AttestationMetricValue.FLOW_RESET, "Companion", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReactNativeActivityFlagImpl implements ReactNativeActivityFlag {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFERRED_RESET_DELAY_MILLIS = 5000;
    private static final String KEY_ACTIVE = "active";
    public static final String PREFS_NAME = "react_native_activity_flag";
    private volatile boolean activatedThisProcess;
    private final Application application;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;
    private Function2<? super Runnable, ? super Long, Unit> scheduler;

    /* JADX INFO: compiled from: ReactNativeActivityFlag.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\t8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/amazon/lastmile/error/reporting/ReactNativeActivityFlagImpl$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "getPREFS_NAME$impl_release$annotations", "KEY_ACTIVE", "DEFERRED_RESET_DELAY_MILLIS", "", "getDEFERRED_RESET_DELAY_MILLIS$impl_release$annotations", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getDEFERRED_RESET_DELAY_MILLIS$impl_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getPREFS_NAME$impl_release$annotations() {
        }
    }

    public ReactNativeActivityFlagImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.prefs = LazyKt.lazy(new CameraScanEventTracker$$ExternalSyntheticLambda0(this, 5));
        this.scheduler = new LazyGridState$$ExternalSyntheticLambda2(2);
    }

    private final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getScheduler$impl_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(ReactNativeActivityFlagImpl reactNativeActivityFlagImpl) {
        return reactNativeActivityFlagImpl.application.getSharedPreferences(PREFS_NAME, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        getPrefs().edit().putBoolean("active", false).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleReset$lambda$1(ReactNativeActivityFlagImpl reactNativeActivityFlagImpl) {
        if (reactNativeActivityFlagImpl.activatedThisProcess) {
            return;
        }
        reactNativeActivityFlagImpl.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scheduler$lambda$0(Runnable runnable, long j2) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        HandlerThread handlerThread = new HandlerThread("ReactNativeActivityFlagReset");
        handlerThread.start();
        new Handler(handlerThread.getLooper()).postDelayed(new TakePictureRequest$$ExternalSyntheticLambda0(1, runnable, handlerThread), j2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduler$lambda$0$1(Runnable runnable, HandlerThread handlerThread) {
        runnable.run();
        handlerThread.quitSafely();
    }

    public final Function2<Runnable, Long, Unit> getScheduler$impl_release() {
        return this.scheduler;
    }

    @Override // com.amazon.lastmile.error.reporting.ReactNativeActivityFlag
    public boolean isActive() {
        return getPrefs().getBoolean("active", false);
    }

    @Override // com.amazon.lastmile.error.reporting.ReactNativeActivityFlag
    public void markActive() {
        this.activatedThisProcess = true;
        if (getPrefs().getBoolean("active", false)) {
            return;
        }
        getPrefs().edit().putBoolean("active", true).commit();
    }

    @Override // com.amazon.lastmile.error.reporting.ReactNativeActivityFlag
    public void scheduleReset(boolean previousRunCrashed) {
        if (previousRunCrashed) {
            this.scheduler.invoke(new GestureHandler$$ExternalSyntheticLambda0(this, 1), 5000L);
        } else {
            this.scheduler.invoke(new ViewManagerRegistry$$ExternalSyntheticLambda5(this, 2), 0L);
        }
    }

    public final void setScheduler$impl_release(Function2<? super Runnable, ? super Long, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.scheduler = function2;
    }
}
