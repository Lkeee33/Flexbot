package com.amazon.kirchhoff.core;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006%"}, d2 = {"Lcom/amazon/kirchhoff/core/QuaternionData;", "", "type", "Lcom/amazon/kirchhoff/core/SensorDataType;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "x", "", "y", "z", "w", "<init>", "(Lcom/amazon/kirchhoff/core/SensorDataType;JFFFF)V", "getType", "()Lcom/amazon/kirchhoff/core/SensorDataType;", "getTimestamp", "()J", "getX", "()F", "getY", "getZ", "getW", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuaternionData {
    private final long timestamp;
    private final SensorDataType type;
    private final float w;
    private final float x;
    private final float y;
    private final float z;

    public QuaternionData(SensorDataType type, long j2, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.timestamp = j2;
        this.x = f2;
        this.y = f3;
        this.z = f4;
        this.w = f5;
    }

    public static /* synthetic */ QuaternionData copy$default(QuaternionData quaternionData, SensorDataType sensorDataType, long j2, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sensorDataType = quaternionData.type;
        }
        if ((i2 & 2) != 0) {
            j2 = quaternionData.timestamp;
        }
        if ((i2 & 4) != 0) {
            f2 = quaternionData.x;
        }
        if ((i2 & 8) != 0) {
            f3 = quaternionData.y;
        }
        if ((i2 & 16) != 0) {
            f4 = quaternionData.z;
        }
        if ((i2 & 32) != 0) {
            f5 = quaternionData.w;
        }
        return quaternionData.copy(sensorDataType, j2, f2, f3, f4, f5);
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
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getW() {
        return this.w;
    }

    public final QuaternionData copy(SensorDataType type, long timestamp, float x2, float y2, float z2, float w2) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new QuaternionData(type, timestamp, x2, y2, z2, w2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuaternionData)) {
            return false;
        }
        QuaternionData quaternionData = (QuaternionData) other;
        return this.type == quaternionData.type && this.timestamp == quaternionData.timestamp && Float.compare(this.x, quaternionData.x) == 0 && Float.compare(this.y, quaternionData.y) == 0 && Float.compare(this.z, quaternionData.z) == 0 && Float.compare(this.w, quaternionData.w) == 0;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final SensorDataType getType() {
        return this.type;
    }

    public final float getW() {
        return this.w;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        return Float.hashCode(this.w) + MetricSchema$$ExternalSyntheticOutline1.m(this.z, MetricSchema$$ExternalSyntheticOutline1.m(this.y, MetricSchema$$ExternalSyntheticOutline1.m(this.x, F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.timestamp), 31), 31), 31);
    }

    public String toString() {
        return "QuaternionData(type=" + this.type + ", timestamp=" + this.timestamp + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", w=" + this.w + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
