package com.amazon.location.model;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.core.location.LocationCompat;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 e2\u00020\u0001:\u0001eB£\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0019¢\u0006\u0004\b\u0017\u0010\u001aBC\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u001bBS\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u000b\u001a\u00020\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u001eB[\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u001fB[\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u000b\u001a\u00020\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010 B\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010!B\u0011\b\u0016\u0012\u0006\u0010\"\u001a\u00020#¢\u0006\u0004\b\u0017\u0010$J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010;\u001a\u00020<H\u0007J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÂ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010P\u001a\u00020\u000fHÆ\u0003J\t\u0010Q\u001a\u00020\u000fHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00105J\t\u0010T\u001a\u00020\u0014HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010V\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00105J¬\u0001\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010XJ\u0006\u0010Y\u001a\u00020ZJ\u0014\u0010[\u001a\u00020\u00142\b\u0010\\\u001a\u0004\u0018\u00010]HÖ\u0083\u0004J\n\u0010^\u001a\u00020ZHÖ\u0081\u0004J\n\u0010_\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020ZR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u00107R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00106\u001a\u0004\b8\u00105R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00106\u001a\u0004\b9\u00105R\u0011\u0010=\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0013\u0010@\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bA\u0010,R\u001a\u0010B\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bC\u0010D\u001a\u0004\bE\u0010,R\u001a\u0010F\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u0010D\u001a\u0004\bH\u0010,¨\u0006f"}, d2 = {"Lcom/amazon/location/model/Location;", "Landroid/os/Parcelable;", "provider", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lorg/joda/time/DateTime;", "elapsedRealtimeNanos", "", "accuracy", "Lcom/amazon/location/model/Distance;", "verticalAccuracy", "speed", "Lcom/amazon/location/model/Speed;", LocationCompat.EXTRA_SPEED_ACCURACY, "latitude", "", "longitude", "altitude", "courseAccuracyDegrees", "isLocationMocked", "", "headingInDegrees", "courseInDegrees", "<init>", "(Ljava/lang/String;Lorg/joda/time/DateTime;JLcom/amazon/location/model/Distance;Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/Speed;Lcom/amazon/location/model/Speed;DDLcom/amazon/location/model/Distance;Ljava/lang/Double;ZLjava/lang/Double;Ljava/lang/Double;)V", "Ljava/lang/String;", "(Ljava/lang/String;)V", "(Lorg/joda/time/DateTime;DDDDJLjava/lang/String;)V", "course", "", "(Lorg/joda/time/DateTime;DDDDFFJLjava/lang/String;)V", "(Lorg/joda/time/DateTime;Ljava/lang/Double;DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;JLjava/lang/String;)V", "(Lorg/joda/time/DateTime;DDDDFFJLjava/lang/String;Z)V", "(DD)V", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", "(Lcom/amazon/location/model/geofence/LatLng;)V", "getProvider", "()Ljava/lang/String;", "getTimestamp", "()Lorg/joda/time/DateTime;", "getElapsedRealtimeNanos", "()J", "getVerticalAccuracy", "()Lcom/amazon/location/model/Distance;", "getSpeed", "()Lcom/amazon/location/model/Speed;", "getSpeedAccuracy", "getLatitude", "()D", "getLongitude", "getAltitude", "getCourseAccuracyDegrees", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "getHeadingInDegrees", "getCourseInDegrees", "copyWithTimestamp", "toAndroidLocation", "Landroid/location/Location;", "coordinate", "getCoordinate", "()Lcom/amazon/location/model/geofence/LatLng;", "horizontalAccuracy", "getHorizontalAccuracy", "legacyAltitude", "getLegacyAltitude$annotations", "()V", "getLegacyAltitude", "legacyAccuracy", "getLegacyAccuracy$annotations", "getLegacyAccuracy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Lorg/joda/time/DateTime;JLcom/amazon/location/model/Distance;Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/Speed;Lcom/amazon/location/model/Speed;DDLcom/amazon/location/model/Distance;Ljava/lang/Double;ZLjava/lang/Double;Ljava/lang/Double;)Lcom/amazon/location/model/Location;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Location implements Parcelable {
    private final Distance accuracy;
    private final Distance altitude;
    private final Double courseAccuracyDegrees;
    private final Double courseInDegrees;
    private final long elapsedRealtimeNanos;
    private final Double headingInDegrees;
    private final boolean isLocationMocked;
    private final double latitude;
    private final double longitude;
    private final String provider;
    private final Speed speed;
    private final Speed speedAccuracy;
    private final DateTime timestamp;
    private final Distance verticalAccuracy;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Location> CREATOR = new Creator();

    /* JADX INFO: compiled from: Location.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/location/model/Location$Companion;", "", "<init>", "()V", "fromAndroidLocation", "Lcom/amazon/location/model/Location;", "androidLocation", "Landroid/location/Location;", "dateTime", "Lorg/joda/time/DateTime;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Location fromAndroidLocation(android.location.Location androidLocation) {
            if (androidLocation == null) {
                return null;
            }
            return fromAndroidLocation(androidLocation, new DateTime(androidLocation.getTime()));
        }

        @JvmStatic
        public final Location fromAndroidLocation(android.location.Location androidLocation, DateTime dateTime) {
            Double d2;
            Double dValueOf;
            if (androidLocation == null || dateTime == null) {
                return null;
            }
            String provider = androidLocation.getProvider();
            long elapsedRealtimeNanos = androidLocation.getElapsedRealtimeNanos();
            Distance distance = androidLocation.hasAccuracy() ? new Distance(androidLocation.getAccuracy()) : null;
            Distance distance2 = androidLocation.hasVerticalAccuracy() ? new Distance(androidLocation.getVerticalAccuracyMeters()) : null;
            Speed speed = androidLocation.hasSpeed() ? new Speed(androidLocation.getSpeed()) : null;
            Speed speed2 = androidLocation.hasSpeedAccuracy() ? new Speed(androidLocation.getSpeedAccuracyMetersPerSecond()) : null;
            double latitude = androidLocation.getLatitude();
            double longitude = androidLocation.getLongitude();
            Distance distance3 = androidLocation.hasAltitude() ? new Distance(androidLocation.getAltitude()) : null;
            if (androidLocation.hasBearingAccuracy()) {
                d2 = null;
                dValueOf = Double.valueOf(androidLocation.getBearingAccuracyDegrees());
            } else {
                d2 = null;
                dValueOf = null;
            }
            return new Location(provider, dateTime, elapsedRealtimeNanos, distance, distance2, speed, speed2, latitude, longitude, distance3, dValueOf, LocationKt.isMockedLocation(androidLocation), null, androidLocation.hasBearing() ? Double.valueOf(androidLocation.getBearing()) : d2, 4096, null);
        }
    }

    /* JADX INFO: compiled from: Location.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Location> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Location createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Location(parcel.readString(), (DateTime) parcel.readSerializable(), parcel.readLong(), parcel.readInt() == 0 ? null : Distance.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Distance.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Speed.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Speed.CREATOR.createFromParcel(parcel), parcel.readDouble(), parcel.readDouble(), parcel.readInt() == 0 ? null : Distance.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Location[] newArray(int i2) {
            return new Location[i2];
        }
    }

    public Location(double d2, double d3) {
        this(null, new DateTime(), 0L, null, null, null, null, d2, d3, null, null, false, null, null, 15996, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(LatLng latLng) {
        this(latLng.getLatitude(), latLng.getLongitude());
        Intrinsics.checkNotNullParameter(latLng, "latLng");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(String provider) {
        this(provider, null, 0L, null, null, null, null, 0.0d, 0.0d, null, null, false, null, null, 16382, null);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public Location(String str, DateTime timestamp, long j2, Distance distance, Distance distance2, Speed speed, Speed speed2, double d2, double d3, Distance distance3, Double d4, boolean z2, Double d5, Double d6) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.provider = str;
        this.timestamp = timestamp;
        this.elapsedRealtimeNanos = j2;
        this.accuracy = distance;
        this.verticalAccuracy = distance2;
        this.speed = speed;
        this.speedAccuracy = speed2;
        this.latitude = d2;
        this.longitude = d3;
        this.altitude = distance3;
        this.courseAccuracyDegrees = d4;
        this.isLocationMocked = z2;
        this.headingInDegrees = d5;
        this.courseInDegrees = d6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Location(String str, DateTime dateTime, long j2, Distance distance, Distance distance2, Speed speed, Speed speed2, double d2, double d3, Distance distance3, Double d4, boolean z2, Double d5, Double d6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        DateTime dateTimeNow;
        if ((i2 & 2) != 0) {
            dateTimeNow = DateTime.now();
            Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        } else {
            dateTimeNow = dateTime;
        }
        this(str, dateTimeNow, (i2 & 4) != 0 ? 0L : j2, (i2 & 8) != 0 ? null : distance, (i2 & 16) != 0 ? null : distance2, (i2 & 32) != 0 ? null : speed, (i2 & 64) != 0 ? null : speed2, (i2 & 128) != 0 ? 0.0d : d2, (i2 & 256) == 0 ? d3 : 0.0d, (i2 & 512) != 0 ? null : distance3, (i2 & 1024) != 0 ? null : d4, (i2 & 2048) != 0 ? false : z2, (i2 & 4096) != 0 ? null : d5, (i2 & 8192) != 0 ? null : d6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(DateTime timestamp, double d2, double d3, double d4, double d5, float f2, float f3, long j2, String str) {
        this(str, timestamp, j2, new Distance(d2), null, new Speed(f3), null, d3, d4, new Distance(d5), null, false, null, Double.valueOf(f2), 7248, null);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(DateTime timestamp, double d2, double d3, double d4, double d5, float f2, float f3, long j2, String str, boolean z2) {
        this(str, timestamp, j2, new Distance(d2), null, new Speed(f3), null, d3, d4, new Distance(d5), null, z2, null, Double.valueOf(f2), 5200, null);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(DateTime timestamp, double d2, double d3, double d4, double d5, long j2, String str) {
        this(str, timestamp, j2, new Distance(d2), null, null, null, d3, d4, new Distance(d5), null, false, null, null, 15472, null);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(DateTime timestamp, Double d2, double d3, double d4, Double d5, Double d6, Double d7, long j2, String str) {
        this(str, timestamp, j2, d2 != null ? new Distance(d2.doubleValue()) : null, null, d7 != null ? new Speed(d7.doubleValue()) : null, null, d3, d4, d5 != null ? new Distance(d5.doubleValue()) : null, null, false, null, d6, 7248, null);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Distance getAccuracy() {
        return this.accuracy;
    }

    public static /* synthetic */ Location copy$default(Location location, String str, DateTime dateTime, long j2, Distance distance, Distance distance2, Speed speed, Speed speed2, double d2, double d3, Distance distance3, Double d4, boolean z2, Double d5, Double d6, int i2, Object obj) {
        return location.copy((i2 & 1) != 0 ? location.provider : str, (i2 & 2) != 0 ? location.timestamp : dateTime, (i2 & 4) != 0 ? location.elapsedRealtimeNanos : j2, (i2 & 8) != 0 ? location.accuracy : distance, (i2 & 16) != 0 ? location.verticalAccuracy : distance2, (i2 & 32) != 0 ? location.speed : speed, (i2 & 64) != 0 ? location.speedAccuracy : speed2, (i2 & 128) != 0 ? location.latitude : d2, (i2 & 256) != 0 ? location.longitude : d3, (i2 & 512) != 0 ? location.altitude : distance3, (i2 & 1024) != 0 ? location.courseAccuracyDegrees : d4, (i2 & 2048) != 0 ? location.isLocationMocked : z2, (i2 & 4096) != 0 ? location.headingInDegrees : d5, (i2 & 8192) != 0 ? location.courseInDegrees : d6);
    }

    @JvmStatic
    public static final Location fromAndroidLocation(android.location.Location location) {
        return INSTANCE.fromAndroidLocation(location);
    }

    @JvmStatic
    public static final Location fromAndroidLocation(android.location.Location location, DateTime dateTime) {
        return INSTANCE.fromAndroidLocation(location, dateTime);
    }

    @Deprecated
    public static /* synthetic */ void getLegacyAccuracy$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyAltitude$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Distance getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getCourseAccuracyDegrees() {
        return this.courseAccuracyDegrees;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsLocationMocked() {
        return this.isLocationMocked;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getHeadingInDegrees() {
        return this.headingInDegrees;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getCourseInDegrees() {
        return this.courseInDegrees;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DateTime getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getElapsedRealtimeNanos() {
        return this.elapsedRealtimeNanos;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Distance getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Speed getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Speed getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final Location copy(String provider, DateTime timestamp, long elapsedRealtimeNanos, Distance accuracy, Distance verticalAccuracy, Speed speed, Speed speedAccuracy, double latitude, double longitude, Distance altitude, Double courseAccuracyDegrees, boolean isLocationMocked, Double headingInDegrees, Double courseInDegrees) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new Location(provider, timestamp, elapsedRealtimeNanos, accuracy, verticalAccuracy, speed, speedAccuracy, latitude, longitude, altitude, courseAccuracyDegrees, isLocationMocked, headingInDegrees, courseInDegrees);
    }

    public final Location copyWithTimestamp(DateTime timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return copy$default(this, null, timestamp, 0L, null, null, null, null, 0.0d, 0.0d, null, null, false, null, null, 16381, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.areEqual(this.provider, location.provider) && Intrinsics.areEqual(this.timestamp, location.timestamp) && this.elapsedRealtimeNanos == location.elapsedRealtimeNanos && Intrinsics.areEqual(this.accuracy, location.accuracy) && Intrinsics.areEqual(this.verticalAccuracy, location.verticalAccuracy) && Intrinsics.areEqual(this.speed, location.speed) && Intrinsics.areEqual(this.speedAccuracy, location.speedAccuracy) && Double.compare(this.latitude, location.latitude) == 0 && Double.compare(this.longitude, location.longitude) == 0 && Intrinsics.areEqual(this.altitude, location.altitude) && Intrinsics.areEqual((Object) this.courseAccuracyDegrees, (Object) location.courseAccuracyDegrees) && this.isLocationMocked == location.isLocationMocked && Intrinsics.areEqual((Object) this.headingInDegrees, (Object) location.headingInDegrees) && Intrinsics.areEqual((Object) this.courseInDegrees, (Object) location.courseInDegrees);
    }

    public final Distance getAltitude() {
        return this.altitude;
    }

    public final LatLng getCoordinate() {
        return new LatLng(this.latitude, this.longitude);
    }

    public final Double getCourseAccuracyDegrees() {
        return this.courseAccuracyDegrees;
    }

    public final Double getCourseInDegrees() {
        return this.courseInDegrees;
    }

    public final long getElapsedRealtimeNanos() {
        return this.elapsedRealtimeNanos;
    }

    public final Double getHeadingInDegrees() {
        return this.headingInDegrees;
    }

    public final Distance getHorizontalAccuracy() {
        return this.accuracy;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final Distance getLegacyAccuracy() {
        Distance distance = this.accuracy;
        return distance == null ? Distance.INSTANCE.getZero() : distance;
    }

    public final Distance getLegacyAltitude() {
        Distance distance = this.altitude;
        return distance == null ? Distance.INSTANCE.getZero() : distance;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final Speed getSpeed() {
        return this.speed;
    }

    public final Speed getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    public final DateTime getTimestamp() {
        return this.timestamp;
    }

    public final Distance getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        String str = this.provider;
        int iM = F$$ExternalSyntheticOutline1.m(DoubleList$$ExternalSyntheticOutline1.m(this.timestamp, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.elapsedRealtimeNanos);
        Distance distance = this.accuracy;
        int iHashCode = (iM + (distance == null ? 0 : distance.hashCode())) * 31;
        Distance distance2 = this.verticalAccuracy;
        int iHashCode2 = (iHashCode + (distance2 == null ? 0 : distance2.hashCode())) * 31;
        Speed speed = this.speed;
        int iHashCode3 = (iHashCode2 + (speed == null ? 0 : speed.hashCode())) * 31;
        Speed speed2 = this.speedAccuracy;
        int iM2 = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, (iHashCode3 + (speed2 == null ? 0 : speed2.hashCode())) * 31, 31), 31);
        Distance distance3 = this.altitude;
        int iHashCode4 = (iM2 + (distance3 == null ? 0 : distance3.hashCode())) * 31;
        Double d2 = this.courseAccuracyDegrees;
        int iM3 = J$$ExternalSyntheticOutline0.m((iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.isLocationMocked);
        Double d3 = this.headingInDegrees;
        int iHashCode5 = (iM3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.courseInDegrees;
        return iHashCode5 + (d4 != null ? d4.hashCode() : 0);
    }

    public final boolean isLocationMocked() {
        return this.isLocationMocked;
    }

    @Deprecated
    public final android.location.Location toAndroidLocation() {
        android.location.Location location = new android.location.Location(this.provider);
        location.setTime(this.timestamp.getMillis());
        location.setLatitude(this.latitude);
        location.setLongitude(this.longitude);
        Distance distance = this.altitude;
        if (distance != null) {
            location.setAltitude(distance.getDistanceInMeters());
        }
        Distance distance2 = this.accuracy;
        if (distance2 != null) {
            location.setAccuracy((float) distance2.getDistanceInMeters());
        }
        Distance distance3 = this.verticalAccuracy;
        if (distance3 != null) {
            location.setVerticalAccuracyMeters((float) distance3.getDistanceInMeters());
        }
        Double d2 = this.courseInDegrees;
        if (d2 != null) {
            location.setBearing((float) d2.doubleValue());
        }
        Double d3 = this.courseAccuracyDegrees;
        if (d3 != null) {
            location.setBearingAccuracyDegrees((float) d3.doubleValue());
        }
        Speed speed = this.speed;
        if (speed != null) {
            location.setSpeed((float) speed.getSpeedInMetersPerSecond());
        }
        Speed speed2 = this.speedAccuracy;
        if (speed2 != null) {
            location.setSpeedAccuracyMetersPerSecond((float) speed2.getSpeedInMetersPerSecond());
        }
        location.setElapsedRealtimeNanos(this.elapsedRealtimeNanos);
        location.setMock(this.isLocationMocked);
        return location;
    }

    public String toString() {
        String str = this.provider;
        DateTime dateTime = this.timestamp;
        long j2 = this.elapsedRealtimeNanos;
        Distance distance = this.accuracy;
        Distance distance2 = this.verticalAccuracy;
        Speed speed = this.speed;
        Speed speed2 = this.speedAccuracy;
        double d2 = this.latitude;
        double d3 = this.longitude;
        Distance distance3 = this.altitude;
        Double d4 = this.courseAccuracyDegrees;
        boolean z2 = this.isLocationMocked;
        Double d5 = this.headingInDegrees;
        Double d6 = this.courseInDegrees;
        StringBuilder sb = new StringBuilder("Location(provider=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(dateTime);
        sb.append(", elapsedRealtimeNanos=");
        sb.append(j2);
        sb.append(", accuracy=");
        sb.append(distance);
        sb.append(", verticalAccuracy=");
        sb.append(distance2);
        sb.append(", speed=");
        sb.append(speed);
        sb.append(", speedAccuracy=");
        sb.append(speed2);
        sb.append(", latitude=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", longitude=", ", altitude=", sb);
        sb.append(distance3);
        sb.append(", courseAccuracyDegrees=");
        sb.append(d4);
        sb.append(", isLocationMocked=");
        sb.append(z2);
        sb.append(", headingInDegrees=");
        sb.append(d5);
        sb.append(", courseInDegrees=");
        sb.append(d6);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.provider);
        dest.writeSerializable(this.timestamp);
        dest.writeLong(this.elapsedRealtimeNanos);
        Distance distance = this.accuracy;
        if (distance == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distance.writeToParcel(dest, flags);
        }
        Distance distance2 = this.verticalAccuracy;
        if (distance2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distance2.writeToParcel(dest, flags);
        }
        Speed speed = this.speed;
        if (speed == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            speed.writeToParcel(dest, flags);
        }
        Speed speed2 = this.speedAccuracy;
        if (speed2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            speed2.writeToParcel(dest, flags);
        }
        dest.writeDouble(this.latitude);
        dest.writeDouble(this.longitude);
        Distance distance3 = this.altitude;
        if (distance3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distance3.writeToParcel(dest, flags);
        }
        Double d2 = this.courseAccuracyDegrees;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeInt(this.isLocationMocked ? 1 : 0);
        Double d3 = this.headingInDegrees;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.courseInDegrees;
        if (d4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
    }
}
