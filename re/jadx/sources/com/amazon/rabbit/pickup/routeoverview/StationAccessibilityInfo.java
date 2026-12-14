package com.amazon.rabbit.pickup.routeoverview;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteOverviewContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/StationAccessibilityInfo;", "", "levelsTravelRequired", "", "elevatorAvailable", "", "rampAvailable", "<init>", "(IZZ)V", "getLevelsTravelRequired", "()I", "getElevatorAvailable", "()Z", "getRampAvailable", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationAccessibilityInfo {
    private final boolean elevatorAvailable;
    private final int levelsTravelRequired;
    private final boolean rampAvailable;

    public StationAccessibilityInfo() {
        this(0, false, false, 7, null);
    }

    public StationAccessibilityInfo(int i2, boolean z2, boolean z3) {
        this.levelsTravelRequired = i2;
        this.elevatorAvailable = z2;
        this.rampAvailable = z3;
    }

    public /* synthetic */ StationAccessibilityInfo(int i2, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z3);
    }

    public static /* synthetic */ StationAccessibilityInfo copy$default(StationAccessibilityInfo stationAccessibilityInfo, int i2, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = stationAccessibilityInfo.levelsTravelRequired;
        }
        if ((i3 & 2) != 0) {
            z2 = stationAccessibilityInfo.elevatorAvailable;
        }
        if ((i3 & 4) != 0) {
            z3 = stationAccessibilityInfo.rampAvailable;
        }
        return stationAccessibilityInfo.copy(i2, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLevelsTravelRequired() {
        return this.levelsTravelRequired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getElevatorAvailable() {
        return this.elevatorAvailable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRampAvailable() {
        return this.rampAvailable;
    }

    public final StationAccessibilityInfo copy(int levelsTravelRequired, boolean elevatorAvailable, boolean rampAvailable) {
        return new StationAccessibilityInfo(levelsTravelRequired, elevatorAvailable, rampAvailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationAccessibilityInfo)) {
            return false;
        }
        StationAccessibilityInfo stationAccessibilityInfo = (StationAccessibilityInfo) other;
        return this.levelsTravelRequired == stationAccessibilityInfo.levelsTravelRequired && this.elevatorAvailable == stationAccessibilityInfo.elevatorAvailable && this.rampAvailable == stationAccessibilityInfo.rampAvailable;
    }

    public final boolean getElevatorAvailable() {
        return this.elevatorAvailable;
    }

    public final int getLevelsTravelRequired() {
        return this.levelsTravelRequired;
    }

    public final boolean getRampAvailable() {
        return this.rampAvailable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.rampAvailable) + J$$ExternalSyntheticOutline0.m(Integer.hashCode(this.levelsTravelRequired) * 31, 31, this.elevatorAvailable);
    }

    public String toString() {
        int i2 = this.levelsTravelRequired;
        boolean z2 = this.elevatorAvailable;
        boolean z3 = this.rampAvailable;
        StringBuilder sb = new StringBuilder("StationAccessibilityInfo(levelsTravelRequired=");
        sb.append(i2);
        sb.append(", elevatorAvailable=");
        sb.append(z2);
        sb.append(", rampAvailable=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
