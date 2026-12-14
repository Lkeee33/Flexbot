package com.amazon.nav.onroadevents;

import android.location.Location;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.location.model.snapper.RoadNetworkLocation;
import com.amazon.nav.safetycues.SafetyCue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadSafetyStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0002&'B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0000J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "Lcom/amazon/nav/onroadevents/OnRoadEventStatus;", "location", "Landroid/location/Location;", "snappedLocation", "Lcom/amazon/location/model/snapper/RoadNetworkLocation;", "safetyCues", "", "Lcom/amazon/nav/safetycues/SafetyCue;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Landroid/location/Location;Lcom/amazon/location/model/snapper/RoadNetworkLocation;Ljava/util/Set;Ljava/util/Date;)V", "(Landroid/location/Location;Lcom/amazon/location/model/snapper/RoadNetworkLocation;Ljava/util/Set;)V", "getLocation", "()Landroid/location/Location;", "getSnappedLocation", "()Lcom/amazon/location/model/snapper/RoadNetworkLocation;", "getSafetyCues", "()Ljava/util/Set;", "getTimestamp", "()Ljava/util/Date;", "determineChanges", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus$IssueDifference;", "previous", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IssueDifference", "Companion", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OnRoadSafetyStatus extends OnRoadEventStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Location location;
    private final Set<SafetyCue> safetyCues;
    private final RoadNetworkLocation snappedLocation;
    private final Date timestamp;

    /* JADX INFO: compiled from: OnRoadSafetyStatus.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus$Companion;", "", "<init>", "()V", "determinedChangedCues", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus$IssueDifference;", "first", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "second", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IssueDifference determinedChangedCues(OnRoadSafetyStatus first, OnRoadSafetyStatus second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            return new IssueDifference(CollectionsKt___CollectionsKt.subtract(second.getSafetyCues(), first.getSafetyCues()), CollectionsKt___CollectionsKt.subtract(first.getSafetyCues(), second.getSafetyCues()));
        }
    }

    /* JADX INFO: compiled from: OnRoadSafetyStatus.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus$IssueDifference;", "", "detected", "", "Lcom/amazon/nav/safetycues/SafetyCue;", "cleared", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getDetected", "()Ljava/util/Set;", "getCleared", "didChange", "", "getDidChange", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IssueDifference {
        private final Set<SafetyCue> cleared;
        private final Set<SafetyCue> detected;

        public IssueDifference(Set<SafetyCue> detected, Set<SafetyCue> cleared) {
            Intrinsics.checkNotNullParameter(detected, "detected");
            Intrinsics.checkNotNullParameter(cleared, "cleared");
            this.detected = detected;
            this.cleared = cleared;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IssueDifference copy$default(IssueDifference issueDifference, Set set, Set set2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = issueDifference.detected;
            }
            if ((i2 & 2) != 0) {
                set2 = issueDifference.cleared;
            }
            return issueDifference.copy(set, set2);
        }

        public final Set<SafetyCue> component1() {
            return this.detected;
        }

        public final Set<SafetyCue> component2() {
            return this.cleared;
        }

        public final IssueDifference copy(Set<SafetyCue> detected, Set<SafetyCue> cleared) {
            Intrinsics.checkNotNullParameter(detected, "detected");
            Intrinsics.checkNotNullParameter(cleared, "cleared");
            return new IssueDifference(detected, cleared);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IssueDifference)) {
                return false;
            }
            IssueDifference issueDifference = (IssueDifference) other;
            return Intrinsics.areEqual(this.detected, issueDifference.detected) && Intrinsics.areEqual(this.cleared, issueDifference.cleared);
        }

        public final Set<SafetyCue> getCleared() {
            return this.cleared;
        }

        public final Set<SafetyCue> getDetected() {
            return this.detected;
        }

        public final boolean getDidChange() {
            return (this.detected.isEmpty() && this.cleared.isEmpty()) ? false : true;
        }

        public int hashCode() {
            return this.cleared.hashCode() + (this.detected.hashCode() * 31);
        }

        public String toString() {
            return "IssueDifference(detected=" + this.detected + ", cleared=" + this.cleared + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnRoadSafetyStatus(Location location, RoadNetworkLocation snappedLocation, Set<SafetyCue> safetyCues) {
        this(location, snappedLocation, safetyCues, new Date());
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(snappedLocation, "snappedLocation");
        Intrinsics.checkNotNullParameter(safetyCues, "safetyCues");
    }

    public OnRoadSafetyStatus(Location location, RoadNetworkLocation snappedLocation, Set<SafetyCue> safetyCues, Date timestamp) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(snappedLocation, "snappedLocation");
        Intrinsics.checkNotNullParameter(safetyCues, "safetyCues");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.location = location;
        this.snappedLocation = snappedLocation;
        this.safetyCues = safetyCues;
        this.timestamp = timestamp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnRoadSafetyStatus copy$default(OnRoadSafetyStatus onRoadSafetyStatus, Location location, RoadNetworkLocation roadNetworkLocation, Set set, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = onRoadSafetyStatus.location;
        }
        if ((i2 & 2) != 0) {
            roadNetworkLocation = onRoadSafetyStatus.snappedLocation;
        }
        if ((i2 & 4) != 0) {
            set = onRoadSafetyStatus.safetyCues;
        }
        if ((i2 & 8) != 0) {
            date = onRoadSafetyStatus.timestamp;
        }
        return onRoadSafetyStatus.copy(location, roadNetworkLocation, set, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoadNetworkLocation getSnappedLocation() {
        return this.snappedLocation;
    }

    public final Set<SafetyCue> component3() {
        return this.safetyCues;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final OnRoadSafetyStatus copy(Location location, RoadNetworkLocation snappedLocation, Set<SafetyCue> safetyCues, Date timestamp) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(snappedLocation, "snappedLocation");
        Intrinsics.checkNotNullParameter(safetyCues, "safetyCues");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new OnRoadSafetyStatus(location, snappedLocation, safetyCues, timestamp);
    }

    public final IssueDifference determineChanges(OnRoadSafetyStatus previous) {
        IssueDifference issueDifferenceDeterminedChangedCues;
        return (previous == null || (issueDifferenceDeterminedChangedCues = INSTANCE.determinedChangedCues(previous, this)) == null) ? new IssueDifference(this.safetyCues, SetsKt__SetsKt.emptySet()) : issueDifferenceDeterminedChangedCues;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnRoadSafetyStatus)) {
            return false;
        }
        OnRoadSafetyStatus onRoadSafetyStatus = (OnRoadSafetyStatus) other;
        return Intrinsics.areEqual(this.location, onRoadSafetyStatus.location) && Intrinsics.areEqual(this.snappedLocation, onRoadSafetyStatus.snappedLocation) && Intrinsics.areEqual(this.safetyCues, onRoadSafetyStatus.safetyCues) && Intrinsics.areEqual(this.timestamp, onRoadSafetyStatus.timestamp);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final Set<SafetyCue> getSafetyCues() {
        return this.safetyCues;
    }

    public final RoadNetworkLocation getSnappedLocation() {
        return this.snappedLocation;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.safetyCues, (this.snappedLocation.hashCode() + (this.location.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        return "OnRoadSafetyStatus(location=" + this.location + ", snappedLocation=" + this.snappedLocation + ", safetyCues=" + this.safetyCues + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
