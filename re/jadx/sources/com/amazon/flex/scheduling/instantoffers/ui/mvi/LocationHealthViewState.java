package com.amazon.flex.scheduling.instantoffers.ui.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.instantoffers.reach.LocationHealthReport;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferReachViewState.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/LocationHealthViewState;", "", "report", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;", "showsAlert", "", "<init>", "(Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;Z)V", "getReport", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;", "getShowsAlert", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationHealthViewState {
    public static final int $stable = 8;
    private final LocationHealthReport report;
    private final boolean showsAlert;

    public LocationHealthViewState(LocationHealthReport report, boolean z2) {
        Intrinsics.checkNotNullParameter(report, "report");
        this.report = report;
        this.showsAlert = z2;
    }

    public /* synthetic */ LocationHealthViewState(LocationHealthReport locationHealthReport, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(locationHealthReport, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ LocationHealthViewState copy$default(LocationHealthViewState locationHealthViewState, LocationHealthReport locationHealthReport, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            locationHealthReport = locationHealthViewState.report;
        }
        if ((i2 & 2) != 0) {
            z2 = locationHealthViewState.showsAlert;
        }
        return locationHealthViewState.copy(locationHealthReport, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocationHealthReport getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowsAlert() {
        return this.showsAlert;
    }

    public final LocationHealthViewState copy(LocationHealthReport report, boolean showsAlert) {
        Intrinsics.checkNotNullParameter(report, "report");
        return new LocationHealthViewState(report, showsAlert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationHealthViewState)) {
            return false;
        }
        LocationHealthViewState locationHealthViewState = (LocationHealthViewState) other;
        return Intrinsics.areEqual(this.report, locationHealthViewState.report) && this.showsAlert == locationHealthViewState.showsAlert;
    }

    public final LocationHealthReport getReport() {
        return this.report;
    }

    public final boolean getShowsAlert() {
        return this.showsAlert;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showsAlert) + (this.report.hashCode() * 31);
    }

    public String toString() {
        return "LocationHealthViewState(report=" + this.report + ", showsAlert=" + this.showsAlert + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
