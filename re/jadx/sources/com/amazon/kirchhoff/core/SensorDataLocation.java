package com.amazon.kirchhoff.core;

import a.F$$ExternalSyntheticOutline1;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u00060"}, d2 = {"Lcom/amazon/kirchhoff/core/SensorDataLocation;", "", "type", "Lcom/amazon/kirchhoff/core/SensorDataType;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "creationTimestamp", "coord", "Lcom/amazon/kirchhoff/core/LocationCoordinate;", "altitude", "", "horizontalAccuracy", "verticalAccuracy", "course", "speed", "<init>", "(Lcom/amazon/kirchhoff/core/SensorDataType;JJLcom/amazon/kirchhoff/core/LocationCoordinate;FFFFF)V", "getType", "()Lcom/amazon/kirchhoff/core/SensorDataType;", "getTimestamp", "()J", "getCreationTimestamp", "getCoord", "()Lcom/amazon/kirchhoff/core/LocationCoordinate;", "getAltitude", "()F", "getHorizontalAccuracy", "getVerticalAccuracy", "getCourse", "getSpeed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SensorDataLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SensorDataLocation SAMPLE_VALUE = new SensorDataLocation(SensorDataType.Acceleration, 0, 0, new LocationCoordinate(0.0d, 0.0d), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    private final float altitude;
    private final LocationCoordinate coord;
    private final float course;
    private final long creationTimestamp;
    private final float horizontalAccuracy;
    private final float speed;
    private final long timestamp;
    private final SensorDataType type;
    private final float verticalAccuracy;

    /* JADX INFO: compiled from: SensorDataTypes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/kirchhoff/core/SensorDataLocation$Companion;", "", "<init>", "()V", "SAMPLE_VALUE", "Lcom/amazon/kirchhoff/core/SensorDataLocation;", "getSAMPLE_VALUE", "()Lcom/amazon/kirchhoff/core/SensorDataLocation;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SensorDataLocation getSAMPLE_VALUE() {
            return SensorDataLocation.SAMPLE_VALUE;
        }
    }

    public SensorDataLocation(SensorDataType type, long j2, long j3, LocationCoordinate coord, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(coord, "coord");
        this.type = type;
        this.timestamp = j2;
        this.creationTimestamp = j3;
        this.coord = coord;
        this.altitude = f2;
        this.horizontalAccuracy = f3;
        this.verticalAccuracy = f4;
        this.course = f5;
        this.speed = f6;
    }

    public static /* synthetic */ SensorDataLocation copy$default(SensorDataLocation sensorDataLocation, SensorDataType sensorDataType, long j2, long j3, LocationCoordinate locationCoordinate, float f2, float f3, float f4, float f5, float f6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sensorDataType = sensorDataLocation.type;
        }
        if ((i2 & 2) != 0) {
            j2 = sensorDataLocation.timestamp;
        }
        if ((i2 & 4) != 0) {
            j3 = sensorDataLocation.creationTimestamp;
        }
        if ((i2 & 8) != 0) {
            locationCoordinate = sensorDataLocation.coord;
        }
        if ((i2 & 16) != 0) {
            f2 = sensorDataLocation.altitude;
        }
        if ((i2 & 32) != 0) {
            f3 = sensorDataLocation.horizontalAccuracy;
        }
        if ((i2 & 64) != 0) {
            f4 = sensorDataLocation.verticalAccuracy;
        }
        if ((i2 & 128) != 0) {
            f5 = sensorDataLocation.course;
        }
        if ((i2 & 256) != 0) {
            f6 = sensorDataLocation.speed;
        }
        float f7 = f5;
        float f8 = f6;
        long j4 = j3;
        return sensorDataLocation.copy(sensorDataType, j2, j4, locationCoordinate, f2, f3, f4, f7, f8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SensorDataType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocationCoordinate getCoord() {
        return this.coord;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getCourse() {
        return this.course;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    public final SensorDataLocation copy(SensorDataType type, long timestamp, long creationTimestamp, LocationCoordinate coord, float altitude, float horizontalAccuracy, float verticalAccuracy, float course, float speed) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(coord, "coord");
        return new SensorDataLocation(type, timestamp, creationTimestamp, coord, altitude, horizontalAccuracy, verticalAccuracy, course, speed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorDataLocation)) {
            return false;
        }
        SensorDataLocation sensorDataLocation = (SensorDataLocation) other;
        return this.type == sensorDataLocation.type && this.timestamp == sensorDataLocation.timestamp && this.creationTimestamp == sensorDataLocation.creationTimestamp && Intrinsics.areEqual(this.coord, sensorDataLocation.coord) && Float.compare(this.altitude, sensorDataLocation.altitude) == 0 && Float.compare(this.horizontalAccuracy, sensorDataLocation.horizontalAccuracy) == 0 && Float.compare(this.verticalAccuracy, sensorDataLocation.verticalAccuracy) == 0 && Float.compare(this.course, sensorDataLocation.course) == 0 && Float.compare(this.speed, sensorDataLocation.speed) == 0;
    }

    public final float getAltitude() {
        return this.altitude;
    }

    public final LocationCoordinate getCoord() {
        return this.coord;
    }

    public final float getCourse() {
        return this.course;
    }

    public final long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final SensorDataType getType() {
        return this.type;
    }

    public final float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        return Float.hashCode(this.speed) + MetricSchema$$ExternalSyntheticOutline1.m(this.course, MetricSchema$$ExternalSyntheticOutline1.m(this.verticalAccuracy, MetricSchema$$ExternalSyntheticOutline1.m(this.horizontalAccuracy, MetricSchema$$ExternalSyntheticOutline1.m(this.altitude, (this.coord.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.timestamp), 31, this.creationTimestamp)) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        SensorDataType sensorDataType = this.type;
        long j2 = this.timestamp;
        long j3 = this.creationTimestamp;
        LocationCoordinate locationCoordinate = this.coord;
        float f2 = this.altitude;
        float f3 = this.horizontalAccuracy;
        float f4 = this.verticalAccuracy;
        float f5 = this.course;
        float f6 = this.speed;
        StringBuilder sb = new StringBuilder("SensorDataLocation(type=");
        sb.append(sensorDataType);
        sb.append(", timestamp=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", creationTimestamp=", ", coord=", sb);
        sb.append(locationCoordinate);
        sb.append(", altitude=");
        sb.append(f2);
        sb.append(", horizontalAccuracy=");
        GraphLocation$$ExternalSyntheticOutline0.m(sb, f3, ", verticalAccuracy=", f4, ", course=");
        sb.append(f5);
        sb.append(", speed=");
        sb.append(f6);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
