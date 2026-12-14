package com.amazon.rabbit.android.eis;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BatteryMetric.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b/\u0010\u001bJ\u0012\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b1\u0010\u001eJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u009c\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010?\u001a\u00020@HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b$\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b%\u0010\u001bR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001eR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b'\u0010\u001e¨\u0006A"}, d2 = {"Lcom/amazon/rabbit/android/eis/BatteryMetric;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "isCharging", "", "batteryLevel", "", "batteryChargeCounter", "batteryEnergyCounter", "batteryChargingTime", "batteryDischargingTime", "batteryLevelDeltaCharging", "batteryLevelDeltaDischarging", "batteryChargeCounterDeltaCharging", "batteryChargeCounterDeltaDischarging", "batteryEnergyCounterDeltaCharging", "batteryEnergyCounterDeltaDischarging", "<init>", "(JZILjava/lang/Integer;Ljava/lang/Long;JJIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getTimestamp$app_StandaloneDefaultPermProdRelease", "()J", "isCharging$app_StandaloneDefaultPermProdRelease", "()Z", "getBatteryLevel$app_StandaloneDefaultPermProdRelease", "()I", "getBatteryChargeCounter$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBatteryEnergyCounter$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBatteryChargingTime", "getBatteryDischargingTime", "getBatteryLevelDeltaCharging", "getBatteryLevelDeltaDischarging", "getBatteryChargeCounterDeltaCharging", "getBatteryChargeCounterDeltaDischarging", "getBatteryEnergyCounterDeltaCharging", "getBatteryEnergyCounterDeltaDischarging", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "component4", "component4$app_StandaloneDefaultPermProdRelease", "component5", "component5$app_StandaloneDefaultPermProdRelease", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JZILjava/lang/Integer;Ljava/lang/Long;JJIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/amazon/rabbit/android/eis/BatteryMetric;", "equals", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BatteryMetric {
    public static final int $stable = 0;
    private final Integer batteryChargeCounter;
    private final Integer batteryChargeCounterDeltaCharging;
    private final Integer batteryChargeCounterDeltaDischarging;
    private final long batteryChargingTime;
    private final long batteryDischargingTime;
    private final Long batteryEnergyCounter;
    private final Long batteryEnergyCounterDeltaCharging;
    private final Long batteryEnergyCounterDeltaDischarging;
    private final int batteryLevel;
    private final int batteryLevelDeltaCharging;
    private final int batteryLevelDeltaDischarging;
    private final boolean isCharging;
    private final long timestamp;

    public BatteryMetric(long j2, boolean z2, int i2, Integer num, Long l2, long j3, long j4, int i3, int i4, Integer num2, Integer num3, Long l3, Long l4) {
        this.timestamp = j2;
        this.isCharging = z2;
        this.batteryLevel = i2;
        this.batteryChargeCounter = num;
        this.batteryEnergyCounter = l2;
        this.batteryChargingTime = j3;
        this.batteryDischargingTime = j4;
        this.batteryLevelDeltaCharging = i3;
        this.batteryLevelDeltaDischarging = i4;
        this.batteryChargeCounterDeltaCharging = num2;
        this.batteryChargeCounterDeltaDischarging = num3;
        this.batteryEnergyCounterDeltaCharging = l3;
        this.batteryEnergyCounterDeltaDischarging = l4;
    }

    public /* synthetic */ BatteryMetric(long j2, boolean z2, int i2, Integer num, Long l2, long j3, long j4, int i3, int i4, Integer num2, Integer num3, Long l3, Long l4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, z2, i2, num, l2, (i5 & 32) != 0 ? 0L : j3, (i5 & 64) != 0 ? 0L : j4, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? 0 : i4, (i5 & 512) != 0 ? 0 : num2, (i5 & 1024) != 0 ? 0 : num3, (i5 & 2048) != 0 ? 0L : l3, (i5 & 4096) != 0 ? 0L : l4);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getBatteryChargeCounterDeltaCharging() {
        return this.batteryChargeCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getBatteryChargeCounterDeltaDischarging() {
        return this.batteryChargeCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getBatteryEnergyCounterDeltaCharging() {
        return this.batteryEnergyCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getBatteryEnergyCounterDeltaDischarging() {
        return this.batteryEnergyCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final boolean getIsCharging() {
        return this.isCharging;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    /* JADX INFO: renamed from: component4$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final Integer getBatteryChargeCounter() {
        return this.batteryChargeCounter;
    }

    /* JADX INFO: renamed from: component5$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final Long getBatteryEnergyCounter() {
        return this.batteryEnergyCounter;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getBatteryChargingTime() {
        return this.batteryChargingTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getBatteryDischargingTime() {
        return this.batteryDischargingTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBatteryLevelDeltaCharging() {
        return this.batteryLevelDeltaCharging;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getBatteryLevelDeltaDischarging() {
        return this.batteryLevelDeltaDischarging;
    }

    public final BatteryMetric copy(long timestamp, boolean isCharging, int batteryLevel, Integer batteryChargeCounter, Long batteryEnergyCounter, long batteryChargingTime, long batteryDischargingTime, int batteryLevelDeltaCharging, int batteryLevelDeltaDischarging, Integer batteryChargeCounterDeltaCharging, Integer batteryChargeCounterDeltaDischarging, Long batteryEnergyCounterDeltaCharging, Long batteryEnergyCounterDeltaDischarging) {
        return new BatteryMetric(timestamp, isCharging, batteryLevel, batteryChargeCounter, batteryEnergyCounter, batteryChargingTime, batteryDischargingTime, batteryLevelDeltaCharging, batteryLevelDeltaDischarging, batteryChargeCounterDeltaCharging, batteryChargeCounterDeltaDischarging, batteryEnergyCounterDeltaCharging, batteryEnergyCounterDeltaDischarging);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryMetric)) {
            return false;
        }
        BatteryMetric batteryMetric = (BatteryMetric) other;
        return this.timestamp == batteryMetric.timestamp && this.isCharging == batteryMetric.isCharging && this.batteryLevel == batteryMetric.batteryLevel && Intrinsics.areEqual(this.batteryChargeCounter, batteryMetric.batteryChargeCounter) && Intrinsics.areEqual(this.batteryEnergyCounter, batteryMetric.batteryEnergyCounter) && this.batteryChargingTime == batteryMetric.batteryChargingTime && this.batteryDischargingTime == batteryMetric.batteryDischargingTime && this.batteryLevelDeltaCharging == batteryMetric.batteryLevelDeltaCharging && this.batteryLevelDeltaDischarging == batteryMetric.batteryLevelDeltaDischarging && Intrinsics.areEqual(this.batteryChargeCounterDeltaCharging, batteryMetric.batteryChargeCounterDeltaCharging) && Intrinsics.areEqual(this.batteryChargeCounterDeltaDischarging, batteryMetric.batteryChargeCounterDeltaDischarging) && Intrinsics.areEqual(this.batteryEnergyCounterDeltaCharging, batteryMetric.batteryEnergyCounterDeltaCharging) && Intrinsics.areEqual(this.batteryEnergyCounterDeltaDischarging, batteryMetric.batteryEnergyCounterDeltaDischarging);
    }

    public final Integer getBatteryChargeCounter$app_StandaloneDefaultPermProdRelease() {
        return this.batteryChargeCounter;
    }

    public final Integer getBatteryChargeCounterDeltaCharging() {
        return this.batteryChargeCounterDeltaCharging;
    }

    public final Integer getBatteryChargeCounterDeltaDischarging() {
        return this.batteryChargeCounterDeltaDischarging;
    }

    public final long getBatteryChargingTime() {
        return this.batteryChargingTime;
    }

    public final long getBatteryDischargingTime() {
        return this.batteryDischargingTime;
    }

    public final Long getBatteryEnergyCounter$app_StandaloneDefaultPermProdRelease() {
        return this.batteryEnergyCounter;
    }

    public final Long getBatteryEnergyCounterDeltaCharging() {
        return this.batteryEnergyCounterDeltaCharging;
    }

    public final Long getBatteryEnergyCounterDeltaDischarging() {
        return this.batteryEnergyCounterDeltaDischarging;
    }

    public final int getBatteryLevel$app_StandaloneDefaultPermProdRelease() {
        return this.batteryLevel;
    }

    public final int getBatteryLevelDeltaCharging() {
        return this.batteryLevelDeltaCharging;
    }

    public final int getBatteryLevelDeltaDischarging() {
        return this.batteryLevelDeltaDischarging;
    }

    public final long getTimestamp$app_StandaloneDefaultPermProdRelease() {
        return this.timestamp;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.batteryLevel, J$$ExternalSyntheticOutline0.m(Long.hashCode(this.timestamp) * 31, 31, this.isCharging), 31);
        Integer num = this.batteryChargeCounter;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.batteryEnergyCounter;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.batteryLevelDeltaDischarging, F$$ExternalSyntheticOutline0.m(this.batteryLevelDeltaCharging, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.batteryChargingTime), 31, this.batteryDischargingTime), 31), 31);
        Integer num2 = this.batteryChargeCounterDeltaCharging;
        int iHashCode2 = (iM2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.batteryChargeCounterDeltaDischarging;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l3 = this.batteryEnergyCounterDeltaCharging;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.batteryEnergyCounterDeltaDischarging;
        return iHashCode4 + (l4 != null ? l4.hashCode() : 0);
    }

    public final boolean isCharging$app_StandaloneDefaultPermProdRelease() {
        return this.isCharging;
    }

    public String toString() {
        long j2 = this.timestamp;
        boolean z2 = this.isCharging;
        int i2 = this.batteryLevel;
        Integer num = this.batteryChargeCounter;
        Long l2 = this.batteryEnergyCounter;
        long j3 = this.batteryChargingTime;
        long j4 = this.batteryDischargingTime;
        int i3 = this.batteryLevelDeltaCharging;
        int i4 = this.batteryLevelDeltaDischarging;
        Integer num2 = this.batteryChargeCounterDeltaCharging;
        Integer num3 = this.batteryChargeCounterDeltaDischarging;
        Long l3 = this.batteryEnergyCounterDeltaCharging;
        Long l4 = this.batteryEnergyCounterDeltaDischarging;
        StringBuilder sb = new StringBuilder("BatteryMetric(timestamp=");
        sb.append(j2);
        sb.append(", isCharging=");
        sb.append(z2);
        sb.append(", batteryLevel=");
        sb.append(i2);
        sb.append(", batteryChargeCounter=");
        sb.append(num);
        sb.append(", batteryEnergyCounter=");
        sb.append(l2);
        sb.append(", batteryChargingTime=");
        sb.append(j3);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j4, ", batteryDischargingTime=", ", batteryLevelDeltaCharging=", sb);
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", batteryLevelDeltaDischarging=", ", batteryChargeCounterDeltaCharging=", sb);
        Util$$ExternalSyntheticOutline0.m(sb, num2, ", batteryChargeCounterDeltaDischarging=", num3, ", batteryEnergyCounterDeltaCharging=");
        sb.append(l3);
        sb.append(", batteryEnergyCounterDeltaDischarging=");
        sb.append(l4);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
