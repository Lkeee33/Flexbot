package com.amazon.nav.navigation;

import android.location.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedLimitUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002ABB\u0097\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u00108\u001a\u00020\u0015HÆ\u0003Jª\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u0010:J\u0014\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020?HÖ\u0081\u0004J\n\u0010@\u001a\u00020\fHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b'\u0010\u0019R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0019R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006C"}, d2 = {"Lcom/amazon/nav/navigation/SpeedLimitUpdate;", "", "maxSpeedMph", "", "maxSpeedKph", "maxSpeedMps", "segmentTransitClass", "segmentId", "segmentShape", "", "Lcom/amazon/location/model/geofence/LatLng;", "datasetId", "", "location", "Landroid/location/Location;", "localUnits", "Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;", "postedMaxSpeedMph", "postedMaxSpeedKph", "postedMaxSpeedMps", "confidenceLevel", "Lcom/amazon/nav/navigation/SpeedLimitUpdate$LocationConfidenceLevel;", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Landroid/location/Location;Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/amazon/nav/navigation/SpeedLimitUpdate$LocationConfidenceLevel;)V", "getMaxSpeedMph", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMaxSpeedKph", "getMaxSpeedMps", "getSegmentTransitClass", "getSegmentId", "getSegmentShape", "()Ljava/util/List;", "getDatasetId", "()Ljava/lang/String;", "getLocation", "()Landroid/location/Location;", "getLocalUnits", "()Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;", "getPostedMaxSpeedMph", "getPostedMaxSpeedKph", "getPostedMaxSpeedMps", "getConfidenceLevel", "()Lcom/amazon/nav/navigation/SpeedLimitUpdate$LocationConfidenceLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Landroid/location/Location;Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/amazon/nav/navigation/SpeedLimitUpdate$LocationConfidenceLevel;)Lcom/amazon/nav/navigation/SpeedLimitUpdate;", "equals", "", "other", "hashCode", "", "toString", "MeasurementUnit", "LocationConfidenceLevel", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpeedLimitUpdate {
    private final LocationConfidenceLevel confidenceLevel;
    private final String datasetId;
    private final MeasurementUnit localUnits;
    private final Location location;
    private final Long maxSpeedKph;
    private final Long maxSpeedMph;
    private final Long maxSpeedMps;
    private final Long postedMaxSpeedKph;
    private final Long postedMaxSpeedMph;
    private final Long postedMaxSpeedMps;
    private final Long segmentId;
    private final List<LatLng> segmentShape;
    private final Long segmentTransitClass;

    /* JADX INFO: compiled from: SpeedLimitUpdate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/nav/navigation/SpeedLimitUpdate$LocationConfidenceLevel;", "", "<init>", "(Ljava/lang/String;I)V", EarningsConstants.PRIORITY_HIGH, "NONE", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LocationConfidenceLevel {
        HIGH,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LocationConfidenceLevel> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SpeedLimitUpdate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/nav/navigation/SpeedLimitUpdate$MeasurementUnit;", "", "<init>", "(Ljava/lang/String;I)V", "IMPERIAL", "METRIC", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MeasurementUnit {
        IMPERIAL,
        METRIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MeasurementUnit> getEntries() {
            return $ENTRIES;
        }
    }

    public SpeedLimitUpdate(Long l2, Long l3, Long l4, Long l5, Long l6, List<LatLng> list, String str, Location location, MeasurementUnit localUnits, Long l7, Long l8, Long l9, LocationConfidenceLevel confidenceLevel) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(localUnits, "localUnits");
        Intrinsics.checkNotNullParameter(confidenceLevel, "confidenceLevel");
        this.maxSpeedMph = l2;
        this.maxSpeedKph = l3;
        this.maxSpeedMps = l4;
        this.segmentTransitClass = l5;
        this.segmentId = l6;
        this.segmentShape = list;
        this.datasetId = str;
        this.location = location;
        this.localUnits = localUnits;
        this.postedMaxSpeedMph = l7;
        this.postedMaxSpeedKph = l8;
        this.postedMaxSpeedMps = l9;
        this.confidenceLevel = confidenceLevel;
    }

    public /* synthetic */ SpeedLimitUpdate(Long l2, Long l3, Long l4, Long l5, Long l6, List list, String str, Location location, MeasurementUnit measurementUnit, Long l7, Long l8, Long l9, LocationConfidenceLevel locationConfidenceLevel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, l3, l4, l5, (i2 & 16) != 0 ? null : l6, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : str, location, measurementUnit, (i2 & 512) != 0 ? null : l7, (i2 & 1024) != 0 ? null : l8, (i2 & 2048) != 0 ? null : l9, (i2 & 4096) != 0 ? LocationConfidenceLevel.HIGH : locationConfidenceLevel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedLimitUpdate copy$default(SpeedLimitUpdate speedLimitUpdate, Long l2, Long l3, Long l4, Long l5, Long l6, List list, String str, Location location, MeasurementUnit measurementUnit, Long l7, Long l8, Long l9, LocationConfidenceLevel locationConfidenceLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = speedLimitUpdate.maxSpeedMph;
        }
        return speedLimitUpdate.copy(l2, (i2 & 2) != 0 ? speedLimitUpdate.maxSpeedKph : l3, (i2 & 4) != 0 ? speedLimitUpdate.maxSpeedMps : l4, (i2 & 8) != 0 ? speedLimitUpdate.segmentTransitClass : l5, (i2 & 16) != 0 ? speedLimitUpdate.segmentId : l6, (i2 & 32) != 0 ? speedLimitUpdate.segmentShape : list, (i2 & 64) != 0 ? speedLimitUpdate.datasetId : str, (i2 & 128) != 0 ? speedLimitUpdate.location : location, (i2 & 256) != 0 ? speedLimitUpdate.localUnits : measurementUnit, (i2 & 512) != 0 ? speedLimitUpdate.postedMaxSpeedMph : l7, (i2 & 1024) != 0 ? speedLimitUpdate.postedMaxSpeedKph : l8, (i2 & 2048) != 0 ? speedLimitUpdate.postedMaxSpeedMps : l9, (i2 & 4096) != 0 ? speedLimitUpdate.confidenceLevel : locationConfidenceLevel);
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

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LocationConfidenceLevel getConfidenceLevel() {
        return this.confidenceLevel;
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
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MeasurementUnit getLocalUnits() {
        return this.localUnits;
    }

    public final SpeedLimitUpdate copy(Long maxSpeedMph, Long maxSpeedKph, Long maxSpeedMps, Long segmentTransitClass, Long segmentId, List<LatLng> segmentShape, String datasetId, Location location, MeasurementUnit localUnits, Long postedMaxSpeedMph, Long postedMaxSpeedKph, Long postedMaxSpeedMps, LocationConfidenceLevel confidenceLevel) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(localUnits, "localUnits");
        Intrinsics.checkNotNullParameter(confidenceLevel, "confidenceLevel");
        return new SpeedLimitUpdate(maxSpeedMph, maxSpeedKph, maxSpeedMps, segmentTransitClass, segmentId, segmentShape, datasetId, location, localUnits, postedMaxSpeedMph, postedMaxSpeedKph, postedMaxSpeedMps, confidenceLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedLimitUpdate)) {
            return false;
        }
        SpeedLimitUpdate speedLimitUpdate = (SpeedLimitUpdate) other;
        return Intrinsics.areEqual(this.maxSpeedMph, speedLimitUpdate.maxSpeedMph) && Intrinsics.areEqual(this.maxSpeedKph, speedLimitUpdate.maxSpeedKph) && Intrinsics.areEqual(this.maxSpeedMps, speedLimitUpdate.maxSpeedMps) && Intrinsics.areEqual(this.segmentTransitClass, speedLimitUpdate.segmentTransitClass) && Intrinsics.areEqual(this.segmentId, speedLimitUpdate.segmentId) && Intrinsics.areEqual(this.segmentShape, speedLimitUpdate.segmentShape) && Intrinsics.areEqual(this.datasetId, speedLimitUpdate.datasetId) && Intrinsics.areEqual(this.location, speedLimitUpdate.location) && this.localUnits == speedLimitUpdate.localUnits && Intrinsics.areEqual(this.postedMaxSpeedMph, speedLimitUpdate.postedMaxSpeedMph) && Intrinsics.areEqual(this.postedMaxSpeedKph, speedLimitUpdate.postedMaxSpeedKph) && Intrinsics.areEqual(this.postedMaxSpeedMps, speedLimitUpdate.postedMaxSpeedMps) && this.confidenceLevel == speedLimitUpdate.confidenceLevel;
    }

    public final LocationConfidenceLevel getConfidenceLevel() {
        return this.confidenceLevel;
    }

    public final String getDatasetId() {
        return this.datasetId;
    }

    public final MeasurementUnit getLocalUnits() {
        return this.localUnits;
    }

    public final Location getLocation() {
        return this.location;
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
        int iHashCode7 = (this.localUnits.hashCode() + ((this.location.hashCode() + ((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        Long l7 = this.postedMaxSpeedMph;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.postedMaxSpeedKph;
        int iHashCode9 = (iHashCode8 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.postedMaxSpeedMps;
        return this.confidenceLevel.hashCode() + ((iHashCode9 + (l9 != null ? l9.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "SpeedLimitUpdate(maxSpeedMph=" + this.maxSpeedMph + ", maxSpeedKph=" + this.maxSpeedKph + ", maxSpeedMps=" + this.maxSpeedMps + ", segmentTransitClass=" + this.segmentTransitClass + ", segmentId=" + this.segmentId + ", segmentShape=" + this.segmentShape + ", datasetId=" + this.datasetId + ", location=" + this.location + ", localUnits=" + this.localUnits + ", postedMaxSpeedMph=" + this.postedMaxSpeedMph + ", postedMaxSpeedKph=" + this.postedMaxSpeedKph + ", postedMaxSpeedMps=" + this.postedMaxSpeedMps + ", confidenceLevel=" + this.confidenceLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
