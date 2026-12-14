package com.amazon.rabbit.android.delivery.getfeatureflags;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J'\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/delivery/getfeatureflags/PODInstacheckFeatureFlags;", "", "isSWAAttendedPodEnabled", "", "isSWAHouseholdMemberPodEnabled", "isSWAAttendedPodExcludingNeighborEnabled", "<init>", "(ZZZ)V", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PODInstacheckFeatureFlags {
    private final boolean isSWAAttendedPodEnabled;
    private final boolean isSWAAttendedPodExcludingNeighborEnabled;
    private final boolean isSWAHouseholdMemberPodEnabled;

    public PODInstacheckFeatureFlags(boolean z2, boolean z3, boolean z4) {
        this.isSWAAttendedPodEnabled = z2;
        this.isSWAHouseholdMemberPodEnabled = z3;
        this.isSWAAttendedPodExcludingNeighborEnabled = z4;
    }

    public static /* synthetic */ PODInstacheckFeatureFlags copy$default(PODInstacheckFeatureFlags pODInstacheckFeatureFlags, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = pODInstacheckFeatureFlags.isSWAAttendedPodEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = pODInstacheckFeatureFlags.isSWAHouseholdMemberPodEnabled;
        }
        if ((i2 & 4) != 0) {
            z4 = pODInstacheckFeatureFlags.isSWAAttendedPodExcludingNeighborEnabled;
        }
        return pODInstacheckFeatureFlags.copy(z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSWAAttendedPodEnabled() {
        return this.isSWAAttendedPodEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSWAHouseholdMemberPodEnabled() {
        return this.isSWAHouseholdMemberPodEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSWAAttendedPodExcludingNeighborEnabled() {
        return this.isSWAAttendedPodExcludingNeighborEnabled;
    }

    public final PODInstacheckFeatureFlags copy(boolean isSWAAttendedPodEnabled, boolean isSWAHouseholdMemberPodEnabled, boolean isSWAAttendedPodExcludingNeighborEnabled) {
        return new PODInstacheckFeatureFlags(isSWAAttendedPodEnabled, isSWAHouseholdMemberPodEnabled, isSWAAttendedPodExcludingNeighborEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PODInstacheckFeatureFlags)) {
            return false;
        }
        PODInstacheckFeatureFlags pODInstacheckFeatureFlags = (PODInstacheckFeatureFlags) other;
        return this.isSWAAttendedPodEnabled == pODInstacheckFeatureFlags.isSWAAttendedPodEnabled && this.isSWAHouseholdMemberPodEnabled == pODInstacheckFeatureFlags.isSWAHouseholdMemberPodEnabled && this.isSWAAttendedPodExcludingNeighborEnabled == pODInstacheckFeatureFlags.isSWAAttendedPodExcludingNeighborEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSWAAttendedPodExcludingNeighborEnabled) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isSWAAttendedPodEnabled) * 31, 31, this.isSWAHouseholdMemberPodEnabled);
    }

    public final boolean isSWAAttendedPodEnabled() {
        return this.isSWAAttendedPodEnabled;
    }

    public final boolean isSWAAttendedPodExcludingNeighborEnabled() {
        return this.isSWAAttendedPodExcludingNeighborEnabled;
    }

    public final boolean isSWAHouseholdMemberPodEnabled() {
        return this.isSWAHouseholdMemberPodEnabled;
    }

    public String toString() {
        boolean z2 = this.isSWAAttendedPodEnabled;
        boolean z3 = this.isSWAHouseholdMemberPodEnabled;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("PODInstacheckFeatureFlags(isSWAAttendedPodEnabled=", ", isSWAHouseholdMemberPodEnabled=", ", isSWAAttendedPodExcludingNeighborEnabled=", z2, z3), this.isSWAAttendedPodExcludingNeighborEnabled, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
