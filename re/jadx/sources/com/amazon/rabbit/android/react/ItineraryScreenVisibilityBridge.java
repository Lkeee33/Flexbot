package com.amazon.rabbit.android.react;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryScreenVisibilityBridge.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u001c\u0010\f\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u001c\u0010\r\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u001c\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0007R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/react/ItineraryScreenVisibilityBridge;", "", "<init>", "()V", "appearEmitters", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function1;", "", "", "disappearEmitters", "registerAppear", "emitter", "unregisterAppear", "registerDisappear", "unregisterDisappear", "notifyDidAppear", "screen", "notifyDidDisappear", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryScreenVisibilityBridge {
    public static final ItineraryScreenVisibilityBridge INSTANCE = new ItineraryScreenVisibilityBridge();
    private static final CopyOnWriteArraySet<Function1<String, Unit>> appearEmitters = new CopyOnWriteArraySet<>();
    private static final CopyOnWriteArraySet<Function1<String, Unit>> disappearEmitters = new CopyOnWriteArraySet<>();
    public static final int $stable = 8;

    private ItineraryScreenVisibilityBridge() {
    }

    @JvmStatic
    public static final void notifyDidAppear(String screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Iterator<T> it = appearEmitters.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(screen);
        }
    }

    @JvmStatic
    public static final void notifyDidDisappear(String screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Iterator<T> it = disappearEmitters.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(screen);
        }
    }

    @JvmStatic
    public static final void registerAppear(Function1<? super String, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        appearEmitters.add(emitter);
    }

    @JvmStatic
    public static final void registerDisappear(Function1<? super String, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        disappearEmitters.add(emitter);
    }

    @JvmStatic
    public static final void unregisterAppear(Function1<? super String, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        appearEmitters.remove(emitter);
    }

    @JvmStatic
    public static final void unregisterDisappear(Function1<? super String, Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        disappearEmitters.remove(emitter);
    }
}
