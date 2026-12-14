package com.amazon.driversafety.telematics.event;

import android.location.Location;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.ExtensionsKt;
import com.amazon.driversafety.telematics.positioning.Position;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\r\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\t\u0012\u001a\b\u0002\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0 0\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0006\u0010L\u001a\u00020\u0005J\u0006\u0010M\u001a\u00020\tJ\n\u0010N\u001a\u00020\u0005H\u0096\u0080\u0004J\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010/R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010*\"\u0004\b1\u00102R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u0015\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010C\u001a\u0004\bD\u0010BR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010C\u001a\u0004\bE\u0010BR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010\u001e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bH\u0010,R#\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0 0\r¢\u0006\b\n\u0000\u001a\u0004\bI\u00104R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Lcom/amazon/driversafety/telematics/event/Event;", "", "type", "Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "subtype", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", TelemetryAlertPayloadKey.MAGNITUDE, "", "filterApplied", "endTimestamp", "speeds", "", "speed", "maxSpeed", "speedLimit", ViewProps.POSITION, "Lcom/amazon/driversafety/telematics/positioning/Position;", "speedLimitUpdatedMsec", "", "transitClasses", "", "segmentIds", "datasetIds", "minGPSAccuracy", "maxGPSAccuracy", "meanGPSAccuracy", "mapsLocationAtSpeedLimitRefresh", "Landroid/location/Location;", "postedSpeedLimit", "segmentShape", "Lkotlin/Pair;", "severity", "Lcom/amazon/driversafety/telematics/event/EventSeverity;", "<init>", "(Lcom/amazon/driversafety/telematics/event/SafetyEventType;Ljava/lang/String;Ljava/util/Date;DLjava/lang/String;Ljava/util/Date;Ljava/util/List;DDDLcom/amazon/driversafety/telematics/positioning/Position;Ljava/lang/Long;Ljava/util/Set;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Landroid/location/Location;DLjava/util/List;Lcom/amazon/driversafety/telematics/event/EventSeverity;)V", "getType", "()Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "getSubtype", "()Ljava/lang/String;", "getTimestamp", "()Ljava/util/Date;", "getMagnitude", "()D", "getFilterApplied", "setFilterApplied", "(Ljava/lang/String;)V", "getEndTimestamp", "setEndTimestamp", "(Ljava/util/Date;)V", "getSpeeds", "()Ljava/util/List;", "getSpeed", "getMaxSpeed", "getSpeedLimit", "getPosition", "()Lcom/amazon/driversafety/telematics/positioning/Position;", "getSpeedLimitUpdatedMsec", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTransitClasses", "()Ljava/util/Set;", "getSegmentIds", "getDatasetIds", "getMinGPSAccuracy", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaxGPSAccuracy", "getMeanGPSAccuracy", "getMapsLocationAtSpeedLimitRefresh", "()Landroid/location/Location;", "getPostedSpeedLimit", "getSegmentShape", "getSeverity", "()Lcom/amazon/driversafety/telematics/event/EventSeverity;", "formattedDate", "duration", "toString", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Event {
    private final List<String> datasetIds;
    private Date endTimestamp;
    private String filterApplied;
    private final double magnitude;
    private final Location mapsLocationAtSpeedLimitRefresh;
    private final Double maxGPSAccuracy;
    private final double maxSpeed;
    private final Double meanGPSAccuracy;
    private final Double minGPSAccuracy;
    private final Position position;
    private final double postedSpeedLimit;
    private final List<Long> segmentIds;
    private final List<Pair<Double, Double>> segmentShape;
    private final EventSeverity severity;
    private final double speed;
    private final double speedLimit;
    private final Long speedLimitUpdatedMsec;
    private final List<Double> speeds;
    private final String subtype;
    private final Date timestamp;
    private final Set<Long> transitClasses;
    private final SafetyEventType type;

    public Event(SafetyEventType type, String str, Date timestamp, double d2, String str2, Date date, List<Double> speeds, double d3, double d4, double d5, Position position, Long l2, Set<Long> transitClasses, List<Long> segmentIds, List<String> datasetIds, Double d6, Double d7, Double d8, Location location, double d9, List<Pair<Double, Double>> segmentShape, EventSeverity eventSeverity) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(speeds, "speeds");
        Intrinsics.checkNotNullParameter(transitClasses, "transitClasses");
        Intrinsics.checkNotNullParameter(segmentIds, "segmentIds");
        Intrinsics.checkNotNullParameter(datasetIds, "datasetIds");
        Intrinsics.checkNotNullParameter(segmentShape, "segmentShape");
        this.type = type;
        this.subtype = str;
        this.timestamp = timestamp;
        this.magnitude = d2;
        this.filterApplied = str2;
        this.endTimestamp = date;
        this.speeds = speeds;
        this.speed = d3;
        this.maxSpeed = d4;
        this.speedLimit = d5;
        this.position = position;
        this.speedLimitUpdatedMsec = l2;
        this.transitClasses = transitClasses;
        this.segmentIds = segmentIds;
        this.datasetIds = datasetIds;
        this.minGPSAccuracy = d6;
        this.maxGPSAccuracy = d7;
        this.meanGPSAccuracy = d8;
        this.mapsLocationAtSpeedLimitRefresh = location;
        this.postedSpeedLimit = d9;
        this.segmentShape = segmentShape;
        this.severity = eventSeverity;
    }

    public /* synthetic */ Event(SafetyEventType safetyEventType, String str, Date date, double d2, String str2, Date date2, List list, double d3, double d4, double d5, Position position, Long l2, Set set, List list2, List list3, Double d6, Double d7, Double d8, Location location, double d9, List list4, EventSeverity eventSeverity, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(safetyEventType, (i2 & 2) != 0 ? null : str, date, d2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : date2, (i2 & 64) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 128) != 0 ? 0.0d : d3, (i2 & 256) != 0 ? 0.0d : d4, (i2 & 512) != 0 ? 0.0d : d5, (i2 & 1024) != 0 ? null : position, (i2 & 2048) != 0 ? null : l2, (i2 & 4096) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 8192) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 16384) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3, (32768 & i2) != 0 ? null : d6, (65536 & i2) != 0 ? null : d7, (131072 & i2) != 0 ? null : d8, (262144 & i2) != 0 ? null : location, (524288 & i2) != 0 ? 0.0d : d9, (1048576 & i2) != 0 ? new ArrayList() : list4, (i2 & 2097152) != 0 ? null : eventSeverity);
    }

    public final double duration() {
        Date date = this.endTimestamp;
        if (date == null) {
            return 0.0d;
        }
        Intrinsics.checkNotNull(date);
        return (date.getTime() - this.timestamp.getTime()) / 1000.0d;
    }

    public final String formattedDate() {
        return ExtensionsKt.format$default(this.timestamp, null, 1, null);
    }

    public final List<String> getDatasetIds() {
        return this.datasetIds;
    }

    public final Date getEndTimestamp() {
        return this.endTimestamp;
    }

    public final String getFilterApplied() {
        return this.filterApplied;
    }

    public final double getMagnitude() {
        return this.magnitude;
    }

    public final Location getMapsLocationAtSpeedLimitRefresh() {
        return this.mapsLocationAtSpeedLimitRefresh;
    }

    public final Double getMaxGPSAccuracy() {
        return this.maxGPSAccuracy;
    }

    public final double getMaxSpeed() {
        return this.maxSpeed;
    }

    public final Double getMeanGPSAccuracy() {
        return this.meanGPSAccuracy;
    }

    public final Double getMinGPSAccuracy() {
        return this.minGPSAccuracy;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final double getPostedSpeedLimit() {
        return this.postedSpeedLimit;
    }

    public final List<Long> getSegmentIds() {
        return this.segmentIds;
    }

    public final List<Pair<Double, Double>> getSegmentShape() {
        return this.segmentShape;
    }

    public final EventSeverity getSeverity() {
        return this.severity;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final double getSpeedLimit() {
        return this.speedLimit;
    }

    public final Long getSpeedLimitUpdatedMsec() {
        return this.speedLimitUpdatedMsec;
    }

    public final List<Double> getSpeeds() {
        return this.speeds;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final Set<Long> getTransitClasses() {
        return this.transitClasses;
    }

    public final SafetyEventType getType() {
        return this.type;
    }

    public final double maxSpeed() {
        double d2 = this.maxSpeed;
        if (d2 != 0.0d) {
            return d2;
        }
        Double dM21920maxOrNull = CollectionsKt___CollectionsKt.m21920maxOrNull((Iterable<Double>) this.speeds);
        if (dM21920maxOrNull != null) {
            return dM21920maxOrNull.doubleValue();
        }
        return 0.0d;
    }

    public final void setEndTimestamp(Date date) {
        this.endTimestamp = date;
    }

    public final void setFilterApplied(String str) {
        this.filterApplied = str;
    }

    public final double speed() {
        double d2 = this.speed;
        if (d2 != 0.0d) {
            return d2;
        }
        Double dMedian = ExtensionsKt.median(this.speeds);
        if (dMedian != null) {
            return dMedian.doubleValue();
        }
        return 0.0d;
    }

    public String toString() {
        double dSpeed = speed();
        double dMaxSpeed = maxSpeed();
        SafetyEventType safetyEventType = this.type;
        String str = this.subtype;
        String str2 = ExtensionsKt.format$default(this.timestamp, null, 1, null);
        double d2 = this.magnitude;
        String str3 = this.filterApplied;
        Date date = this.endTimestamp;
        String str4 = date != null ? ExtensionsKt.format$default(date, null, 1, null) : null;
        double d3 = this.speedLimit;
        Long l2 = this.speedLimitUpdatedMsec;
        Set<Long> set = this.transitClasses;
        List<Long> list = this.segmentIds;
        List<String> list2 = this.datasetIds;
        Double d4 = this.minGPSAccuracy;
        Double d5 = this.maxGPSAccuracy;
        Double d6 = this.meanGPSAccuracy;
        Location location = this.mapsLocationAtSpeedLimitRefresh;
        double d7 = this.postedSpeedLimit;
        List<Pair<Double, Double>> list3 = this.segmentShape;
        StringBuilder sb = new StringBuilder("Event(type=");
        sb.append(safetyEventType);
        sb.append(", subtype=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(str2);
        sb.append(", magnitude=");
        sb.append(d2);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, ", filterApplied=", str3, ", endTimestamp=", str4);
        FtsTableInfo$$ExternalSyntheticOutline0.m(dSpeed, ", speed=", ", maxSpeed=", sb);
        sb.append(dMaxSpeed);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", speedLimit=", ", speedLimitUpdatedMsec=", sb);
        sb.append(l2);
        sb.append(", transitClasses=");
        sb.append(set);
        sb.append(", segmentIds=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", datasetIds=", list2, ", minGPSAccuracy=");
        Event$$ExternalSyntheticOutline0.m(sb, d4, ", maxGPSAccuracy=", d5, ", meanGPSAccuracy=");
        sb.append(d6);
        sb.append(", mapsSpeedLimitRaisedLocation=");
        sb.append(location);
        sb.append("postedSpeedLimit=");
        sb.append(d7);
        sb.append("segmentShape=");
        sb.append(list3);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
