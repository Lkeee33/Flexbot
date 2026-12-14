package com.amazon.nav.navigation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoadUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/nav/navigation/RoadUpdate;", "", "currentRoad", "Lcom/amazon/nav/navigation/Road;", "nextRoad", "<init>", "(Lcom/amazon/nav/navigation/Road;Lcom/amazon/nav/navigation/Road;)V", "getCurrentRoad", "()Lcom/amazon/nav/navigation/Road;", "getNextRoad", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoadUpdate {
    private final Road currentRoad;
    private final Road nextRoad;

    public RoadUpdate(Road currentRoad, Road road) {
        Intrinsics.checkNotNullParameter(currentRoad, "currentRoad");
        this.currentRoad = currentRoad;
        this.nextRoad = road;
    }

    public static /* synthetic */ RoadUpdate copy$default(RoadUpdate roadUpdate, Road road, Road road2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            road = roadUpdate.currentRoad;
        }
        if ((i2 & 2) != 0) {
            road2 = roadUpdate.nextRoad;
        }
        return roadUpdate.copy(road, road2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Road getCurrentRoad() {
        return this.currentRoad;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Road getNextRoad() {
        return this.nextRoad;
    }

    public final RoadUpdate copy(Road currentRoad, Road nextRoad) {
        Intrinsics.checkNotNullParameter(currentRoad, "currentRoad");
        return new RoadUpdate(currentRoad, nextRoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoadUpdate)) {
            return false;
        }
        RoadUpdate roadUpdate = (RoadUpdate) other;
        return Intrinsics.areEqual(this.currentRoad, roadUpdate.currentRoad) && Intrinsics.areEqual(this.nextRoad, roadUpdate.nextRoad);
    }

    public final Road getCurrentRoad() {
        return this.currentRoad;
    }

    public final Road getNextRoad() {
        return this.nextRoad;
    }

    public int hashCode() {
        int iHashCode = this.currentRoad.hashCode() * 31;
        Road road = this.nextRoad;
        return iHashCode + (road == null ? 0 : road.hashCode());
    }

    public String toString() {
        return "RoadUpdate(currentRoad=" + this.currentRoad + ", nextRoad=" + this.nextRoad + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
