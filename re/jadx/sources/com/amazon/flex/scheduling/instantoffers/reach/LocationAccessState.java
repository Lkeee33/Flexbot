package com.amazon.flex.scheduling.instantoffers.reach;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationHealthEvaluator.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationAccessState;", "", "isLocationEnabled", "", "hasFineLocation", "hasCoarseLocation", "hasBackgroundLocation", "canAskForBackgroundLocation", "<init>", "(ZZZZZ)V", "()Z", "getHasFineLocation", "getHasCoarseLocation", "getHasBackgroundLocation", "getCanAskForBackgroundLocation", "hasLocationAccess", "getHasLocationAccess", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationAccessState {
    public static final int $stable = 0;
    private final boolean canAskForBackgroundLocation;
    private final boolean hasBackgroundLocation;
    private final boolean hasCoarseLocation;
    private final boolean hasFineLocation;
    private final boolean isLocationEnabled;

    public LocationAccessState(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.isLocationEnabled = z2;
        this.hasFineLocation = z3;
        this.hasCoarseLocation = z4;
        this.hasBackgroundLocation = z5;
        this.canAskForBackgroundLocation = z6;
    }

    public static /* synthetic */ LocationAccessState copy$default(LocationAccessState locationAccessState, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = locationAccessState.isLocationEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = locationAccessState.hasFineLocation;
        }
        if ((i2 & 4) != 0) {
            z4 = locationAccessState.hasCoarseLocation;
        }
        if ((i2 & 8) != 0) {
            z5 = locationAccessState.hasBackgroundLocation;
        }
        if ((i2 & 16) != 0) {
            z6 = locationAccessState.canAskForBackgroundLocation;
        }
        boolean z7 = z6;
        boolean z8 = z4;
        return locationAccessState.copy(z2, z3, z8, z5, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLocationEnabled() {
        return this.isLocationEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasFineLocation() {
        return this.hasFineLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasCoarseLocation() {
        return this.hasCoarseLocation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasBackgroundLocation() {
        return this.hasBackgroundLocation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanAskForBackgroundLocation() {
        return this.canAskForBackgroundLocation;
    }

    public final LocationAccessState copy(boolean isLocationEnabled, boolean hasFineLocation, boolean hasCoarseLocation, boolean hasBackgroundLocation, boolean canAskForBackgroundLocation) {
        return new LocationAccessState(isLocationEnabled, hasFineLocation, hasCoarseLocation, hasBackgroundLocation, canAskForBackgroundLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationAccessState)) {
            return false;
        }
        LocationAccessState locationAccessState = (LocationAccessState) other;
        return this.isLocationEnabled == locationAccessState.isLocationEnabled && this.hasFineLocation == locationAccessState.hasFineLocation && this.hasCoarseLocation == locationAccessState.hasCoarseLocation && this.hasBackgroundLocation == locationAccessState.hasBackgroundLocation && this.canAskForBackgroundLocation == locationAccessState.canAskForBackgroundLocation;
    }

    public final boolean getCanAskForBackgroundLocation() {
        return this.canAskForBackgroundLocation;
    }

    public final boolean getHasBackgroundLocation() {
        return this.hasBackgroundLocation;
    }

    public final boolean getHasCoarseLocation() {
        return this.hasCoarseLocation;
    }

    public final boolean getHasFineLocation() {
        return this.hasFineLocation;
    }

    public final boolean getHasLocationAccess() {
        return this.hasFineLocation || this.hasCoarseLocation;
    }

    public int hashCode() {
        return Boolean.hashCode(this.canAskForBackgroundLocation) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isLocationEnabled) * 31, 31, this.hasFineLocation), 31, this.hasCoarseLocation), 31, this.hasBackgroundLocation);
    }

    public final boolean isLocationEnabled() {
        return this.isLocationEnabled;
    }

    public String toString() {
        boolean z2 = this.isLocationEnabled;
        boolean z3 = this.hasFineLocation;
        boolean z4 = this.hasCoarseLocation;
        boolean z5 = this.hasBackgroundLocation;
        boolean z6 = this.canAskForBackgroundLocation;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("LocationAccessState(isLocationEnabled=", ", hasFineLocation=", ", hasCoarseLocation=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", hasBackgroundLocation=", z5, ", canAskForBackgroundLocation=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
