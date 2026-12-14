package com.amazon.flex.scheduling.data.instantoffers.model;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealTimeAvailabilityStatus.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\fJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/model/RealTimeAvailabilityStatus;", "", "isAvailable", "", "isEnabled", "isMapOverlayEnabled", "availableUntilTime", "", "<init>", "(ZZZLjava/lang/Long;)V", "()Z", "getAvailableUntilTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(ZZZLjava/lang/Long;)Lcom/amazon/flex/scheduling/data/instantoffers/model/RealTimeAvailabilityStatus;", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RealTimeAvailabilityStatus {
    public static final int $stable = 0;
    private final Long availableUntilTime;
    private final boolean isAvailable;
    private final boolean isEnabled;
    private final boolean isMapOverlayEnabled;

    public RealTimeAvailabilityStatus(boolean z2, boolean z3, boolean z4, Long l2) {
        this.isAvailable = z2;
        this.isEnabled = z3;
        this.isMapOverlayEnabled = z4;
        this.availableUntilTime = l2;
    }

    public /* synthetic */ RealTimeAvailabilityStatus(boolean z2, boolean z3, boolean z4, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, z3, z4, (i2 & 8) != 0 ? null : l2);
    }

    public static /* synthetic */ RealTimeAvailabilityStatus copy$default(RealTimeAvailabilityStatus realTimeAvailabilityStatus, boolean z2, boolean z3, boolean z4, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = realTimeAvailabilityStatus.isAvailable;
        }
        if ((i2 & 2) != 0) {
            z3 = realTimeAvailabilityStatus.isEnabled;
        }
        if ((i2 & 4) != 0) {
            z4 = realTimeAvailabilityStatus.isMapOverlayEnabled;
        }
        if ((i2 & 8) != 0) {
            l2 = realTimeAvailabilityStatus.availableUntilTime;
        }
        return realTimeAvailabilityStatus.copy(z2, z3, z4, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMapOverlayEnabled() {
        return this.isMapOverlayEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAvailableUntilTime() {
        return this.availableUntilTime;
    }

    public final RealTimeAvailabilityStatus copy(boolean isAvailable, boolean isEnabled, boolean isMapOverlayEnabled, Long availableUntilTime) {
        return new RealTimeAvailabilityStatus(isAvailable, isEnabled, isMapOverlayEnabled, availableUntilTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealTimeAvailabilityStatus)) {
            return false;
        }
        RealTimeAvailabilityStatus realTimeAvailabilityStatus = (RealTimeAvailabilityStatus) other;
        return this.isAvailable == realTimeAvailabilityStatus.isAvailable && this.isEnabled == realTimeAvailabilityStatus.isEnabled && this.isMapOverlayEnabled == realTimeAvailabilityStatus.isMapOverlayEnabled && Intrinsics.areEqual(this.availableUntilTime, realTimeAvailabilityStatus.availableUntilTime);
    }

    public final Long getAvailableUntilTime() {
        return this.availableUntilTime;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAvailable) * 31, 31, this.isEnabled), 31, this.isMapOverlayEnabled);
        Long l2 = this.availableUntilTime;
        return iM + (l2 == null ? 0 : l2.hashCode());
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isMapOverlayEnabled() {
        return this.isMapOverlayEnabled;
    }

    public String toString() {
        boolean z2 = this.isAvailable;
        boolean z3 = this.isEnabled;
        boolean z4 = this.isMapOverlayEnabled;
        Long l2 = this.availableUntilTime;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("RealTimeAvailabilityStatus(isAvailable=", ", isEnabled=", ", isMapOverlayEnabled=", z2, z3);
        sbM.append(z4);
        sbM.append(", availableUntilTime=");
        sbM.append(l2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
