package com.amazon.geo.routingv2.eventinterface.events;

import android.location.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.nav.navigation.SpeedLimitUpdate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedLimit.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J¢\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\fHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001b\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b%\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b&\u0010\u0017R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b'\u0010\u0017¨\u0006<"}, d2 = {"Lcom/amazon/geo/routingv2/eventinterface/events/SpeedLimit;", "", "maxSpeedMph", "", "maxSpeedKph", "maxSpeedMps", "segmentTransitClass", "segmentId", "segmentShape", "", "Lcom/amazon/location/model/geofence/LatLng;", "datasetId", "", "androidLocation", "Landroid/location/Location;", "localUnit", "Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;", "postedMaxSpeedMph", "postedMaxSpeedKph", "postedMaxSpeedMps", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Landroid/location/Location;Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getMaxSpeedMph", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMaxSpeedKph", "getMaxSpeedMps", "getSegmentTransitClass", "getSegmentId", "getSegmentShape", "()Ljava/util/List;", "getDatasetId", "()Ljava/lang/String;", "getAndroidLocation", "()Landroid/location/Location;", "getLocalUnit", "()Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;", "getPostedMaxSpeedMph", "getPostedMaxSpeedKph", "getPostedMaxSpeedMps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Landroid/location/Location;Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/amazon/geo/routingv2/eventinterface/events/SpeedLimit;", "equals", "", "other", "hashCode", "", "toString", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpeedLimit {
    private final Location androidLocation;
    private final String datasetId;
    private final SpeedLimitUpdate.MeasurementUnit localUnit;
    private final Long maxSpeedKph;
    private final Long maxSpeedMph;
    private final Long maxSpeedMps;
    private final Long postedMaxSpeedKph;
    private final Long postedMaxSpeedMph;
    private final Long postedMaxSpeedMps;
    private final Long segmentId;
    private final List<LatLng> segmentShape;
    private final Long segmentTransitClass;

    public SpeedLimit(Long l2, Long l3, Long l4, Long l5, Long l6, List<LatLng> list, String str, Location location, SpeedLimitUpdate.MeasurementUnit localUnit, Long l7, Long l8, Long l9) {
        Intrinsics.checkNotNullParameter(localUnit, "localUnit");
        this.maxSpeedMph = l2;
        this.maxSpeedKph = l3;
        this.maxSpeedMps = l4;
        this.segmentTransitClass = l5;
        this.segmentId = l6;
        this.segmentShape = list;
        this.datasetId = str;
        this.androidLocation = location;
        this.localUnit = localUnit;
        this.postedMaxSpeedMph = l7;
        this.postedMaxSpeedKph = l8;
        this.postedMaxSpeedMps = l9;
    }

    public /* synthetic */ SpeedLimit(Long l2, Long l3, Long l4, Long l5, Long l6, List list, String str, Location location, SpeedLimitUpdate.MeasurementUnit measurementUnit, Long l7, Long l8, Long l9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, l3, l4, l5, (i2 & 16) != 0 ? null : l6, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? null : location, measurementUnit, (i2 & 512) != 0 ? null : l7, (i2 & 1024) != 0 ? null : l8, (i2 & 2048) != 0 ? null : l9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedLimit copy$default(SpeedLimit speedLimit, Long l2, Long l3, Long l4, Long l5, Long l6, List list, String str, Location location, SpeedLimitUpdate.MeasurementUnit measurementUnit, Long l7, Long l8, Long l9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = speedLimit.maxSpeedMph;
        }
        if ((i2 & 2) != 0) {
            l3 = speedLimit.maxSpeedKph;
        }
        if ((i2 & 4) != 0) {
            l4 = speedLimit.maxSpeedMps;
        }
        if ((i2 & 8) != 0) {
            l5 = speedLimit.segmentTransitClass;
        }
        if ((i2 & 16) != 0) {
            l6 = speedLimit.segmentId;
        }
        if ((i2 & 32) != 0) {
            list = speedLimit.segmentShape;
        }
        if ((i2 & 64) != 0) {
            str = speedLimit.datasetId;
        }
        if ((i2 & 128) != 0) {
            location = speedLimit.androidLocation;
        }
        if ((i2 & 256) != 0) {
            measurementUnit = speedLimit.localUnit;
        }
        if ((i2 & 512) != 0) {
            l7 = speedLimit.postedMaxSpeedMph;
        }
        if ((i2 & 1024) != 0) {
            l8 = speedLimit.postedMaxSpeedKph;
        }
        if ((i2 & 2048) != 0) {
            l9 = speedLimit.postedMaxSpeedMps;
        }
        Long l10 = l8;
        Long l11 = l9;
        SpeedLimitUpdate.MeasurementUnit measurementUnit2 = measurementUnit;
        Long l12 = l7;
        String str2 = str;
        Location location2 = location;
        Long l13 = l6;
        List list2 = list;
        return speedLimit.copy(l2, l3, l4, l5, l13, list2, str2, location2, measurementUnit2, l12, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMaxSpeedMph() {
        return this.maxSpeedMph;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getPostedMaxSpeedMph() {
        return this.postedMaxSpeedMph;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getPostedMaxSpeedKph() {
        return this.postedMaxSpeedKph;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getPostedMaxSpeedMps() {
        return this.postedMaxSpeedMps;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getMaxSpeedKph() {
        return this.maxSpeedKph;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getSegmentTransitClass() {
        return this.segmentTransitClass;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getSegmentId() {
        return this.segmentId;
    }

    public final List<LatLng> component6() {
        return this.segmentShape;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDatasetId() {
        return this.datasetId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Location getAndroidLocation() {
        return this.androidLocation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SpeedLimitUpdate.MeasurementUnit getLocalUnit() {
        return this.localUnit;
    }

    public final SpeedLimit copy(Long maxSpeedMph, Long maxSpeedKph, Long maxSpeedMps, Long segmentTransitClass, Long segmentId, List<LatLng> segmentShape, String datasetId, Location androidLocation, SpeedLimitUpdate.MeasurementUnit localUnit, Long postedMaxSpeedMph, Long postedMaxSpeedKph, Long postedMaxSpeedMps) {
        Intrinsics.checkNotNullParameter(localUnit, "localUnit");
        return new SpeedLimit(maxSpeedMph, maxSpeedKph, maxSpeedMps, segmentTransitClass, segmentId, segmentShape, datasetId, androidLocation, localUnit, postedMaxSpeedMph, postedMaxSpeedKph, postedMaxSpeedMps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedLimit)) {
            return false;
        }
        SpeedLimit speedLimit = (SpeedLimit) other;
        return Intrinsics.areEqual(this.maxSpeedMph, speedLimit.maxSpeedMph) && Intrinsics.areEqual(this.maxSpeedKph, speedLimit.maxSpeedKph) && Intrinsics.areEqual(this.maxSpeedMps, speedLimit.maxSpeedMps) && Intrinsics.areEqual(this.segmentTransitClass, speedLimit.segmentTransitClass) && Intrinsics.areEqual(this.segmentId, speedLimit.segmentId) && Intrinsics.areEqual(this.segmentShape, speedLimit.segmentShape) && Intrinsics.areEqual(this.datasetId, speedLimit.datasetId) && Intrinsics.areEqual(this.androidLocation, speedLimit.androidLocation) && this.localUnit == speedLimit.localUnit && Intrinsics.areEqual(this.postedMaxSpeedMph, speedLimit.postedMaxSpeedMph) && Intrinsics.areEqual(this.postedMaxSpeedKph, speedLimit.postedMaxSpeedKph) && Intrinsics.areEqual(this.postedMaxSpeedMps, speedLimit.postedMaxSpeedMps);
    }

    public final Location getAndroidLocation() {
        return this.androidLocation;
    }

    public final String getDatasetId() {
        return this.datasetId;
    }

    public final SpeedLimitUpdate.MeasurementUnit getLocalUnit() {
        return this.localUnit;
    }

    public final Long getMaxSpeedKph() {
        return this.maxSpeedKph;
    }

    public final Long getMaxSpeedMph() {
        return this.maxSpeedMph;
    }

    public final Long getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    public final Long getPostedMaxSpeedKph() {
        return this.postedMaxSpeedKph;
    }

    public final Long getPostedMaxSpeedMph() {
        return this.postedMaxSpeedMph;
    }

    public final Long getPostedMaxSpeedMps() {
        return this.postedMaxSpeedMps;
    }

    public final Long getSegmentId() {
        return this.segmentId;
    }

    public final List<LatLng> getSegmentShape() {
        return this.segmentShape;
    }

    public final Long getSegmentTransitClass() {
        return this.segmentTransitClass;
    }

    public int hashCode() {
        Long l2 = this.maxSpeedMph;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.maxSpeedKph;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.maxSpeedMps;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.segmentTransitClass;
        int iHashCode4 = (iHashCode3 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.segmentId;
        int iHashCode5 = (iHashCode4 + (l6 == null ? 0 : l6.hashCode())) * 31;
        List<LatLng> list = this.segmentShape;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.datasetId;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Location location = this.androidLocation;
        int iHashCode8 = (this.localUnit.hashCode() + ((iHashCode7 + (location == null ? 0 : location.hashCode())) * 31)) * 31;
        Long l7 = this.postedMaxSpeedMph;
        int iHashCode9 = (iHashCode8 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.postedMaxSpeedKph;
        int iHashCode10 = (iHashCode9 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.postedMaxSpeedMps;
        return iHashCode10 + (l9 != null ? l9.hashCode() : 0);
    }

    public String toString() {
        return "SpeedLimit(maxSpeedMph=" + this.maxSpeedMph + ", maxSpeedKph=" + this.maxSpeedKph + ", maxSpeedMps=" + this.maxSpeedMps + ", segmentTransitClass=" + this.segmentTransitClass + ", segmentId=" + this.segmentId + ", segmentShape=" + this.segmentShape + ", datasetId=" + this.datasetId + ", androidLocation=" + this.androidLocation + ", localUnit=" + this.localUnit + ", postedMaxSpeedMph=" + this.postedMaxSpeedMph + ", postedMaxSpeedKph=" + this.postedMaxSpeedKph + ", postedMaxSpeedMps=" + this.postedMaxSpeedMps + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
