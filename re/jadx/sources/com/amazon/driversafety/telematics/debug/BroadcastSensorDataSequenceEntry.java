package com.amazon.driversafety.telematics.debug;

import a.F$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BroadcastSensorDataRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010&\u001a\u00020\tHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJh\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\tHÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001f¨\u00062"}, d2 = {"Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;", "", "sensorData", "Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;", "positionData", "Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;", "delay", "", "repeat", "", "speed", "", AttestationMetricValue.FLOW_RESET, "", "onlySpeed", "resetSpeed", "<init>", "(Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;Ljava/lang/Long;ILjava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getSensorData", "()Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;", "getPositionData", "()Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;", "getDelay", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRepeat", "()I", "getSpeed", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReset", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOnlySpeed", "getResetSpeed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;Lcom/amazon/driversafety/telematics/debug/PositionDataSequenceEntry;Ljava/lang/Long;ILjava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/amazon/driversafety/telematics/debug/BroadcastSensorDataSequenceEntry;", "equals", "other", "hashCode", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BroadcastSensorDataSequenceEntry {
    private final Long delay;
    private final Boolean onlySpeed;
    private final PositionDataSequenceEntry positionData;
    private final int repeat;
    private final Boolean reset;
    private final Boolean resetSpeed;
    private final SensorDataSequenceEntry sensorData;
    private final Double speed;

    public BroadcastSensorDataSequenceEntry(SensorDataSequenceEntry sensorData, PositionDataSequenceEntry positionData, Long l2, int i2, Double d2, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(sensorData, "sensorData");
        Intrinsics.checkNotNullParameter(positionData, "positionData");
        this.sensorData = sensorData;
        this.positionData = positionData;
        this.delay = l2;
        this.repeat = i2;
        this.speed = d2;
        this.reset = bool;
        this.onlySpeed = bool2;
        this.resetSpeed = bool3;
    }

    public static /* synthetic */ BroadcastSensorDataSequenceEntry copy$default(BroadcastSensorDataSequenceEntry broadcastSensorDataSequenceEntry, SensorDataSequenceEntry sensorDataSequenceEntry, PositionDataSequenceEntry positionDataSequenceEntry, Long l2, int i2, Double d2, Boolean bool, Boolean bool2, Boolean bool3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            sensorDataSequenceEntry = broadcastSensorDataSequenceEntry.sensorData;
        }
        if ((i3 & 2) != 0) {
            positionDataSequenceEntry = broadcastSensorDataSequenceEntry.positionData;
        }
        if ((i3 & 4) != 0) {
            l2 = broadcastSensorDataSequenceEntry.delay;
        }
        if ((i3 & 8) != 0) {
            i2 = broadcastSensorDataSequenceEntry.repeat;
        }
        if ((i3 & 16) != 0) {
            d2 = broadcastSensorDataSequenceEntry.speed;
        }
        if ((i3 & 32) != 0) {
            bool = broadcastSensorDataSequenceEntry.reset;
        }
        if ((i3 & 64) != 0) {
            bool2 = broadcastSensorDataSequenceEntry.onlySpeed;
        }
        if ((i3 & 128) != 0) {
            bool3 = broadcastSensorDataSequenceEntry.resetSpeed;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        Double d3 = d2;
        Boolean bool6 = bool;
        return broadcastSensorDataSequenceEntry.copy(sensorDataSequenceEntry, positionDataSequenceEntry, l2, i2, d3, bool6, bool4, bool5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SensorDataSequenceEntry getSensorData() {
        return this.sensorData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PositionDataSequenceEntry getPositionData() {
        return this.positionData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDelay() {
        return this.delay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRepeat() {
        return this.repeat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getReset() {
        return this.reset;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getOnlySpeed() {
        return this.onlySpeed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getResetSpeed() {
        return this.resetSpeed;
    }

    public final BroadcastSensorDataSequenceEntry copy(SensorDataSequenceEntry sensorData, PositionDataSequenceEntry positionData, Long delay, int repeat, Double speed, Boolean reset, Boolean onlySpeed, Boolean resetSpeed) {
        Intrinsics.checkNotNullParameter(sensorData, "sensorData");
        Intrinsics.checkNotNullParameter(positionData, "positionData");
        return new BroadcastSensorDataSequenceEntry(sensorData, positionData, delay, repeat, speed, reset, onlySpeed, resetSpeed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BroadcastSensorDataSequenceEntry)) {
            return false;
        }
        BroadcastSensorDataSequenceEntry broadcastSensorDataSequenceEntry = (BroadcastSensorDataSequenceEntry) other;
        return Intrinsics.areEqual(this.sensorData, broadcastSensorDataSequenceEntry.sensorData) && Intrinsics.areEqual(this.positionData, broadcastSensorDataSequenceEntry.positionData) && Intrinsics.areEqual(this.delay, broadcastSensorDataSequenceEntry.delay) && this.repeat == broadcastSensorDataSequenceEntry.repeat && Intrinsics.areEqual((Object) this.speed, (Object) broadcastSensorDataSequenceEntry.speed) && Intrinsics.areEqual(this.reset, broadcastSensorDataSequenceEntry.reset) && Intrinsics.areEqual(this.onlySpeed, broadcastSensorDataSequenceEntry.onlySpeed) && Intrinsics.areEqual(this.resetSpeed, broadcastSensorDataSequenceEntry.resetSpeed);
    }

    public final Long getDelay() {
        return this.delay;
    }

    public final Boolean getOnlySpeed() {
        return this.onlySpeed;
    }

    public final PositionDataSequenceEntry getPositionData() {
        return this.positionData;
    }

    public final int getRepeat() {
        return this.repeat;
    }

    public final Boolean getReset() {
        return this.reset;
    }

    public final Boolean getResetSpeed() {
        return this.resetSpeed;
    }

    public final SensorDataSequenceEntry getSensorData() {
        return this.sensorData;
    }

    public final Double getSpeed() {
        return this.speed;
    }

    public int hashCode() {
        int iHashCode = (this.positionData.hashCode() + (this.sensorData.hashCode() * 31)) * 31;
        Long l2 = this.delay;
        int iM = F$$ExternalSyntheticOutline0.m(this.repeat, (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31);
        Double d2 = this.speed;
        int iHashCode2 = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool = this.reset;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.onlySpeed;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.resetSpeed;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "BroadcastSensorDataSequenceEntry(sensorData=" + this.sensorData + ", positionData=" + this.positionData + ", delay=" + this.delay + ", repeat=" + this.repeat + ", speed=" + this.speed + ", reset=" + this.reset + ", onlySpeed=" + this.onlySpeed + ", resetSpeed=" + this.resetSpeed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
