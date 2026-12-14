package com.amazon.rabbit.android.react;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteInjectionActionBridge.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\b\u0010\r\u001a\u00020\nH\u0007J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\b\u0010\u0010\u001a\u00020\nH\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\b\u0010\u0013\u001a\u00020\nH\u0007J\r\u0010\u0014\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0015R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/react/RouteInjectionActionBridge;", "", "<init>", "()V", "onGotItHandler", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/Runnable;", "onViewItineraryHandler", "onViewMapHandler", "setGotItHandler", "", "handler", "clearGotItHandler", "notifyGotIt", "setViewItineraryHandler", "clearViewItineraryHandler", "notifyViewItinerary", "setViewMapHandler", "clearViewMapHandler", "notifyViewMap", AttestationMetricValue.FLOW_RESET, "reset$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteInjectionActionBridge {
    public static final RouteInjectionActionBridge INSTANCE = new RouteInjectionActionBridge();
    private static final AtomicReference<Runnable> onGotItHandler = new AtomicReference<>(null);
    private static final AtomicReference<Runnable> onViewItineraryHandler = new AtomicReference<>(null);
    private static final AtomicReference<Runnable> onViewMapHandler = new AtomicReference<>(null);
    public static final int $stable = 8;

    private RouteInjectionActionBridge() {
    }

    @JvmStatic
    public static final void clearGotItHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onGotItHandler.compareAndSet(handler, null);
    }

    @JvmStatic
    public static final void clearViewItineraryHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onViewItineraryHandler.compareAndSet(handler, null);
    }

    @JvmStatic
    public static final void clearViewMapHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onViewMapHandler.compareAndSet(handler, null);
    }

    @JvmStatic
    public static final void notifyGotIt() {
        Runnable runnable = onGotItHandler.get();
        if (runnable != null) {
            runnable.run();
        }
    }

    @JvmStatic
    public static final void notifyViewItinerary() {
        Runnable runnable = onViewItineraryHandler.get();
        if (runnable != null) {
            runnable.run();
        }
    }

    @JvmStatic
    public static final void notifyViewMap() {
        Runnable runnable = onViewMapHandler.get();
        if (runnable != null) {
            runnable.run();
        }
    }

    @JvmStatic
    public static final void setGotItHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onGotItHandler.set(handler);
    }

    @JvmStatic
    public static final void setViewItineraryHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onViewItineraryHandler.set(handler);
    }

    @JvmStatic
    public static final void setViewMapHandler(Runnable handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        onViewMapHandler.set(handler);
    }

    @VisibleForTesting
    public final void reset$app_StandaloneDefaultPermProdRelease() {
        onGotItHandler.set(null);
        onViewItineraryHandler.set(null);
        onViewMapHandler.set(null);
    }
}
