package com.amazon.rabbit.android.data.sync.override;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverrideItineraryRefreshTask.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/override/OverrideItineraryRefreshContract;", "", "refreshRateInSeconds", "", "<init>", "(Ljava/lang/Double;)V", "getRefreshRateInSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "copy", "(Ljava/lang/Double;)Lcom/amazon/rabbit/android/data/sync/override/OverrideItineraryRefreshContract;", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverrideItineraryRefreshContract {
    public static final int $stable = 0;
    private final Double refreshRateInSeconds;

    public OverrideItineraryRefreshContract(Double d2) {
        this.refreshRateInSeconds = d2;
    }

    public static /* synthetic */ OverrideItineraryRefreshContract copy$default(OverrideItineraryRefreshContract overrideItineraryRefreshContract, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = overrideItineraryRefreshContract.refreshRateInSeconds;
        }
        return overrideItineraryRefreshContract.copy(d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRefreshRateInSeconds() {
        return this.refreshRateInSeconds;
    }

    public final OverrideItineraryRefreshContract copy(Double refreshRateInSeconds) {
        return new OverrideItineraryRefreshContract(refreshRateInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OverrideItineraryRefreshContract) && Intrinsics.areEqual((Object) this.refreshRateInSeconds, (Object) ((OverrideItineraryRefreshContract) other).refreshRateInSeconds);
    }

    public final Double getRefreshRateInSeconds() {
        return this.refreshRateInSeconds;
    }

    public int hashCode() {
        Double d2 = this.refreshRateInSeconds;
        if (d2 == null) {
            return 0;
        }
        return d2.hashCode();
    }

    public String toString() {
        return "OverrideItineraryRefreshContract(refreshRateInSeconds=" + this.refreshRateInSeconds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
