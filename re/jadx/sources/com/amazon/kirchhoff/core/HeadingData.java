package com.amazon.kirchhoff.core;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/kirchhoff/core/HeadingData;", "", "type", "Lcom/amazon/kirchhoff/core/SensorDataType;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "magneticHeading", "", "trueHeading", "<init>", "(Lcom/amazon/kirchhoff/core/SensorDataType;JFF)V", "getType", "()Lcom/amazon/kirchhoff/core/SensorDataType;", "getTimestamp", "()J", "getMagneticHeading", "()F", "getTrueHeading", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeadingData {
    private final float magneticHeading;
    private final long timestamp;
    private final float trueHeading;
    private final SensorDataType type;

    public HeadingData(SensorDataType type, long j2, float f2, float f3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.timestamp = j2;
        this.magneticHeading = f2;
        this.trueHeading = f3;
    }

    public static /* synthetic */ HeadingData copy$default(HeadingData headingData, SensorDataType sensorDataType, long j2, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sensorDataType = headingData.type;
        }
        if ((i2 & 2) != 0) {
            j2 = headingData.timestamp;
        }
        if ((i2 & 4) != 0) {
            f2 = headingData.magneticHeading;
        }
        if ((i2 & 8) != 0) {
            f3 = headingData.trueHeading;
        }
        return headingData.copy(sensorDataType, j2, f2, f3);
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
    public final float getMagneticHeading() {
        return this.magneticHeading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTrueHeading() {
        return this.trueHeading;
    }

    public final HeadingData copy(SensorDataType type, long timestamp, float magneticHeading, float trueHeading) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new HeadingData(type, timestamp, magneticHeading, trueHeading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeadingData)) {
            return false;
        }
        HeadingData headingData = (HeadingData) other;
        return this.type == headingData.type && this.timestamp == headingData.timestamp && Float.compare(this.magneticHeading, headingData.magneticHeading) == 0 && Float.compare(this.trueHeading, headingData.trueHeading) == 0;
    }

    public final float getMagneticHeading() {
        return this.magneticHeading;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getTrueHeading() {
        return this.trueHeading;
    }

    public final SensorDataType getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.hashCode(this.trueHeading) + MetricSchema$$ExternalSyntheticOutline1.m(this.magneticHeading, F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.timestamp), 31);
    }

    public String toString() {
        return "HeadingData(type=" + this.type + ", timestamp=" + this.timestamp + ", magneticHeading=" + this.magneticHeading + ", trueHeading=" + this.trueHeading + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
