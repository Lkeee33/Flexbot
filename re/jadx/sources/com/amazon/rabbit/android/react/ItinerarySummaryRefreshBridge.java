package com.amazon.rabbit.android.react;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItinerarySummaryRefreshBridge.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u0016\u0010\n\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\b\u0010\u000b\u001a\u00020\u0007H\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/react/ItinerarySummaryRefreshBridge;", "", "<init>", "()V", "emitters", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function0;", "", "register", "emitter", "unregister", "notifyShouldRefresh", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItinerarySummaryRefreshBridge {
    public static final ItinerarySummaryRefreshBridge INSTANCE = new ItinerarySummaryRefreshBridge();
    private static final CopyOnWriteArraySet<Function0<Unit>> emitters = new CopyOnWriteArraySet<>();
    public static final int $stable = 8;

    private ItinerarySummaryRefreshBridge() {
    }

    @JvmStatic
    public static final void notifyShouldRefresh() {
        Iterator<T> it = emitters.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    @JvmStatic
    public static final void register(Function0<Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitters.add(emitter);
    }

    @JvmStatic
    public static final void unregister(Function0<Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitters.remove(emitter);
    }
}
