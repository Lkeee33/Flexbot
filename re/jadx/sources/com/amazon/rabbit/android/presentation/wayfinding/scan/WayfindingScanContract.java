package com.amazon.rabbit.android.presentation.wayfinding.scan;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingScanBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/scan/WayfindingScanContract;", "", "stopId", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "delegate", "Lcom/amazon/rabbit/android/presentation/wayfinding/scan/WayfindingScanDelegate;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Lcom/amazon/rabbit/android/presentation/wayfinding/scan/WayfindingScanDelegate;)V", "getStopId", "()Ljava/lang/String;", "getSubstopIds", "()Ljava/util/Set;", "getDelegate", "()Lcom/amazon/rabbit/android/presentation/wayfinding/scan/WayfindingScanDelegate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WayfindingScanContract {
    public static final int $stable = 8;
    private final WayfindingScanDelegate delegate;
    private final String stopId;
    private final Set<String> substopIds;

    public WayfindingScanContract(String stopId, Set<String> substopIds, WayfindingScanDelegate delegate) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.stopId = stopId;
        this.substopIds = substopIds;
        this.delegate = delegate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WayfindingScanContract copy$default(WayfindingScanContract wayfindingScanContract, String str, Set set, WayfindingScanDelegate wayfindingScanDelegate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wayfindingScanContract.stopId;
        }
        if ((i2 & 2) != 0) {
            set = wayfindingScanContract.substopIds;
        }
        if ((i2 & 4) != 0) {
            wayfindingScanDelegate = wayfindingScanContract.delegate;
        }
        return wayfindingScanContract.copy(str, set, wayfindingScanDelegate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final Set<String> component2() {
        return this.substopIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WayfindingScanDelegate getDelegate() {
        return this.delegate;
    }

    public final WayfindingScanContract copy(String stopId, Set<String> substopIds, WayfindingScanDelegate delegate) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new WayfindingScanContract(stopId, substopIds, delegate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WayfindingScanContract)) {
            return false;
        }
        WayfindingScanContract wayfindingScanContract = (WayfindingScanContract) other;
        return Intrinsics.areEqual(this.stopId, wayfindingScanContract.stopId) && Intrinsics.areEqual(this.substopIds, wayfindingScanContract.substopIds) && Intrinsics.areEqual(this.delegate, wayfindingScanContract.delegate);
    }

    public final WayfindingScanDelegate getDelegate() {
        return this.delegate;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final Set<String> getSubstopIds() {
        return this.substopIds;
    }

    public int hashCode() {
        return this.delegate.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.substopIds, this.stopId.hashCode() * 31, 31);
    }

    public String toString() {
        return "WayfindingScanContract(stopId=" + this.stopId + ", substopIds=" + this.substopIds + ", delegate=" + this.delegate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
