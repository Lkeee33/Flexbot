package com.amazon.flex.scheduling.instantoffers.reach;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationHealthEvaluator.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthCheck;", "", "id", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthCheckId;", "status", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthStatus;", "finding", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "fixAction", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFixAction;", "<init>", "(Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthCheckId;Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthStatus;Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFixAction;)V", "getId", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthCheckId;", "getStatus", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthStatus;", "getFinding", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "getFixAction", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFixAction;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationHealthCheck {
    public static final int $stable = 8;
    private final LocationHealthFinding finding;
    private final LocationHealthFixAction fixAction;
    private final LocationHealthCheckId id;
    private final LocationHealthStatus status;

    public LocationHealthCheck(LocationHealthCheckId id, LocationHealthStatus status, LocationHealthFinding finding, LocationHealthFixAction locationHealthFixAction) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(finding, "finding");
        this.id = id;
        this.status = status;
        this.finding = finding;
        this.fixAction = locationHealthFixAction;
    }

    public /* synthetic */ LocationHealthCheck(LocationHealthCheckId locationHealthCheckId, LocationHealthStatus locationHealthStatus, LocationHealthFinding locationHealthFinding, LocationHealthFixAction locationHealthFixAction, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(locationHealthCheckId, locationHealthStatus, locationHealthFinding, (i2 & 8) != 0 ? null : locationHealthFixAction);
    }

    public static /* synthetic */ LocationHealthCheck copy$default(LocationHealthCheck locationHealthCheck, LocationHealthCheckId locationHealthCheckId, LocationHealthStatus locationHealthStatus, LocationHealthFinding locationHealthFinding, LocationHealthFixAction locationHealthFixAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            locationHealthCheckId = locationHealthCheck.id;
        }
        if ((i2 & 2) != 0) {
            locationHealthStatus = locationHealthCheck.status;
        }
        if ((i2 & 4) != 0) {
            locationHealthFinding = locationHealthCheck.finding;
        }
        if ((i2 & 8) != 0) {
            locationHealthFixAction = locationHealthCheck.fixAction;
        }
        return locationHealthCheck.copy(locationHealthCheckId, locationHealthStatus, locationHealthFinding, locationHealthFixAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocationHealthCheckId getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocationHealthStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocationHealthFinding getFinding() {
        return this.finding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocationHealthFixAction getFixAction() {
        return this.fixAction;
    }

    public final LocationHealthCheck copy(LocationHealthCheckId id, LocationHealthStatus status, LocationHealthFinding finding, LocationHealthFixAction fixAction) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(finding, "finding");
        return new LocationHealthCheck(id, status, finding, fixAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationHealthCheck)) {
            return false;
        }
        LocationHealthCheck locationHealthCheck = (LocationHealthCheck) other;
        return this.id == locationHealthCheck.id && this.status == locationHealthCheck.status && Intrinsics.areEqual(this.finding, locationHealthCheck.finding) && this.fixAction == locationHealthCheck.fixAction;
    }

    public final LocationHealthFinding getFinding() {
        return this.finding;
    }

    public final LocationHealthFixAction getFixAction() {
        return this.fixAction;
    }

    public final LocationHealthCheckId getId() {
        return this.id;
    }

    public final LocationHealthStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = (this.finding.hashCode() + ((this.status.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31;
        LocationHealthFixAction locationHealthFixAction = this.fixAction;
        return iHashCode + (locationHealthFixAction == null ? 0 : locationHealthFixAction.hashCode());
    }

    public String toString() {
        return "LocationHealthCheck(id=" + this.id + ", status=" + this.status + ", finding=" + this.finding + ", fixAction=" + this.fixAction + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
