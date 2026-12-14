package com.amazon.rabbit.android.presentation.reactnative.perf;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: ColdStartPhaseRegistry.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/ColdStartPhaseRegistry;", "", "<init>", "()V", "reactNativeLoadMs", "", "Ljava/lang/Long;", "nativeInitDoneMs", "emittedFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getEmittedFlag", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setReactNativeLoadMs", "", "ms", "setNativeInitDone", "snapshot", "Lcom/amazon/rabbit/android/presentation/reactnative/perf/ColdStartSnapshot;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColdStartPhaseRegistry {
    private static volatile Long nativeInitDoneMs;
    private static volatile Long reactNativeLoadMs;
    public static final ColdStartPhaseRegistry INSTANCE = new ColdStartPhaseRegistry();
    private static final AtomicBoolean emittedFlag = new AtomicBoolean(false);
    public static final int $stable = 8;

    private ColdStartPhaseRegistry() {
    }

    public final AtomicBoolean getEmittedFlag() {
        return emittedFlag;
    }

    public final void setNativeInitDone(long ms) {
        if (nativeInitDoneMs == null) {
            nativeInitDoneMs = Long.valueOf(ms);
        }
    }

    public final void setReactNativeLoadMs(long ms) {
        if (reactNativeLoadMs == null) {
            reactNativeLoadMs = Long.valueOf(ms);
        }
    }

    public final ColdStartSnapshot snapshot() {
        return new ColdStartSnapshot(reactNativeLoadMs, nativeInitDoneMs);
    }
}
