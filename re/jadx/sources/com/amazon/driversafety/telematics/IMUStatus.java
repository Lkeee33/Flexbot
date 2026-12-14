package com.amazon.driversafety.telematics;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.positioning.Coordinate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatusWatcher.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/driversafety/telematics/IMUStatus;", "", "acceleration", "Lcom/amazon/driversafety/telematics/Acceleration;", "coordinate", "Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "speed", "", "course", "state", "Lcom/amazon/driversafety/telematics/DataCollectionState;", "<init>", "(Lcom/amazon/driversafety/telematics/Acceleration;Lcom/amazon/driversafety/telematics/positioning/Coordinate;DDLcom/amazon/driversafety/telematics/DataCollectionState;)V", "getAcceleration", "()Lcom/amazon/driversafety/telematics/Acceleration;", "getCoordinate", "()Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "getSpeed", "()D", "getCourse", "getState", "()Lcom/amazon/driversafety/telematics/DataCollectionState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IMUStatus {
    private final Acceleration acceleration;
    private final Coordinate coordinate;
    private final double course;
    private final double speed;
    private final DataCollectionState state;

    public IMUStatus() {
        this(null, null, 0.0d, 0.0d, null, 31, null);
    }

    public IMUStatus(Acceleration acceleration, Coordinate coordinate, double d2, double d3, DataCollectionState state) {
        Intrinsics.checkNotNullParameter(acceleration, "acceleration");
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        Intrinsics.checkNotNullParameter(state, "state");
        this.acceleration = acceleration;
        this.coordinate = coordinate;
        this.speed = d2;
        this.course = d3;
        this.state = state;
    }

    public /* synthetic */ IMUStatus(Acceleration acceleration, Coordinate coordinate, double d2, double d3, DataCollectionState dataCollectionState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Acceleration(0.0d, null, null, null, null, null, 0.0d, 0.0d, 255, null) : acceleration, (i2 & 2) != 0 ? new Coordinate(0.0d, 0.0d, 0.0d, 7, null) : coordinate, (i2 & 4) != 0 ? 0.0d : d2, (i2 & 8) == 0 ? d3 : 0.0d, (i2 & 16) != 0 ? DataCollectionState.WAITING : dataCollectionState);
    }

    public static /* synthetic */ IMUStatus copy$default(IMUStatus iMUStatus, Acceleration acceleration, Coordinate coordinate, double d2, double d3, DataCollectionState dataCollectionState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            acceleration = iMUStatus.acceleration;
        }
        if ((i2 & 2) != 0) {
            coordinate = iMUStatus.coordinate;
        }
        if ((i2 & 4) != 0) {
            d2 = iMUStatus.speed;
        }
        if ((i2 & 8) != 0) {
            d3 = iMUStatus.course;
        }
        if ((i2 & 16) != 0) {
            dataCollectionState = iMUStatus.state;
        }
        DataCollectionState dataCollectionState2 = dataCollectionState;
        double d4 = d3;
        return iMUStatus.copy(acceleration, coordinate, d2, d4, dataCollectionState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Acceleration getAcceleration() {
        return this.acceleration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Coordinate getCoordinate() {
        return this.coordinate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getCourse() {
        return this.course;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DataCollectionState getState() {
        return this.state;
    }

    public final IMUStatus copy(Acceleration acceleration, Coordinate coordinate, double speed, double course, DataCollectionState state) {
        Intrinsics.checkNotNullParameter(acceleration, "acceleration");
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        Intrinsics.checkNotNullParameter(state, "state");
        return new IMUStatus(acceleration, coordinate, speed, course, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMUStatus)) {
            return false;
        }
        IMUStatus iMUStatus = (IMUStatus) other;
        return Intrinsics.areEqual(this.acceleration, iMUStatus.acceleration) && Intrinsics.areEqual(this.coordinate, iMUStatus.coordinate) && Double.compare(this.speed, iMUStatus.speed) == 0 && Double.compare(this.course, iMUStatus.course) == 0 && this.state == iMUStatus.state;
    }

    public final Acceleration getAcceleration() {
        return this.acceleration;
    }

    public final Coordinate getCoordinate() {
        return this.coordinate;
    }

    public final double getCourse() {
        return this.course;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final DataCollectionState getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state.hashCode() + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.course, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.speed, (this.coordinate.hashCode() + (this.acceleration.hashCode() * 31)) * 31, 31), 31);
    }

    public String toString() {
        Acceleration acceleration = this.acceleration;
        Coordinate coordinate = this.coordinate;
        double d2 = this.speed;
        double d3 = this.course;
        DataCollectionState dataCollectionState = this.state;
        StringBuilder sb = new StringBuilder("IMUStatus(acceleration=");
        sb.append(acceleration);
        sb.append(", coordinate=");
        sb.append(coordinate);
        sb.append(", speed=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", course=", ", state=", sb);
        sb.append(dataCollectionState);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
