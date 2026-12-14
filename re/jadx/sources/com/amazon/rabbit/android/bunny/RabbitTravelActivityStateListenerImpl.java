package com.amazon.rabbit.android.bunny;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.ble.AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.bivis.middleware.utils.RabbitAppForegroundStatusListener;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RabbitTravelActivityStateListenerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0011¢\u0006\u0004\b\u0005\u0010\u0007J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001cH\u0016J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\nH\u0002J\u0010\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/bunny/RabbitTravelActivityStateListenerImpl;", "Lcom/amazon/rabbit/android/bunny/RabbitTravelActivityStateListener;", "Lcom/amazon/bivis/middleware/utils/RabbitAppForegroundStatusListener;", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "()V", "travelActivitySet", "Ljava/util/concurrent/CopyOnWriteArraySet;", "", "foregroundCountLock", "", "foregroundCount", "", "travelActivityForegroundStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "appForegroundStateFlow", "observeTravelActivityInForeground", "Lkotlinx/coroutines/flow/StateFlow;", "observeAppInForeground", "rabbitAppForegroundStatusFlow", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "handleActivityStateForeground", "activityName", "normalizeActivityName", "handleActivityStateBackground", "Companion", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitTravelActivityStateListenerImpl implements RabbitTravelActivityStateListener, RabbitAppForegroundStatusListener {
    public static final int BUFFER_SIZE = 64;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PACKAGE_PREFIX = "com.amazon.rabbit.";
    private final MutableStateFlow<Boolean> appForegroundStateFlow;
    private final CoroutineScope defaultScope;

    @GuardedBy("foregroundCountLock")
    private int foregroundCount;
    private final Object foregroundCountLock;
    private final MutableStateFlow<Boolean> travelActivityForegroundStateFlow;
    private final CopyOnWriteArraySet<String> travelActivitySet;

    /* JADX INFO: compiled from: RabbitTravelActivityStateListenerImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\b8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/bunny/RabbitTravelActivityStateListenerImpl$Companion;", "", "<init>", "()V", "BUFFER_SIZE", "", "getBUFFER_SIZE$RabbitBunnyIntegration_Android_release$annotations", "PACKAGE_PREFIX", "", "getPACKAGE_PREFIX$RabbitBunnyIntegration_Android_release$annotations", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getBUFFER_SIZE$RabbitBunnyIntegration_Android_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getPACKAGE_PREFIX$RabbitBunnyIntegration_Android_release$annotations() {
        }
    }

    @Inject
    public RabbitTravelActivityStateListenerImpl() {
        this(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()));
    }

    public RabbitTravelActivityStateListenerImpl(CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        this.defaultScope = defaultScope;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.add("android.presentation.navigation.NavigationActivity");
        copyOnWriteArraySet.add("android.presentation.itinerary.NewItineraryActivity");
        copyOnWriteArraySet.add("android.presentation.wayfinding.WayfindingOverviewActivity");
        copyOnWriteArraySet.add("android.presentation.itinerary.LaunchStopExecutionStateMachineActivity");
        copyOnWriteArraySet.add("android.presentation.navigation.shim.NavigationShimActivity");
        this.travelActivitySet = copyOnWriteArraySet;
        this.foregroundCountLock = new Object();
        Boolean bool = Boolean.FALSE;
        this.travelActivityForegroundStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.appForegroundStateFlow = StateFlowKt.MutableStateFlow(bool);
    }

    private final void handleActivityStateBackground(String activityName) {
        if (this.travelActivitySet.contains(normalizeActivityName(activityName))) {
            synchronized (this.foregroundCountLock) {
                try {
                    int i2 = this.foregroundCount - 1;
                    this.foregroundCount = i2;
                    Logger logger = Logger.INSTANCE;
                    String str = "Travel Activity Foreground Count " + i2;
                    if (logger.getDEBUG()) {
                        logger.getTAG();
                        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
                        Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
                        logger.format(clsLookupClass, str);
                    }
                    this.travelActivityForegroundStateFlow.setValue(Boolean.valueOf(this.foregroundCount > 0));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void handleActivityStateForeground(String activityName) {
        if (this.travelActivitySet.contains(normalizeActivityName(activityName))) {
            synchronized (this.foregroundCountLock) {
                try {
                    boolean z2 = true;
                    int i2 = this.foregroundCount + 1;
                    this.foregroundCount = i2;
                    Logger logger = Logger.INSTANCE;
                    String str = "Travel Activity Foreground Count " + i2;
                    if (logger.getDEBUG()) {
                        logger.getTAG();
                        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
                        Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
                        logger.format(clsLookupClass, str);
                    }
                    MutableStateFlow<Boolean> mutableStateFlow = this.travelActivityForegroundStateFlow;
                    if (this.foregroundCount <= 0) {
                        z2 = false;
                    }
                    mutableStateFlow.setValue(Boolean.valueOf(z2));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final String normalizeActivityName(String activityName) {
        return StringsKt__StringsJVMKt.replace$default(activityName, PACKAGE_PREFIX, "", false, 4, (Object) null);
    }

    @Override // com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListener
    public StateFlow<Boolean> observeAppInForeground() {
        return FlowKt.asStateFlow(this.appForegroundStateFlow);
    }

    @Override // com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListener
    public StateFlow<Boolean> observeTravelActivityInForeground() {
        return FlowKt.asStateFlow(this.travelActivityForegroundStateFlow);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityCreated ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityDestroyed ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityPaused ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
        this.appForegroundStateFlow.setValue(Boolean.FALSE);
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        handleActivityStateBackground(localClassName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityResumed ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
        this.appForegroundStateFlow.setValue(Boolean.TRUE);
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        handleActivityStateForeground(localClassName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivitySaveInstanceState ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityStarted ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onActivityStopped ", activity.getLocalClassName());
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
    }

    @Override // com.amazon.bivis.middleware.utils.RabbitAppForegroundStatusListener
    public StateFlow<Boolean> rabbitAppForegroundStatusFlow() {
        return FlowKt.asStateFlow(this.appForegroundStateFlow);
    }
}
