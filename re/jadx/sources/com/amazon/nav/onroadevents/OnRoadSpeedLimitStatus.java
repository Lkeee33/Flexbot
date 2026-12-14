package com.amazon.nav.onroadevents;

import a.J$$ExternalSyntheticOutline0;
import android.location.Location;
import com.amazon.location.model.snapper.RoadNetworkLocation;
import com.amazon.nav.navigation.SpeedLimitUpdate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadSpeedLimitStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadSpeedLimitStatus;", "Lcom/amazon/nav/onroadevents/OnRoadEventStatus;", "location", "Landroid/location/Location;", "snappedLocation", "Lcom/amazon/location/model/snapper/RoadNetworkLocation;", "isNavigating", "", "source", "Lcom/amazon/nav/onroadevents/SpeedLimitDataSource;", "update", "Lcom/amazon/nav/navigation/SpeedLimitUpdate;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Landroid/location/Location;Lcom/amazon/location/model/snapper/RoadNetworkLocation;ZLcom/amazon/nav/onroadevents/SpeedLimitDataSource;Lcom/amazon/nav/navigation/SpeedLimitUpdate;Ljava/util/Date;)V", "getLocation", "()Landroid/location/Location;", "getSnappedLocation", "()Lcom/amazon/location/model/snapper/RoadNetworkLocation;", "()Z", "getSource", "()Lcom/amazon/nav/onroadevents/SpeedLimitDataSource;", "getUpdate", "()Lcom/amazon/nav/navigation/SpeedLimitUpdate;", "getTimestamp", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OnRoadSpeedLimitStatus extends OnRoadEventStatus {
    private final boolean isNavigating;
    private final Location location;
    private final RoadNetworkLocation snappedLocation;
    private final SpeedLimitDataSource source;
    private final Date timestamp;
    private final SpeedLimitUpdate update;

    public OnRoadSpeedLimitStatus(Location location, RoadNetworkLocation roadNetworkLocation, boolean z2, SpeedLimitDataSource source, SpeedLimitUpdate update, Date timestamp) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.location = location;
        this.snappedLocation = roadNetworkLocation;
        this.isNavigating = z2;
        this.source = source;
        this.update = update;
        this.timestamp = timestamp;
    }

    public static /* synthetic */ OnRoadSpeedLimitStatus copy$default(OnRoadSpeedLimitStatus onRoadSpeedLimitStatus, Location location, RoadNetworkLocation roadNetworkLocation, boolean z2, SpeedLimitDataSource speedLimitDataSource, SpeedLimitUpdate speedLimitUpdate, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = onRoadSpeedLimitStatus.location;
        }
        if ((i2 & 2) != 0) {
            roadNetworkLocation = onRoadSpeedLimitStatus.snappedLocation;
        }
        if ((i2 & 4) != 0) {
            z2 = onRoadSpeedLimitStatus.isNavigating;
        }
        if ((i2 & 8) != 0) {
            speedLimitDataSource = onRoadSpeedLimitStatus.source;
        }
        if ((i2 & 16) != 0) {
            speedLimitUpdate = onRoadSpeedLimitStatus.update;
        }
        if ((i2 & 32) != 0) {
            date = onRoadSpeedLimitStatus.timestamp;
        }
        SpeedLimitUpdate speedLimitUpdate2 = speedLimitUpdate;
        Date date2 = date;
        return onRoadSpeedLimitStatus.copy(location, roadNetworkLocation, z2, speedLimitDataSource, speedLimitUpdate2, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoadNetworkLocation getSnappedLocation() {
        return this.snappedLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SpeedLimitDataSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SpeedLimitUpdate getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final OnRoadSpeedLimitStatus copy(Location location, RoadNetworkLocation snappedLocation, boolean isNavigating, SpeedLimitDataSource source, SpeedLimitUpdate update, Date timestamp) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new OnRoadSpeedLimitStatus(location, snappedLocation, isNavigating, source, update, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnRoadSpeedLimitStatus)) {
            return false;
        }
        OnRoadSpeedLimitStatus onRoadSpeedLimitStatus = (OnRoadSpeedLimitStatus) other;
        return Intrinsics.areEqual(this.location, onRoadSpeedLimitStatus.location) && Intrinsics.areEqual(this.snappedLocation, onRoadSpeedLimitStatus.snappedLocation) && this.isNavigating == onRoadSpeedLimitStatus.isNavigating && this.source == onRoadSpeedLimitStatus.source && Intrinsics.areEqual(this.update, onRoadSpeedLimitStatus.update) && Intrinsics.areEqual(this.timestamp, onRoadSpeedLimitStatus.timestamp);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final RoadNetworkLocation getSnappedLocation() {
        return this.snappedLocation;
    }

    public final SpeedLimitDataSource getSource() {
        return this.source;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final SpeedLimitUpdate getUpdate() {
        return this.update;
    }

    public int hashCode() {
        int iHashCode = this.location.hashCode() * 31;
        RoadNetworkLocation roadNetworkLocation = this.snappedLocation;
        return this.timestamp.hashCode() + ((this.update.hashCode() + ((this.source.hashCode() + J$$ExternalSyntheticOutline0.m((iHashCode + (roadNetworkLocation == null ? 0 : roadNetworkLocation.hashCode())) * 31, 31, this.isNavigating)) * 31)) * 31);
    }

    public final boolean isNavigating() {
        return this.isNavigating;
    }

    public String toString() {
        return "OnRoadSpeedLimitStatus(location=" + this.location + ", snappedLocation=" + this.snappedLocation + ", isNavigating=" + this.isNavigating + ", source=" + this.source + ", update=" + this.update + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
