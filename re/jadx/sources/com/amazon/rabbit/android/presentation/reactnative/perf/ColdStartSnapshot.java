package com.amazon.rabbit.android.presentation.reactnative.perf;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColdStartPhaseRegistry.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/ColdStartSnapshot;", "", "reactNativeLoadMs", "", "nativeInitDoneMs", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "getReactNativeLoadMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNativeInitDoneMs", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/amazon/rabbit/android/presentation/reactnative/perf/ColdStartSnapshot;", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ColdStartSnapshot {
    public static final int $stable = 0;
    private final Long nativeInitDoneMs;
    private final Long reactNativeLoadMs;

    public ColdStartSnapshot(Long l2, Long l3) {
        this.reactNativeLoadMs = l2;
        this.nativeInitDoneMs = l3;
    }

    public static /* synthetic */ ColdStartSnapshot copy$default(ColdStartSnapshot coldStartSnapshot, Long l2, Long l3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = coldStartSnapshot.reactNativeLoadMs;
        }
        if ((i2 & 2) != 0) {
            l3 = coldStartSnapshot.nativeInitDoneMs;
        }
        return coldStartSnapshot.copy(l2, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getReactNativeLoadMs() {
        return this.reactNativeLoadMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getNativeInitDoneMs() {
        return this.nativeInitDoneMs;
    }

    public final ColdStartSnapshot copy(Long reactNativeLoadMs, Long nativeInitDoneMs) {
        return new ColdStartSnapshot(reactNativeLoadMs, nativeInitDoneMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColdStartSnapshot)) {
            return false;
        }
        ColdStartSnapshot coldStartSnapshot = (ColdStartSnapshot) other;
        return Intrinsics.areEqual(this.reactNativeLoadMs, coldStartSnapshot.reactNativeLoadMs) && Intrinsics.areEqual(this.nativeInitDoneMs, coldStartSnapshot.nativeInitDoneMs);
    }

    public final Long getNativeInitDoneMs() {
        return this.nativeInitDoneMs;
    }

    public final Long getReactNativeLoadMs() {
        return this.reactNativeLoadMs;
    }

    public int hashCode() {
        Long l2 = this.reactNativeLoadMs;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.nativeInitDoneMs;
        return iHashCode + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        return "ColdStartSnapshot(reactNativeLoadMs=" + this.reactNativeLoadMs + ", nativeInitDoneMs=" + this.nativeInitDoneMs + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
