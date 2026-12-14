package com.amazon.nav.navigation;

import android.location.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PositionUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nav/navigation/PositionUpdate;", "", "location", "Landroid/location/Location;", "snapType", "Lcom/amazon/nav/navigation/SnapType;", "<init>", "(Landroid/location/Location;Lcom/amazon/nav/navigation/SnapType;)V", "getLocation", "()Landroid/location/Location;", "getSnapType", "()Lcom/amazon/nav/navigation/SnapType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PositionUpdate {
    private final Location location;
    private final SnapType snapType;

    public PositionUpdate(Location location, SnapType snapType) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(snapType, "snapType");
        this.location = location;
        this.snapType = snapType;
    }

    public static /* synthetic */ PositionUpdate copy$default(PositionUpdate positionUpdate, Location location, SnapType snapType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = positionUpdate.location;
        }
        if ((i2 & 2) != 0) {
            snapType = positionUpdate.snapType;
        }
        return positionUpdate.copy(location, snapType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SnapType getSnapType() {
        return this.snapType;
    }

    public final PositionUpdate copy(Location location, SnapType snapType) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(snapType, "snapType");
        return new PositionUpdate(location, snapType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PositionUpdate)) {
            return false;
        }
        PositionUpdate positionUpdate = (PositionUpdate) other;
        return Intrinsics.areEqual(this.location, positionUpdate.location) && this.snapType == positionUpdate.snapType;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final SnapType getSnapType() {
        return this.snapType;
    }

    public int hashCode() {
        return this.snapType.hashCode() + (this.location.hashCode() * 31);
    }

    public String toString() {
        return "PositionUpdate(location=" + this.location + ", snapType=" + this.snapType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
