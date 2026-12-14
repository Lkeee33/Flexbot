package com.amazon.driversafety.telematics.debug;

import androidx.core.location.LocationCompat;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BroadcastSensorDataRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006$"}, d2 = {"Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;", "", "positionCoord", "", "", "positionAccuracy", "speed", LocationCompat.EXTRA_SPEED_ACCURACY, "course", "courseAccuracy", "<init>", "([Ljava/lang/Double;[Ljava/lang/Double;DDDD)V", "getPositionCoord", "()[Ljava/lang/Double;", "[Ljava/lang/Double;", "getPositionAccuracy", "getSpeed", "()D", "getSpeedAccuracy", "getCourse", "getCourseAccuracy", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "([Ljava/lang/Double;[Ljava/lang/Double;DDDD)Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PositionDataSequenceEntry {
    private final double course;
    private final double courseAccuracy;
    private final Double[] positionAccuracy;
    private final Double[] positionCoord;
    private final double speed;
    private final double speedAccuracy;

    public PositionDataSequenceEntry(Double[] positionCoord, Double[] positionAccuracy, double d2, double d3, double d4, double d5) {
        Intrinsics.checkNotNullParameter(positionCoord, "positionCoord");
        Intrinsics.checkNotNullParameter(positionAccuracy, "positionAccuracy");
        this.positionCoord = positionCoord;
        this.positionAccuracy = positionAccuracy;
        this.speed = d2;
        this.speedAccuracy = d3;
        this.course = d4;
        this.courseAccuracy = d5;
    }

    public static /* synthetic */ PositionDataSequenceEntry copy$default(PositionDataSequenceEntry positionDataSequenceEntry, Double[] dArr, Double[] dArr2, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dArr = positionDataSequenceEntry.positionCoord;
        }
        if ((i2 & 2) != 0) {
            dArr2 = positionDataSequenceEntry.positionAccuracy;
        }
        if ((i2 & 4) != 0) {
            d2 = positionDataSequenceEntry.speed;
        }
        if ((i2 & 8) != 0) {
            d3 = positionDataSequenceEntry.speedAccuracy;
        }
        if ((i2 & 16) != 0) {
            d4 = positionDataSequenceEntry.course;
        }
        if ((i2 & 32) != 0) {
            d5 = positionDataSequenceEntry.courseAccuracy;
        }
        double d6 = d5;
        double d7 = d4;
        double d8 = d3;
        return positionDataSequenceEntry.copy(dArr, dArr2, d2, d8, d7, d6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double[] getPositionCoord() {
        return this.positionCoord;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double[] getPositionAccuracy() {
        return this.positionAccuracy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getCourse() {
        return this.course;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getCourseAccuracy() {
        return this.courseAccuracy;
    }

    public final PositionDataSequenceEntry copy(Double[] positionCoord, Double[] positionAccuracy, double speed, double speedAccuracy, double course, double courseAccuracy) {
        Intrinsics.checkNotNullParameter(positionCoord, "positionCoord");
        Intrinsics.checkNotNullParameter(positionAccuracy, "positionAccuracy");
        return new PositionDataSequenceEntry(positionCoord, positionAccuracy, speed, speedAccuracy, course, courseAccuracy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PositionDataSequenceEntry)) {
            return false;
        }
        PositionDataSequenceEntry positionDataSequenceEntry = (PositionDataSequenceEntry) other;
        return Intrinsics.areEqual(this.positionCoord, positionDataSequenceEntry.positionCoord) && Intrinsics.areEqual(this.positionAccuracy, positionDataSequenceEntry.positionAccuracy) && Double.compare(this.speed, positionDataSequenceEntry.speed) == 0 && Double.compare(this.speedAccuracy, positionDataSequenceEntry.speedAccuracy) == 0 && Double.compare(this.course, positionDataSequenceEntry.course) == 0 && Double.compare(this.courseAccuracy, positionDataSequenceEntry.courseAccuracy) == 0;
    }

    public final double getCourse() {
        return this.course;
    }

    public final double getCourseAccuracy() {
        return this.courseAccuracy;
    }

    public final Double[] getPositionAccuracy() {
        return this.positionAccuracy;
    }

    public final Double[] getPositionCoord() {
        return this.positionCoord;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final double getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    public int hashCode() {
        return Double.hashCode(this.courseAccuracy) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.course, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.speedAccuracy, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.speed, ((Arrays.hashCode(this.positionCoord) * 31) + Arrays.hashCode(this.positionAccuracy)) * 31, 31), 31), 31);
    }

    public String toString() {
        String string = Arrays.toString(this.positionCoord);
        String string2 = Arrays.toString(this.positionAccuracy);
        double d2 = this.speed;
        double d3 = this.speedAccuracy;
        double d4 = this.course;
        double d5 = this.courseAccuracy;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PositionDataSequenceEntry(positionCoord=", string, ", positionAccuracy=", string2, ", speed=");
        sbM.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", speedAccuracy=", ", course=", sbM);
        sbM.append(d4);
        return Geocode$$ExternalSyntheticOutline0.m(d5, ", courseAccuracy=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
