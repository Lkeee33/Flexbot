package com.amazon.flex.scheduling.instantoffers.reach;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapPoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReachSession.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/ReachState;", "", "ringCenter", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "health", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;)V", "getRingCenter", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "getHealth", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReachState {
    public static final int $stable = 8;
    private final LocationHealthReport health;
    private final SchedulingMapPoint ringCenter;

    public ReachState(SchedulingMapPoint schedulingMapPoint, LocationHealthReport health) {
        Intrinsics.checkNotNullParameter(health, "health");
        this.ringCenter = schedulingMapPoint;
        this.health = health;
    }

    public static /* synthetic */ ReachState copy$default(ReachState reachState, SchedulingMapPoint schedulingMapPoint, LocationHealthReport locationHealthReport, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            schedulingMapPoint = reachState.ringCenter;
        }
        if ((i2 & 2) != 0) {
            locationHealthReport = reachState.health;
        }
        return reachState.copy(schedulingMapPoint, locationHealthReport);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SchedulingMapPoint getRingCenter() {
        return this.ringCenter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocationHealthReport getHealth() {
        return this.health;
    }

    public final ReachState copy(SchedulingMapPoint ringCenter, LocationHealthReport health) {
        Intrinsics.checkNotNullParameter(health, "health");
        return new ReachState(ringCenter, health);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReachState)) {
            return false;
        }
        ReachState reachState = (ReachState) other;
        return Intrinsics.areEqual(this.ringCenter, reachState.ringCenter) && Intrinsics.areEqual(this.health, reachState.health);
    }

    public final LocationHealthReport getHealth() {
        return this.health;
    }

    public final SchedulingMapPoint getRingCenter() {
        return this.ringCenter;
    }

    public int hashCode() {
        SchedulingMapPoint schedulingMapPoint = this.ringCenter;
        return this.health.hashCode() + ((schedulingMapPoint == null ? 0 : schedulingMapPoint.hashCode()) * 31);
    }

    public String toString() {
        return "ReachState(ringCenter=" + this.ringCenter + ", health=" + this.health + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
