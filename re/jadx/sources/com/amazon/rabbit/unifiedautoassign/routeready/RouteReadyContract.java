package com.amazon.rabbit.unifiedautoassign.routeready;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteReadyContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyContract;", "", "shelfList", "", "", "routeId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getShelfList", "()Ljava/util/List;", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteReadyContract {
    public static final int $stable = 8;
    private final String routeId;
    private final List<String> shelfList;

    public RouteReadyContract(List<String> shelfList, String str) {
        Intrinsics.checkNotNullParameter(shelfList, "shelfList");
        this.shelfList = shelfList;
        this.routeId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteReadyContract copy$default(RouteReadyContract routeReadyContract, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = routeReadyContract.shelfList;
        }
        if ((i2 & 2) != 0) {
            str = routeReadyContract.routeId;
        }
        return routeReadyContract.copy(list, str);
    }

    public final List<String> component1() {
        return this.shelfList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final RouteReadyContract copy(List<String> shelfList, String routeId) {
        Intrinsics.checkNotNullParameter(shelfList, "shelfList");
        return new RouteReadyContract(shelfList, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteReadyContract)) {
            return false;
        }
        RouteReadyContract routeReadyContract = (RouteReadyContract) other;
        return Intrinsics.areEqual(this.shelfList, routeReadyContract.shelfList) && Intrinsics.areEqual(this.routeId, routeReadyContract.routeId);
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final List<String> getShelfList() {
        return this.shelfList;
    }

    public int hashCode() {
        int iHashCode = this.shelfList.hashCode() * 31;
        String str = this.routeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("RouteReadyContract(shelfList=", ", routeId=", this.routeId, CrashDetailKeys.CLOSED_PARENTHESIS, this.shelfList);
    }
}
