package com.amazon.rabbit.android.eis;

import kotlin.Metadata;

/* JADX INFO: compiled from: BatteryMetric.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0000\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0080\u0002\u001a\u001b\u0010\u000b\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0080\u0002¨\u0006\f"}, d2 = {"nullableSubtract", "", "a", "b", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "(Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/Long;", "nullableAdd", "minus", "Lcom/amazon/rabbit/android/eis/BatteryMetric;", "other", "plus", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BatteryMetricKt {
    public static final BatteryMetric minus(BatteryMetric batteryMetric, BatteryMetric batteryMetric2) {
        if (batteryMetric != null) {
            return batteryMetric.copy((31 & 1) != 0 ? batteryMetric.timestamp : 0L, (31 & 2) != 0 ? batteryMetric.isCharging : false, (31 & 4) != 0 ? batteryMetric.batteryLevel : 0, (31 & 8) != 0 ? batteryMetric.batteryChargeCounter : null, (31 & 16) != 0 ? batteryMetric.batteryEnergyCounter : null, (31 & 32) != 0 ? batteryMetric.batteryChargingTime : batteryMetric.getBatteryChargingTime() - (batteryMetric2 != null ? batteryMetric2.getBatteryChargingTime() : 0L), (31 & 64) != 0 ? batteryMetric.batteryDischargingTime : batteryMetric.getBatteryDischargingTime() - (batteryMetric2 != null ? batteryMetric2.getBatteryDischargingTime() : 0L), (31 & 128) != 0 ? batteryMetric.batteryLevelDeltaCharging : batteryMetric.getBatteryLevelDeltaCharging() - (batteryMetric2 != null ? batteryMetric2.getBatteryLevelDeltaCharging() : 0), (31 & 256) != 0 ? batteryMetric.batteryLevelDeltaDischarging : batteryMetric.getBatteryLevelDeltaDischarging() - (batteryMetric2 != null ? batteryMetric2.getBatteryLevelDeltaDischarging() : 0), (31 & 512) != 0 ? batteryMetric.batteryChargeCounterDeltaCharging : nullableSubtract(batteryMetric.getBatteryChargeCounterDeltaCharging(), batteryMetric2 != null ? batteryMetric2.getBatteryChargeCounterDeltaCharging() : null), (31 & 1024) != 0 ? batteryMetric.batteryChargeCounterDeltaDischarging : nullableSubtract(batteryMetric.getBatteryChargeCounterDeltaDischarging(), batteryMetric2 != null ? batteryMetric2.getBatteryChargeCounterDeltaDischarging() : null), (31 & 2048) != 0 ? batteryMetric.batteryEnergyCounterDeltaCharging : nullableSubtract(batteryMetric.getBatteryEnergyCounterDeltaCharging(), batteryMetric2 != null ? batteryMetric2.getBatteryEnergyCounterDeltaCharging() : null), (31 & 4096) != 0 ? batteryMetric.batteryEnergyCounterDeltaDischarging : nullableSubtract(batteryMetric.getBatteryEnergyCounterDeltaDischarging(), batteryMetric2 != null ? batteryMetric2.getBatteryEnergyCounterDeltaDischarging() : null));
        }
        return null;
    }

    private static final Integer nullableAdd(Integer num, Integer num2) {
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() + (num2 != null ? num2.intValue() : 0));
    }

    private static final Long nullableAdd(Long l2, Long l3) {
        if (l2 == null) {
            return null;
        }
        return Long.valueOf(l2.longValue() + (l3 != null ? l3.longValue() : 0L));
    }

    private static final Integer nullableSubtract(Integer num, Integer num2) {
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() - (num2 != null ? num2.intValue() : 0));
    }

    private static final Long nullableSubtract(Long l2, Long l3) {
        if (l2 == null) {
            return null;
        }
        return Long.valueOf(l2.longValue() - (l3 != null ? l3.longValue() : 0L));
    }

    public static final BatteryMetric plus(BatteryMetric batteryMetric, BatteryMetric batteryMetric2) {
        if (batteryMetric != null) {
            return batteryMetric.copy((31 & 1) != 0 ? batteryMetric.timestamp : 0L, (31 & 2) != 0 ? batteryMetric.isCharging : false, (31 & 4) != 0 ? batteryMetric.batteryLevel : 0, (31 & 8) != 0 ? batteryMetric.batteryChargeCounter : null, (31 & 16) != 0 ? batteryMetric.batteryEnergyCounter : null, (31 & 32) != 0 ? batteryMetric.batteryChargingTime : batteryMetric.getBatteryChargingTime() + (batteryMetric2 != null ? batteryMetric2.getBatteryChargingTime() : 0L), (31 & 64) != 0 ? batteryMetric.batteryDischargingTime : batteryMetric.getBatteryDischargingTime() + (batteryMetric2 != null ? batteryMetric2.getBatteryDischargingTime() : 0L), (31 & 128) != 0 ? batteryMetric.batteryLevelDeltaCharging : batteryMetric.getBatteryLevelDeltaCharging() + (batteryMetric2 != null ? batteryMetric2.getBatteryLevelDeltaCharging() : 0), (31 & 256) != 0 ? batteryMetric.batteryLevelDeltaDischarging : batteryMetric.getBatteryLevelDeltaDischarging() + (batteryMetric2 != null ? batteryMetric2.getBatteryLevelDeltaDischarging() : 0), (31 & 512) != 0 ? batteryMetric.batteryChargeCounterDeltaCharging : nullableAdd(batteryMetric.getBatteryChargeCounterDeltaCharging(), batteryMetric2 != null ? batteryMetric2.getBatteryChargeCounterDeltaCharging() : null), (31 & 1024) != 0 ? batteryMetric.batteryChargeCounterDeltaDischarging : nullableAdd(batteryMetric.getBatteryChargeCounterDeltaDischarging(), batteryMetric2 != null ? batteryMetric2.getBatteryChargeCounterDeltaDischarging() : null), (31 & 2048) != 0 ? batteryMetric.batteryEnergyCounterDeltaCharging : nullableAdd(batteryMetric.getBatteryEnergyCounterDeltaCharging(), batteryMetric2 != null ? batteryMetric2.getBatteryEnergyCounterDeltaCharging() : null), (31 & 4096) != 0 ? batteryMetric.batteryEnergyCounterDeltaDischarging : nullableAdd(batteryMetric.getBatteryEnergyCounterDeltaDischarging(), batteryMetric2 != null ? batteryMetric2.getBatteryEnergyCounterDeltaDischarging() : null));
        }
        return null;
    }
}
