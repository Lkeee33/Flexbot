package com.amazon.driversafety.telematics.event;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.Acceleration;
import com.amazon.driversafety.telematics.ExtensionsKt;
import com.amazon.driversafety.telematics.positioning.Coordinate;
import com.amazon.driversafety.telematics.positioning.Position;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: EventContext.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\n\u0010%\u001a\u00020\u000fH\u0096\u0080\u0004J\u0006\u0010&\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\u0005J\u0006\u0010(\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/amazon/driversafety/telematics/event/EventContext;", "", "event", "Lcom/amazon/driversafety/telematics/event/Event;", "latitude", "", "longitude", "acceleration", "", "Lcom/amazon/driversafety/telematics/Acceleration;", "positions", "Lcom/amazon/driversafety/telematics/positioning/Position;", "speeds", "", "correlationId", "", "endCoordinate", "Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "<init>", "(Lcom/amazon/driversafety/telematics/event/Event;DD[Lcom/amazon/driversafety/telematics/Acceleration;[Lcom/amazon/driversafety/telematics/positioning/Position;Ljava/util/List;Ljava/lang/String;Lcom/amazon/driversafety/telematics/positioning/Coordinate;)V", "getEvent", "()Lcom/amazon/driversafety/telematics/event/Event;", "getLatitude", "()D", "getLongitude", "getAcceleration", "()[Lcom/amazon/driversafety/telematics/Acceleration;", "[Lcom/amazon/driversafety/telematics/Acceleration;", "getPositions", "()[Lcom/amazon/driversafety/telematics/positioning/Position;", "[Lcom/amazon/driversafety/telematics/positioning/Position;", "getSpeeds", "()Ljava/util/List;", "getCorrelationId", "()Ljava/lang/String;", "getEndCoordinate", "()Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "toString", "maxSpeed", "speed", "gpsSpeedString", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EventContext {
    private final Acceleration[] acceleration;
    private final String correlationId;
    private final Coordinate endCoordinate;
    private final Event event;
    private final double latitude;
    private final double longitude;
    private final Position[] positions;
    private final List<Double> speeds;

    public EventContext(Event event, double d2, double d3, Acceleration[] acceleration, Position[] positions, List<Double> speeds, String correlationId, Coordinate coordinate) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(acceleration, "acceleration");
        Intrinsics.checkNotNullParameter(positions, "positions");
        Intrinsics.checkNotNullParameter(speeds, "speeds");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        this.event = event;
        this.latitude = d2;
        this.longitude = d3;
        this.acceleration = acceleration;
        this.positions = positions;
        this.speeds = speeds;
        this.correlationId = correlationId;
        this.endCoordinate = coordinate;
    }

    public /* synthetic */ EventContext(Event event, double d2, double d3, Acceleration[] accelerationArr, Position[] positionArr, List list, String str, Coordinate coordinate, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, d2, d3, (i2 & 8) != 0 ? new Acceleration[0] : accelerationArr, (i2 & 16) != 0 ? new Position[0] : positionArr, (i2 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)") : str, (i2 & 128) != 0 ? null : coordinate);
    }

    public final Acceleration[] getAcceleration() {
        return this.acceleration;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final Coordinate getEndCoordinate() {
        return this.endCoordinate;
    }

    public final Event getEvent() {
        return this.event;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final Position[] getPositions() {
        return this.positions;
    }

    public final List<Double> getSpeeds() {
        return this.speeds;
    }

    public final String gpsSpeedString() {
        Position[] positionArr = this.positions;
        if (positionArr.length == 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList(positionArr.length);
        for (Position position : positionArr) {
            arrayList.add(Double.valueOf(position.getSpeed()));
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Double.valueOf(CollectionsKt___CollectionsKt.minOrThrow((Iterable<Double>) arrayList)), ExtensionsKt.median(arrayList), Double.valueOf(CollectionsKt___CollectionsKt.maxOrThrow((Iterable<Double>) arrayList))}, 3, Locale.ENGLISH, "%.1f|%.1f|%.1f", "format(...)");
    }

    public final double maxSpeed() {
        Double dM21920maxOrNull = CollectionsKt___CollectionsKt.m21920maxOrNull((Iterable<Double>) this.speeds);
        if (dM21920maxOrNull != null) {
            return dM21920maxOrNull.doubleValue();
        }
        return 0.0d;
    }

    public final double speed() {
        Double dMedian = ExtensionsKt.median(this.speeds);
        if (dMedian != null) {
            return dMedian.doubleValue();
        }
        return 0.0d;
    }

    public String toString() {
        double dSpeed = speed();
        double dMaxSpeed = maxSpeed();
        Event event = this.event;
        double d2 = this.latitude;
        double d3 = this.longitude;
        StringBuilder sb = new StringBuilder("EventContext(event=");
        sb.append(event);
        sb.append(", latitude=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", longitude=", ", speed=", sb);
        sb.append(dSpeed);
        return Geocode$$ExternalSyntheticOutline0.m(dMaxSpeed, ", maxSpeed=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
