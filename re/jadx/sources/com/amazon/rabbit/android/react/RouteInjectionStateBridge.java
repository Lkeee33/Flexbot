package com.amazon.rabbit.android.react;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteInjectionStateBridge.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0007H\u0007J\u001c\u0010\r\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u001c\u0010\u000f\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0007R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00070\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/react/RouteInjectionStateBridge;", "", "<init>", "()V", "emitters", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function1;", "Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState;", "", "lastState", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "getLastState", "register", "emitter", "unregister", "notifyStateChanged", "state", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteInjectionStateBridge {
    public static final RouteInjectionStateBridge INSTANCE = new RouteInjectionStateBridge();
    private static final CopyOnWriteArraySet<Function1<RouteInjectionBridgeState, Unit>> emitters = new CopyOnWriteArraySet<>();
    private static final AtomicReference<RouteInjectionBridgeState> lastState = new AtomicReference<>(RouteInjectionBridgeState.INSTANCE.getNONE());
    public static final int $stable = 8;

    private RouteInjectionStateBridge() {
    }

    @JvmStatic
    public static final RouteInjectionBridgeState getLastState() {
        RouteInjectionBridgeState routeInjectionBridgeState = lastState.get();
        Intrinsics.checkNotNullExpressionValue(routeInjectionBridgeState, "get(...)");
        return routeInjectionBridgeState;
    }

    @JvmStatic
    public static final void notifyStateChanged(RouteInjectionBridgeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        lastState.set(state);
        Iterator<T> it = emitters.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(state);
        }
    }

    @JvmStatic
    public static final void register(Function1<? super RouteInjectionBridgeState, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitters.add(emitter);
    }

    @JvmStatic
    public static final void unregister(Function1<? super RouteInjectionBridgeState, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitters.remove(emitter);
    }
}
