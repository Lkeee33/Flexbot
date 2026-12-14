package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/RouteCoverageCounts;", "", "totalBagCount", "", "bagsWithRouteCount", "totalOvCount", "ovsWithRouteCount", "<init>", "(IIII)V", "getTotalBagCount", "()I", "getBagsWithRouteCount", "getTotalOvCount", "getOvsWithRouteCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteCoverageCounts {
    public static final int $stable = 0;
    private final int bagsWithRouteCount;
    private final int ovsWithRouteCount;
    private final int totalBagCount;
    private final int totalOvCount;

    public RouteCoverageCounts() {
        this(0, 0, 0, 0, 15, null);
    }

    public RouteCoverageCounts(int i2, int i3, int i4, int i5) {
        this.totalBagCount = i2;
        this.bagsWithRouteCount = i3;
        this.totalOvCount = i4;
        this.ovsWithRouteCount = i5;
    }

    public /* synthetic */ RouteCoverageCounts(int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5);
    }

    public static /* synthetic */ RouteCoverageCounts copy$default(RouteCoverageCounts routeCoverageCounts, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = routeCoverageCounts.totalBagCount;
        }
        if ((i6 & 2) != 0) {
            i3 = routeCoverageCounts.bagsWithRouteCount;
        }
        if ((i6 & 4) != 0) {
            i4 = routeCoverageCounts.totalOvCount;
        }
        if ((i6 & 8) != 0) {
            i5 = routeCoverageCounts.ovsWithRouteCount;
        }
        return routeCoverageCounts.copy(i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalBagCount() {
        return this.totalBagCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBagsWithRouteCount() {
        return this.bagsWithRouteCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalOvCount() {
        return this.totalOvCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getOvsWithRouteCount() {
        return this.ovsWithRouteCount;
    }

    public final RouteCoverageCounts copy(int totalBagCount, int bagsWithRouteCount, int totalOvCount, int ovsWithRouteCount) {
        return new RouteCoverageCounts(totalBagCount, bagsWithRouteCount, totalOvCount, ovsWithRouteCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteCoverageCounts)) {
            return false;
        }
        RouteCoverageCounts routeCoverageCounts = (RouteCoverageCounts) other;
        return this.totalBagCount == routeCoverageCounts.totalBagCount && this.bagsWithRouteCount == routeCoverageCounts.bagsWithRouteCount && this.totalOvCount == routeCoverageCounts.totalOvCount && this.ovsWithRouteCount == routeCoverageCounts.ovsWithRouteCount;
    }

    public final int getBagsWithRouteCount() {
        return this.bagsWithRouteCount;
    }

    public final int getOvsWithRouteCount() {
        return this.ovsWithRouteCount;
    }

    public final int getTotalBagCount() {
        return this.totalBagCount;
    }

    public final int getTotalOvCount() {
        return this.totalOvCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.ovsWithRouteCount) + F$$ExternalSyntheticOutline0.m(this.totalOvCount, F$$ExternalSyntheticOutline0.m(this.bagsWithRouteCount, Integer.hashCode(this.totalBagCount) * 31, 31), 31);
    }

    public String toString() {
        return BackEventCompat$$ExternalSyntheticOutline3.m(this.totalOvCount, this.ovsWithRouteCount, ", ovsWithRouteCount=", CrashDetailKeys.CLOSED_PARENTHESIS, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RouteCoverageCounts(totalBagCount=", this.totalBagCount, ", bagsWithRouteCount=", this.bagsWithRouteCount, ", totalOvCount="));
    }
}
