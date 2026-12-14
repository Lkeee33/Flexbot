package com.amazon.rabbit.android.eis;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityEnergyMetric.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u00107\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000108j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0001`9J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0017\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018HÆ\u0003J\u0017\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018HÆ\u0003J¢\u0002\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00182\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010PJ\u0014\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010T\u001a\u00020\tHÖ\u0081\u0004J\n\u0010U\u001a\u00020\u0019HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b#\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b(\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b)\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b*\u0010%R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b+\u0010%R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b,\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b-\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b.\u0010\u001eR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b/\u0010\u001eR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b0\u0010%R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b1\u0010%R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b2\u0010\u001eR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b3\u0010\u001eR\u001f\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u001f\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b6\u00105¨\u0006V"}, d2 = {"Lcom/amazon/rabbit/android/eis/ActivityEnergyMetric;", "", "backgroundDuration", "", "resumedDuration", "totalDuration", "resumedBatteryChargingTime", "resumedBatteryDischargingTime", "resumedBatteryLevelDeltaCharging", "", "resumedBatteryLevelDeltaDischarging", "totalBatteryChargingTime", "totalBatteryDischargingTime", "totalBatteryLevelDeltaCharging", "totalBatteryLevelDeltaDischarging", "resumeBatteryChargeCounterDeltaCharging", "resumeBatteryChargeCounterDeltaDischarging", "resumeBatteryEnergyCounterDeltaCharging", "resumeBatteryEnergyCounterDeltaDischarging", "totalBatteryChargeCounterDeltaCharging", "totalBatteryChargeCounterDeltaDischarging", "totalBatteryEnergyCounterDeltaCharging", "totalBatteryEnergyCounterDeltaDischarging", "resumedEnergyConsumption", "", "", "totalEnergyConsumption", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;)V", "getBackgroundDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResumedDuration", "getTotalDuration", "getResumedBatteryChargingTime", "getResumedBatteryDischargingTime", "getResumedBatteryLevelDeltaCharging", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResumedBatteryLevelDeltaDischarging", "getTotalBatteryChargingTime", "getTotalBatteryDischargingTime", "getTotalBatteryLevelDeltaCharging", "getTotalBatteryLevelDeltaDischarging", "getResumeBatteryChargeCounterDeltaCharging", "getResumeBatteryChargeCounterDeltaDischarging", "getResumeBatteryEnergyCounterDeltaCharging", "getResumeBatteryEnergyCounterDeltaDischarging", "getTotalBatteryChargeCounterDeltaCharging", "getTotalBatteryChargeCounterDeltaDischarging", "getTotalBatteryEnergyCounterDeltaCharging", "getTotalBatteryEnergyCounterDeltaDischarging", "getResumedEnergyConsumption", "()Ljava/util/Map;", "getTotalEnergyConsumption", "toAttributesMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;)Lcom/amazon/rabbit/android/eis/ActivityEnergyMetric;", "equals", "", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivityEnergyMetric {
    public static final int $stable = 8;
    private final Long backgroundDuration;
    private final Integer resumeBatteryChargeCounterDeltaCharging;
    private final Integer resumeBatteryChargeCounterDeltaDischarging;
    private final Long resumeBatteryEnergyCounterDeltaCharging;
    private final Long resumeBatteryEnergyCounterDeltaDischarging;
    private final Long resumedBatteryChargingTime;
    private final Long resumedBatteryDischargingTime;
    private final Integer resumedBatteryLevelDeltaCharging;
    private final Integer resumedBatteryLevelDeltaDischarging;
    private final Long resumedDuration;
    private final Map<String, Long> resumedEnergyConsumption;
    private final Integer totalBatteryChargeCounterDeltaCharging;
    private final Integer totalBatteryChargeCounterDeltaDischarging;
    private final Long totalBatteryChargingTime;
    private final Long totalBatteryDischargingTime;
    private final Long totalBatteryEnergyCounterDeltaCharging;
    private final Long totalBatteryEnergyCounterDeltaDischarging;
    private final Integer totalBatteryLevelDeltaCharging;
    private final Integer totalBatteryLevelDeltaDischarging;
    private final Long totalDuration;
    private final Map<String, Long> totalEnergyConsumption;

    public ActivityEnergyMetric() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public ActivityEnergyMetric(Long l2, Long l3, Long l4, Long l5, Long l6, Integer num, Integer num2, Long l7, Long l8, Integer num3, Integer num4, Integer num5, Integer num6, Long l9, Long l10, Integer num7, Integer num8, Long l11, Long l12, Map<String, Long> map, Map<String, Long> map2) {
        this.backgroundDuration = l2;
        this.resumedDuration = l3;
        this.totalDuration = l4;
        this.resumedBatteryChargingTime = l5;
        this.resumedBatteryDischargingTime = l6;
        this.resumedBatteryLevelDeltaCharging = num;
        this.resumedBatteryLevelDeltaDischarging = num2;
        this.totalBatteryChargingTime = l7;
        this.totalBatteryDischargingTime = l8;
        this.totalBatteryLevelDeltaCharging = num3;
        this.totalBatteryLevelDeltaDischarging = num4;
        this.resumeBatteryChargeCounterDeltaCharging = num5;
        this.resumeBatteryChargeCounterDeltaDischarging = num6;
        this.resumeBatteryEnergyCounterDeltaCharging = l9;
        this.resumeBatteryEnergyCounterDeltaDischarging = l10;
        this.totalBatteryChargeCounterDeltaCharging = num7;
        this.totalBatteryChargeCounterDeltaDischarging = num8;
        this.totalBatteryEnergyCounterDeltaCharging = l11;
        this.totalBatteryEnergyCounterDeltaDischarging = l12;
        this.resumedEnergyConsumption = map;
        this.totalEnergyConsumption = map2;
    }

    public /* synthetic */ ActivityEnergyMetric(Long l2, Long l3, Long l4, Long l5, Long l6, Integer num, Integer num2, Long l7, Long l8, Integer num3, Integer num4, Integer num5, Integer num6, Long l9, Long l10, Integer num7, Integer num8, Long l11, Long l12, Map map, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l2, (i2 & 2) != 0 ? null : l3, (i2 & 4) != 0 ? null : l4, (i2 & 8) != 0 ? null : l5, (i2 & 16) != 0 ? null : l6, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : l7, (i2 & 256) != 0 ? null : l8, (i2 & 512) != 0 ? null : num3, (i2 & 1024) != 0 ? null : num4, (i2 & 2048) != 0 ? null : num5, (i2 & 4096) != 0 ? null : num6, (i2 & 8192) != 0 ? null : l9, (i2 & 16384) != 0 ? null : l10, (i2 & 32768) != 0 ? null : num7, (i2 & 65536) != 0 ? null : num8, (i2 & 131072) != 0 ? null : l11, (i2 & 262144) != 0 ? null : l12, (i2 & 524288) != 0 ? null : map, (i2 & 1048576) != 0 ? null : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityEnergyMetric copy$default(ActivityEnergyMetric activityEnergyMetric, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num, Integer num2, Long l7, Long l8, Integer num3, Integer num4, Integer num5, Integer num6, Long l9, Long l10, Integer num7, Integer num8, Long l11, Long l12, Map map, Map map2, int i2, Object obj) {
        Map map3;
        Map map4;
        Long l13 = (i2 & 1) != 0 ? activityEnergyMetric.backgroundDuration : l2;
        Long l14 = (i2 & 2) != 0 ? activityEnergyMetric.resumedDuration : l3;
        Long l15 = (i2 & 4) != 0 ? activityEnergyMetric.totalDuration : l4;
        Long l16 = (i2 & 8) != 0 ? activityEnergyMetric.resumedBatteryChargingTime : l5;
        Long l17 = (i2 & 16) != 0 ? activityEnergyMetric.resumedBatteryDischargingTime : l6;
        Integer num9 = (i2 & 32) != 0 ? activityEnergyMetric.resumedBatteryLevelDeltaCharging : num;
        Integer num10 = (i2 & 64) != 0 ? activityEnergyMetric.resumedBatteryLevelDeltaDischarging : num2;
        Long l18 = (i2 & 128) != 0 ? activityEnergyMetric.totalBatteryChargingTime : l7;
        Long l19 = (i2 & 256) != 0 ? activityEnergyMetric.totalBatteryDischargingTime : l8;
        Integer num11 = (i2 & 512) != 0 ? activityEnergyMetric.totalBatteryLevelDeltaCharging : num3;
        Integer num12 = (i2 & 1024) != 0 ? activityEnergyMetric.totalBatteryLevelDeltaDischarging : num4;
        Integer num13 = (i2 & 2048) != 0 ? activityEnergyMetric.resumeBatteryChargeCounterDeltaCharging : num5;
        Integer num14 = (i2 & 4096) != 0 ? activityEnergyMetric.resumeBatteryChargeCounterDeltaDischarging : num6;
        Long l20 = (i2 & 8192) != 0 ? activityEnergyMetric.resumeBatteryEnergyCounterDeltaCharging : l9;
        Long l21 = l13;
        Long l22 = (i2 & 16384) != 0 ? activityEnergyMetric.resumeBatteryEnergyCounterDeltaDischarging : l10;
        Integer num15 = (i2 & 32768) != 0 ? activityEnergyMetric.totalBatteryChargeCounterDeltaCharging : num7;
        Integer num16 = (i2 & 65536) != 0 ? activityEnergyMetric.totalBatteryChargeCounterDeltaDischarging : num8;
        Long l23 = (i2 & 131072) != 0 ? activityEnergyMetric.totalBatteryEnergyCounterDeltaCharging : l11;
        Long l24 = (i2 & 262144) != 0 ? activityEnergyMetric.totalBatteryEnergyCounterDeltaDischarging : l12;
        Map map5 = (i2 & 524288) != 0 ? activityEnergyMetric.resumedEnergyConsumption : map;
        if ((i2 & 1048576) != 0) {
            map4 = map5;
            map3 = activityEnergyMetric.totalEnergyConsumption;
        } else {
            map3 = map2;
            map4 = map5;
        }
        return activityEnergyMetric.copy(l21, l14, l15, l16, l17, num9, num10, l18, l19, num11, num12, num13, num14, l20, l22, num15, num16, l23, l24, map4, map3);
    }

    private static final <T> void toAttributesMap$lambda$0$addIfNotNull(HashMap<String, Object> map, String str, T t2) {
        if (t2 != null) {
            map.put(str, t2);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getBackgroundDuration() {
        return this.backgroundDuration;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getTotalBatteryLevelDeltaCharging() {
        return this.totalBatteryLevelDeltaCharging;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getTotalBatteryLevelDeltaDischarging() {
        return this.totalBatteryLevelDeltaDischarging;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getResumeBatteryChargeCounterDeltaCharging() {
        return this.resumeBatteryChargeCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getResumeBatteryChargeCounterDeltaDischarging() {
        return this.resumeBatteryChargeCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getResumeBatteryEnergyCounterDeltaCharging() {
        return this.resumeBatteryEnergyCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getResumeBatteryEnergyCounterDeltaDischarging() {
        return this.resumeBatteryEnergyCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getTotalBatteryChargeCounterDeltaCharging() {
        return this.totalBatteryChargeCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getTotalBatteryChargeCounterDeltaDischarging() {
        return this.totalBatteryChargeCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getTotalBatteryEnergyCounterDeltaCharging() {
        return this.totalBatteryEnergyCounterDeltaCharging;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long getTotalBatteryEnergyCounterDeltaDischarging() {
        return this.totalBatteryEnergyCounterDeltaDischarging;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getResumedDuration() {
        return this.resumedDuration;
    }

    public final Map<String, Long> component20() {
        return this.resumedEnergyConsumption;
    }

    public final Map<String, Long> component21() {
        return this.totalEnergyConsumption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getResumedBatteryChargingTime() {
        return this.resumedBatteryChargingTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getResumedBatteryDischargingTime() {
        return this.resumedBatteryDischargingTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getResumedBatteryLevelDeltaCharging() {
        return this.resumedBatteryLevelDeltaCharging;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getResumedBatteryLevelDeltaDischarging() {
        return this.resumedBatteryLevelDeltaDischarging;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getTotalBatteryChargingTime() {
        return this.totalBatteryChargingTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getTotalBatteryDischargingTime() {
        return this.totalBatteryDischargingTime;
    }

    public final ActivityEnergyMetric copy(Long backgroundDuration, Long resumedDuration, Long totalDuration, Long resumedBatteryChargingTime, Long resumedBatteryDischargingTime, Integer resumedBatteryLevelDeltaCharging, Integer resumedBatteryLevelDeltaDischarging, Long totalBatteryChargingTime, Long totalBatteryDischargingTime, Integer totalBatteryLevelDeltaCharging, Integer totalBatteryLevelDeltaDischarging, Integer resumeBatteryChargeCounterDeltaCharging, Integer resumeBatteryChargeCounterDeltaDischarging, Long resumeBatteryEnergyCounterDeltaCharging, Long resumeBatteryEnergyCounterDeltaDischarging, Integer totalBatteryChargeCounterDeltaCharging, Integer totalBatteryChargeCounterDeltaDischarging, Long totalBatteryEnergyCounterDeltaCharging, Long totalBatteryEnergyCounterDeltaDischarging, Map<String, Long> resumedEnergyConsumption, Map<String, Long> totalEnergyConsumption) {
        return new ActivityEnergyMetric(backgroundDuration, resumedDuration, totalDuration, resumedBatteryChargingTime, resumedBatteryDischargingTime, resumedBatteryLevelDeltaCharging, resumedBatteryLevelDeltaDischarging, totalBatteryChargingTime, totalBatteryDischargingTime, totalBatteryLevelDeltaCharging, totalBatteryLevelDeltaDischarging, resumeBatteryChargeCounterDeltaCharging, resumeBatteryChargeCounterDeltaDischarging, resumeBatteryEnergyCounterDeltaCharging, resumeBatteryEnergyCounterDeltaDischarging, totalBatteryChargeCounterDeltaCharging, totalBatteryChargeCounterDeltaDischarging, totalBatteryEnergyCounterDeltaCharging, totalBatteryEnergyCounterDeltaDischarging, resumedEnergyConsumption, totalEnergyConsumption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityEnergyMetric)) {
            return false;
        }
        ActivityEnergyMetric activityEnergyMetric = (ActivityEnergyMetric) other;
        return Intrinsics.areEqual(this.backgroundDuration, activityEnergyMetric.backgroundDuration) && Intrinsics.areEqual(this.resumedDuration, activityEnergyMetric.resumedDuration) && Intrinsics.areEqual(this.totalDuration, activityEnergyMetric.totalDuration) && Intrinsics.areEqual(this.resumedBatteryChargingTime, activityEnergyMetric.resumedBatteryChargingTime) && Intrinsics.areEqual(this.resumedBatteryDischargingTime, activityEnergyMetric.resumedBatteryDischargingTime) && Intrinsics.areEqual(this.resumedBatteryLevelDeltaCharging, activityEnergyMetric.resumedBatteryLevelDeltaCharging) && Intrinsics.areEqual(this.resumedBatteryLevelDeltaDischarging, activityEnergyMetric.resumedBatteryLevelDeltaDischarging) && Intrinsics.areEqual(this.totalBatteryChargingTime, activityEnergyMetric.totalBatteryChargingTime) && Intrinsics.areEqual(this.totalBatteryDischargingTime, activityEnergyMetric.totalBatteryDischargingTime) && Intrinsics.areEqual(this.totalBatteryLevelDeltaCharging, activityEnergyMetric.totalBatteryLevelDeltaCharging) && Intrinsics.areEqual(this.totalBatteryLevelDeltaDischarging, activityEnergyMetric.totalBatteryLevelDeltaDischarging) && Intrinsics.areEqual(this.resumeBatteryChargeCounterDeltaCharging, activityEnergyMetric.resumeBatteryChargeCounterDeltaCharging) && Intrinsics.areEqual(this.resumeBatteryChargeCounterDeltaDischarging, activityEnergyMetric.resumeBatteryChargeCounterDeltaDischarging) && Intrinsics.areEqual(this.resumeBatteryEnergyCounterDeltaCharging, activityEnergyMetric.resumeBatteryEnergyCounterDeltaCharging) && Intrinsics.areEqual(this.resumeBatteryEnergyCounterDeltaDischarging, activityEnergyMetric.resumeBatteryEnergyCounterDeltaDischarging) && Intrinsics.areEqual(this.totalBatteryChargeCounterDeltaCharging, activityEnergyMetric.totalBatteryChargeCounterDeltaCharging) && Intrinsics.areEqual(this.totalBatteryChargeCounterDeltaDischarging, activityEnergyMetric.totalBatteryChargeCounterDeltaDischarging) && Intrinsics.areEqual(this.totalBatteryEnergyCounterDeltaCharging, activityEnergyMetric.totalBatteryEnergyCounterDeltaCharging) && Intrinsics.areEqual(this.totalBatteryEnergyCounterDeltaDischarging, activityEnergyMetric.totalBatteryEnergyCounterDeltaDischarging) && Intrinsics.areEqual(this.resumedEnergyConsumption, activityEnergyMetric.resumedEnergyConsumption) && Intrinsics.areEqual(this.totalEnergyConsumption, activityEnergyMetric.totalEnergyConsumption);
    }

    public final Long getBackgroundDuration() {
        return this.backgroundDuration;
    }

    public final Integer getResumeBatteryChargeCounterDeltaCharging() {
        return this.resumeBatteryChargeCounterDeltaCharging;
    }

    public final Integer getResumeBatteryChargeCounterDeltaDischarging() {
        return this.resumeBatteryChargeCounterDeltaDischarging;
    }

    public final Long getResumeBatteryEnergyCounterDeltaCharging() {
        return this.resumeBatteryEnergyCounterDeltaCharging;
    }

    public final Long getResumeBatteryEnergyCounterDeltaDischarging() {
        return this.resumeBatteryEnergyCounterDeltaDischarging;
    }

    public final Long getResumedBatteryChargingTime() {
        return this.resumedBatteryChargingTime;
    }

    public final Long getResumedBatteryDischargingTime() {
        return this.resumedBatteryDischargingTime;
    }

    public final Integer getResumedBatteryLevelDeltaCharging() {
        return this.resumedBatteryLevelDeltaCharging;
    }

    public final Integer getResumedBatteryLevelDeltaDischarging() {
        return this.resumedBatteryLevelDeltaDischarging;
    }

    public final Long getResumedDuration() {
        return this.resumedDuration;
    }

    public final Map<String, Long> getResumedEnergyConsumption() {
        return this.resumedEnergyConsumption;
    }

    public final Integer getTotalBatteryChargeCounterDeltaCharging() {
        return this.totalBatteryChargeCounterDeltaCharging;
    }

    public final Integer getTotalBatteryChargeCounterDeltaDischarging() {
        return this.totalBatteryChargeCounterDeltaDischarging;
    }

    public final Long getTotalBatteryChargingTime() {
        return this.totalBatteryChargingTime;
    }

    public final Long getTotalBatteryDischargingTime() {
        return this.totalBatteryDischargingTime;
    }

    public final Long getTotalBatteryEnergyCounterDeltaCharging() {
        return this.totalBatteryEnergyCounterDeltaCharging;
    }

    public final Long getTotalBatteryEnergyCounterDeltaDischarging() {
        return this.totalBatteryEnergyCounterDeltaDischarging;
    }

    public final Integer getTotalBatteryLevelDeltaCharging() {
        return this.totalBatteryLevelDeltaCharging;
    }

    public final Integer getTotalBatteryLevelDeltaDischarging() {
        return this.totalBatteryLevelDeltaDischarging;
    }

    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    public final Map<String, Long> getTotalEnergyConsumption() {
        return this.totalEnergyConsumption;
    }

    public int hashCode() {
        Long l2 = this.backgroundDuration;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.resumedDuration;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.totalDuration;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.resumedBatteryChargingTime;
        int iHashCode4 = (iHashCode3 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.resumedBatteryDischargingTime;
        int iHashCode5 = (iHashCode4 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Integer num = this.resumedBatteryLevelDeltaCharging;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resumedBatteryLevelDeltaDischarging;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l7 = this.totalBatteryChargingTime;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.totalBatteryDischargingTime;
        int iHashCode9 = (iHashCode8 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Integer num3 = this.totalBatteryLevelDeltaCharging;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.totalBatteryLevelDeltaDischarging;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.resumeBatteryChargeCounterDeltaCharging;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.resumeBatteryChargeCounterDeltaDischarging;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l9 = this.resumeBatteryEnergyCounterDeltaCharging;
        int iHashCode14 = (iHashCode13 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.resumeBatteryEnergyCounterDeltaDischarging;
        int iHashCode15 = (iHashCode14 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num7 = this.totalBatteryChargeCounterDeltaCharging;
        int iHashCode16 = (iHashCode15 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.totalBatteryChargeCounterDeltaDischarging;
        int iHashCode17 = (iHashCode16 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Long l11 = this.totalBatteryEnergyCounterDeltaCharging;
        int iHashCode18 = (iHashCode17 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.totalBatteryEnergyCounterDeltaDischarging;
        int iHashCode19 = (iHashCode18 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Map<String, Long> map = this.resumedEnergyConsumption;
        int iHashCode20 = (iHashCode19 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Long> map2 = this.totalEnergyConsumption;
        return iHashCode20 + (map2 != null ? map2.hashCode() : 0);
    }

    public final HashMap<String, Object> toAttributesMap() {
        HashMap<String, Object> map = new HashMap<>();
        toAttributesMap$lambda$0$addIfNotNull(map, "background_duration", this.backgroundDuration);
        toAttributesMap$lambda$0$addIfNotNull(map, "resume_duration", this.resumedDuration);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_duration", this.totalDuration);
        toAttributesMap$lambda$0$addIfNotNull(map, "resumed_battery_charging_time", this.resumedBatteryChargingTime);
        toAttributesMap$lambda$0$addIfNotNull(map, "resumed_battery_discharging_time", this.resumedBatteryDischargingTime);
        toAttributesMap$lambda$0$addIfNotNull(map, "resumed_battery_level_delta_charging", this.resumedBatteryLevelDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "resumed_battery_level_delta_discharging", this.resumedBatteryLevelDeltaDischarging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_charging_time", this.totalBatteryChargingTime);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_discharging_time", this.totalBatteryDischargingTime);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_level_delta_charging", this.totalBatteryLevelDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_level_delta_discharging", this.totalBatteryLevelDeltaDischarging);
        toAttributesMap$lambda$0$addIfNotNull(map, "resume_battery_charge_counter_delta_charging", this.resumeBatteryChargeCounterDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "resume_battery_charge_counter_delta_discharging", this.resumeBatteryChargeCounterDeltaDischarging);
        toAttributesMap$lambda$0$addIfNotNull(map, "resume_battery_energy_counter_delta_charging", this.resumeBatteryEnergyCounterDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "resume_battery_energy_counter_delta_discharging", this.resumeBatteryEnergyCounterDeltaDischarging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_charge_counter_delta_charging", this.totalBatteryChargeCounterDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_charge_counter_delta_discharging", this.totalBatteryChargeCounterDeltaDischarging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_energy_counter_delta_charging", this.totalBatteryEnergyCounterDeltaCharging);
        toAttributesMap$lambda$0$addIfNotNull(map, "total_battery_energy_counter_delta_discharging", this.totalBatteryEnergyCounterDeltaDischarging);
        Map<String, Long> map2 = this.resumedEnergyConsumption;
        if (map2 != null) {
            for (Map.Entry<String, Long> entry : map2.entrySet()) {
                map.put(PendingValue$$ExternalSyntheticOutline0.m(entry.getKey(), "foreground_energy_"), entry.getValue());
            }
        }
        Map<String, Long> map3 = this.totalEnergyConsumption;
        if (map3 != null) {
            for (Map.Entry<String, Long> entry2 : map3.entrySet()) {
                map.put(PendingValue$$ExternalSyntheticOutline0.m(entry2.getKey(), "total_energy_"), entry2.getValue());
            }
        }
        return map;
    }

    public String toString() {
        Long l2 = this.backgroundDuration;
        Long l3 = this.resumedDuration;
        Long l4 = this.totalDuration;
        Long l5 = this.resumedBatteryChargingTime;
        Long l6 = this.resumedBatteryDischargingTime;
        Integer num = this.resumedBatteryLevelDeltaCharging;
        Integer num2 = this.resumedBatteryLevelDeltaDischarging;
        Long l7 = this.totalBatteryChargingTime;
        Long l8 = this.totalBatteryDischargingTime;
        Integer num3 = this.totalBatteryLevelDeltaCharging;
        Integer num4 = this.totalBatteryLevelDeltaDischarging;
        Integer num5 = this.resumeBatteryChargeCounterDeltaCharging;
        Integer num6 = this.resumeBatteryChargeCounterDeltaDischarging;
        Long l9 = this.resumeBatteryEnergyCounterDeltaCharging;
        Long l10 = this.resumeBatteryEnergyCounterDeltaDischarging;
        Integer num7 = this.totalBatteryChargeCounterDeltaCharging;
        Integer num8 = this.totalBatteryChargeCounterDeltaDischarging;
        Long l11 = this.totalBatteryEnergyCounterDeltaCharging;
        Long l12 = this.totalBatteryEnergyCounterDeltaDischarging;
        Map<String, Long> map = this.resumedEnergyConsumption;
        Map<String, Long> map2 = this.totalEnergyConsumption;
        StringBuilder sb = new StringBuilder("ActivityEnergyMetric(backgroundDuration=");
        sb.append(l2);
        sb.append(", resumedDuration=");
        sb.append(l3);
        sb.append(", totalDuration=");
        sb.append(l4);
        sb.append(", resumedBatteryChargingTime=");
        sb.append(l5);
        sb.append(", resumedBatteryDischargingTime=");
        sb.append(l6);
        sb.append(", resumedBatteryLevelDeltaCharging=");
        sb.append(num);
        sb.append(", resumedBatteryLevelDeltaDischarging=");
        sb.append(num2);
        sb.append(", totalBatteryChargingTime=");
        sb.append(l7);
        sb.append(", totalBatteryDischargingTime=");
        sb.append(l8);
        sb.append(", totalBatteryLevelDeltaCharging=");
        sb.append(num3);
        sb.append(", totalBatteryLevelDeltaDischarging=");
        Util$$ExternalSyntheticOutline0.m(sb, num4, ", resumeBatteryChargeCounterDeltaCharging=", num5, ", resumeBatteryChargeCounterDeltaDischarging=");
        sb.append(num6);
        sb.append(", resumeBatteryEnergyCounterDeltaCharging=");
        sb.append(l9);
        sb.append(", resumeBatteryEnergyCounterDeltaDischarging=");
        sb.append(l10);
        sb.append(", totalBatteryChargeCounterDeltaCharging=");
        sb.append(num7);
        sb.append(", totalBatteryChargeCounterDeltaDischarging=");
        sb.append(num8);
        sb.append(", totalBatteryEnergyCounterDeltaCharging=");
        sb.append(l11);
        sb.append(", totalBatteryEnergyCounterDeltaDischarging=");
        sb.append(l12);
        sb.append(", resumedEnergyConsumption=");
        sb.append(map);
        sb.append(", totalEnergyConsumption=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map2, sb);
    }
}
