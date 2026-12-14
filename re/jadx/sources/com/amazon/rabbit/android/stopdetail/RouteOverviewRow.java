package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ<\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/RouteOverviewRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "stopId", "", "routeCount", "", "bagCount", "overflowCount", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getStopId", "()Ljava/lang/String;", "getRouteCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBagCount", "getOverflowCount", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/stopdetail/RouteOverviewRow;", "equals", "hashCode", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteOverviewRow implements TreeNodeValue {
    private final Integer bagCount;
    private final Integer overflowCount;
    private final Integer routeCount;
    private final String stopId;

    public RouteOverviewRow(String stopId, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.routeCount = num;
        this.bagCount = num2;
        this.overflowCount = num3;
    }

    public /* synthetic */ RouteOverviewRow(String str, Integer num, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : num3);
    }

    public static /* synthetic */ RouteOverviewRow copy$default(RouteOverviewRow routeOverviewRow, String str, Integer num, Integer num2, Integer num3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeOverviewRow.stopId;
        }
        if ((i2 & 2) != 0) {
            num = routeOverviewRow.routeCount;
        }
        if ((i2 & 4) != 0) {
            num2 = routeOverviewRow.bagCount;
        }
        if ((i2 & 8) != 0) {
            num3 = routeOverviewRow.overflowCount;
        }
        return routeOverviewRow.copy(str, num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRouteCount() {
        return this.routeCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBagCount() {
        return this.bagCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getOverflowCount() {
        return this.overflowCount;
    }

    public final RouteOverviewRow copy(String stopId, Integer routeCount, Integer bagCount, Integer overflowCount) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new RouteOverviewRow(stopId, routeCount, bagCount, overflowCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteOverviewRow)) {
            return false;
        }
        RouteOverviewRow routeOverviewRow = (RouteOverviewRow) other;
        return Intrinsics.areEqual(this.stopId, routeOverviewRow.stopId) && Intrinsics.areEqual(this.routeCount, routeOverviewRow.routeCount) && Intrinsics.areEqual(this.bagCount, routeOverviewRow.bagCount) && Intrinsics.areEqual(this.overflowCount, routeOverviewRow.overflowCount);
    }

    public final Integer getBagCount() {
        return this.bagCount;
    }

    public final Integer getOverflowCount() {
        return this.overflowCount;
    }

    public final Integer getRouteCount() {
        return this.routeCount;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        int iHashCode = this.stopId.hashCode() * 31;
        Integer num = this.routeCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bagCount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.overflowCount;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof RouteOverviewRow) && Intrinsics.areEqual(this.stopId, ((RouteOverviewRow) other).stopId);
    }

    public String toString() {
        return "RouteOverviewRow(stopId=" + this.stopId + ", routeCount=" + this.routeCount + ", bagCount=" + this.bagCount + ", overflowCount=" + this.overflowCount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
