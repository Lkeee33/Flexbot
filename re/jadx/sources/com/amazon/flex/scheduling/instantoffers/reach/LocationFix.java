package com.amazon.flex.scheduling.instantoffers.reach;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapPoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: compiled from: LocationProviding.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0010J0\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationFix;", "", "point", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "accuracyMeters", "", "takenAt", "Lkotlin/time/Duration;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;Ljava/lang/Float;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPoint", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "getAccuracyMeters", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTakenAt-UwyO8pc", "()J", "J", "isAccurate", "", "configuration", "Lcom/amazon/flex/scheduling/instantoffers/reach/ReachConfiguration;", "isUsable", "now", "isUsable-VtjQ1oo", "(JLcom/amazon/flex/scheduling/instantoffers/reach/ReachConfiguration;)Z", "component1", "component2", "component3", "component3-UwyO8pc", "copy", "copy-SxA4cEA", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;Ljava/lang/Float;J)Lcom/amazon/flex/scheduling/instantoffers/reach/LocationFix;", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationFix {
    public static final int $stable = 8;
    private final Float accuracyMeters;
    private final SchedulingMapPoint point;
    private final long takenAt;

    private LocationFix(SchedulingMapPoint point, Float f2, long j2) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.point = point;
        this.accuracyMeters = f2;
        this.takenAt = j2;
    }

    public /* synthetic */ LocationFix(SchedulingMapPoint schedulingMapPoint, Float f2, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(schedulingMapPoint, f2, j2);
    }

    /* JADX INFO: renamed from: copy-SxA4cEA$default, reason: not valid java name */
    public static /* synthetic */ LocationFix m11816copySxA4cEA$default(LocationFix locationFix, SchedulingMapPoint schedulingMapPoint, Float f2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            schedulingMapPoint = locationFix.point;
        }
        if ((i2 & 2) != 0) {
            f2 = locationFix.accuracyMeters;
        }
        if ((i2 & 4) != 0) {
            j2 = locationFix.takenAt;
        }
        return locationFix.m11818copySxA4cEA(schedulingMapPoint, f2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SchedulingMapPoint getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getAccuracyMeters() {
        return this.accuracyMeters;
    }

    /* JADX INFO: renamed from: component3-UwyO8pc, reason: not valid java name and from getter */
    public final long getTakenAt() {
        return this.takenAt;
    }

    /* JADX INFO: renamed from: copy-SxA4cEA, reason: not valid java name */
    public final LocationFix m11818copySxA4cEA(SchedulingMapPoint point, Float accuracyMeters, long takenAt) {
        Intrinsics.checkNotNullParameter(point, "point");
        return new LocationFix(point, accuracyMeters, takenAt, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationFix)) {
            return false;
        }
        LocationFix locationFix = (LocationFix) other;
        return Intrinsics.areEqual(this.point, locationFix.point) && Intrinsics.areEqual((Object) this.accuracyMeters, (Object) locationFix.accuracyMeters) && Duration.m22782equalsimpl0(this.takenAt, locationFix.takenAt);
    }

    public final Float getAccuracyMeters() {
        return this.accuracyMeters;
    }

    public final SchedulingMapPoint getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: getTakenAt-UwyO8pc, reason: not valid java name */
    public final long m11819getTakenAtUwyO8pc() {
        return this.takenAt;
    }

    public int hashCode() {
        int iHashCode = this.point.hashCode() * 31;
        Float f2 = this.accuracyMeters;
        return Duration.m22798hashCodeimpl(this.takenAt) + ((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31);
    }

    public final boolean isAccurate(ReachConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Float f2 = this.accuracyMeters;
        return f2 != null && f2.floatValue() >= 0.0f && this.accuracyMeters.floatValue() <= configuration.getMaximumHorizontalAccuracyMeters();
    }

    /* JADX INFO: renamed from: isUsable-VtjQ1oo, reason: not valid java name */
    public final boolean m11820isUsableVtjQ1oo(long now, ReachConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return Duration.m22776compareToLRDsOJo(Duration.m22805minusLRDsOJo(now, this.takenAt), configuration.m11837getMaximumFixAgeUwyO8pc()) <= 0 && isAccurate(configuration);
    }

    public String toString() {
        SchedulingMapPoint schedulingMapPoint = this.point;
        Float f2 = this.accuracyMeters;
        String strM22817toStringimpl = Duration.m22817toStringimpl(this.takenAt);
        StringBuilder sb = new StringBuilder("LocationFix(point=");
        sb.append(schedulingMapPoint);
        sb.append(", accuracyMeters=");
        sb.append(f2);
        sb.append(", takenAt=");
        return G$$ExternalSyntheticOutline0.m(sb, strM22817toStringimpl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
