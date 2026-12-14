package com.amazon.lastmile.location;

import androidx.core.location.LocationCompat;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012B\u007f\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\t\u00104\u001a\u00020\u0010HÆ\u0003J\u0088\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010:\u001a\u00020;HÖ\u0081\u0004J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 R\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b$\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b%\u0010 R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010)¨\u0006F"}, d2 = {"Lcom/amazon/lastmile/location/Location;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "latitude", "", "longitude", "horizontalAccuracy", "", "verticalAccuracy", "speed", LocationCompat.EXTRA_SPEED_ACCURACY, "bearing", LocationCompat.EXTRA_BEARING_ACCURACY, "altitude", "isMocked", "", "<init>", "(JDDFLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJDDFLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()J", "getLatitude", "()D", "getLongitude", "getHorizontalAccuracy", "()F", "getVerticalAccuracy", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSpeed", "getSpeedAccuracy", "getBearing", "getBearingAccuracy", "getAltitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(JDDFLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;Z)Lcom/amazon/lastmile/location/Location;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$location_service_public_release", "$serializer", "Companion", "location-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Location {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double altitude;
    private final Float bearing;
    private final Float bearingAccuracy;
    private final float horizontalAccuracy;
    private final boolean isMocked;
    private final double latitude;
    private final double longitude;
    private final Float speed;
    private final Float speedAccuracy;
    private final long timestamp;
    private final Float verticalAccuracy;

    /* JADX INFO: compiled from: Location.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/location/Location$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/location/Location;", "location-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Location> serializer() {
            return Location$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Location(int i2, long j2, double d2, double d3, float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Double d4, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, Location$$serializer.INSTANCE.getDescriptor());
        }
        this.timestamp = j2;
        this.latitude = d2;
        this.longitude = d3;
        this.horizontalAccuracy = f2;
        if ((i2 & 16) == 0) {
            this.verticalAccuracy = null;
        } else {
            this.verticalAccuracy = f3;
        }
        if ((i2 & 32) == 0) {
            this.speed = null;
        } else {
            this.speed = f4;
        }
        if ((i2 & 64) == 0) {
            this.speedAccuracy = null;
        } else {
            this.speedAccuracy = f5;
        }
        if ((i2 & 128) == 0) {
            this.bearing = null;
        } else {
            this.bearing = f6;
        }
        if ((i2 & 256) == 0) {
            this.bearingAccuracy = null;
        } else {
            this.bearingAccuracy = f7;
        }
        if ((i2 & 512) == 0) {
            this.altitude = null;
        } else {
            this.altitude = d4;
        }
        this.isMocked = (i2 & 1024) == 0 ? false : z2;
        if (-90.0d > d2 || d2 > 90.0d) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
        if (-180.0d > d3 || d3 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Horizontal accuracy must be non-negative");
        }
        Float f8 = this.verticalAccuracy;
        if (f8 != null && f8.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Vertical accuracy must be non-negative");
        }
        Float f9 = this.speed;
        if (f9 != null && f9.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Speed must be non-negative");
        }
        Float f10 = this.speedAccuracy;
        if (f10 != null && f10.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Speed accuracy must be non-negative");
        }
        Float f11 = this.bearing;
        if (f11 != null) {
            double dFloatValue = f11.floatValue();
            if (0.0d > dFloatValue || dFloatValue > 360.0d) {
                throw new IllegalArgumentException("Bearing must be between 0 and 360");
            }
        }
        Float f12 = this.bearingAccuracy;
        if (f12 != null && f12.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Bearing accuracy must be non-negative");
        }
    }

    public Location(long j2, double d2, double d3, float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Double d4, boolean z2) {
        this.timestamp = j2;
        this.latitude = d2;
        this.longitude = d3;
        this.horizontalAccuracy = f2;
        this.verticalAccuracy = f3;
        this.speed = f4;
        this.speedAccuracy = f5;
        this.bearing = f6;
        this.bearingAccuracy = f7;
        this.altitude = d4;
        this.isMocked = z2;
        if (-90.0d > d2 || d2 > 90.0d) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
        if (-180.0d > d3 || d3 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Horizontal accuracy must be non-negative");
        }
        if (f3 != null && f3.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Vertical accuracy must be non-negative");
        }
        if (f4 != null && f4.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Speed must be non-negative");
        }
        if (f5 != null && f5.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Speed accuracy must be non-negative");
        }
        if (f6 != null) {
            double dFloatValue = f6.floatValue();
            if (0.0d > dFloatValue || dFloatValue > 360.0d) {
                throw new IllegalArgumentException("Bearing must be between 0 and 360");
            }
        }
        if (f7 != null && f7.floatValue() < 0.0f) {
            throw new IllegalArgumentException("Bearing accuracy must be non-negative");
        }
    }

    public /* synthetic */ Location(long j2, double d2, double d3, float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Double d4, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, d2, d3, f2, (i2 & 16) != 0 ? null : f3, (i2 & 32) != 0 ? null : f4, (i2 & 64) != 0 ? null : f5, (i2 & 128) != 0 ? null : f6, (i2 & 256) != 0 ? null : f7, (i2 & 512) != 0 ? null : d4, (i2 & 1024) != 0 ? false : z2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$location_service_public_release(Location self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.timestamp);
        output.encodeDoubleElement(serialDesc, 1, self.latitude);
        output.encodeDoubleElement(serialDesc, 2, self.longitude);
        output.encodeFloatElement(serialDesc, 3, self.horizontalAccuracy);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.verticalAccuracy != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, FloatSerializer.INSTANCE, self.verticalAccuracy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.speed != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, FloatSerializer.INSTANCE, self.speed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.speedAccuracy != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, FloatSerializer.INSTANCE, self.speedAccuracy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.bearing != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, FloatSerializer.INSTANCE, self.bearing);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.bearingAccuracy != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, FloatSerializer.INSTANCE, self.bearingAccuracy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.altitude != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, DoubleSerializer.INSTANCE, self.altitude);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isMocked) {
            output.encodeBooleanElement(serialDesc, 10, self.isMocked);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsMocked() {
        return this.isMocked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Float getBearingAccuracy() {
        return this.bearingAccuracy;
    }

    public final Location copy(long timestamp, double latitude, double longitude, float horizontalAccuracy, Float verticalAccuracy, Float speed, Float speedAccuracy, Float bearing, Float bearingAccuracy, Double altitude, boolean isMocked) {
        return new Location(timestamp, latitude, longitude, horizontalAccuracy, verticalAccuracy, speed, speedAccuracy, bearing, bearingAccuracy, altitude, isMocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return this.timestamp == location.timestamp && Double.compare(this.latitude, location.latitude) == 0 && Double.compare(this.longitude, location.longitude) == 0 && Float.compare(this.horizontalAccuracy, location.horizontalAccuracy) == 0 && Intrinsics.areEqual((Object) this.verticalAccuracy, (Object) location.verticalAccuracy) && Intrinsics.areEqual((Object) this.speed, (Object) location.speed) && Intrinsics.areEqual((Object) this.speedAccuracy, (Object) location.speedAccuracy) && Intrinsics.areEqual((Object) this.bearing, (Object) location.bearing) && Intrinsics.areEqual((Object) this.bearingAccuracy, (Object) location.bearingAccuracy) && Intrinsics.areEqual((Object) this.altitude, (Object) location.altitude) && this.isMocked == location.isMocked;
    }

    public final Double getAltitude() {
        return this.altitude;
    }

    public final Float getBearing() {
        return this.bearing;
    }

    public final Float getBearingAccuracy() {
        return this.bearingAccuracy;
    }

    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final Float getSpeed() {
        return this.speed;
    }

    public final Float getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final Float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        int iM = MetricSchema$$ExternalSyntheticOutline1.m(this.horizontalAccuracy, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, Long.hashCode(this.timestamp) * 31, 31), 31), 31);
        Float f2 = this.verticalAccuracy;
        int iHashCode = (iM + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.speed;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.speedAccuracy;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.bearing;
        int iHashCode4 = (iHashCode3 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.bearingAccuracy;
        int iHashCode5 = (iHashCode4 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Double d2 = this.altitude;
        return Boolean.hashCode(this.isMocked) + ((iHashCode5 + (d2 != null ? d2.hashCode() : 0)) * 31);
    }

    public final boolean isMocked() {
        return this.isMocked;
    }

    public String toString() {
        long j2 = this.timestamp;
        double d2 = this.latitude;
        double d3 = this.longitude;
        float f2 = this.horizontalAccuracy;
        Float f3 = this.verticalAccuracy;
        Float f4 = this.speed;
        Float f5 = this.speedAccuracy;
        Float f6 = this.bearing;
        Float f7 = this.bearingAccuracy;
        Double d4 = this.altitude;
        boolean z2 = this.isMocked;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "Location(timestamp=", ", latitude=");
        sbM.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", longitude=", ", horizontalAccuracy=", sbM);
        sbM.append(f2);
        sbM.append(", verticalAccuracy=");
        sbM.append(f3);
        sbM.append(", speed=");
        sbM.append(f4);
        sbM.append(", speedAccuracy=");
        sbM.append(f5);
        sbM.append(", bearing=");
        sbM.append(f6);
        sbM.append(", bearingAccuracy=");
        sbM.append(f7);
        sbM.append(", altitude=");
        sbM.append(d4);
        sbM.append(", isMocked=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
