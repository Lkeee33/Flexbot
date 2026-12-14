package com.amazon.rabbit.activityhub.keyfactors.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: KeyFactors.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/activityhub/keyfactors/model/KeyFactorToStringKeysMap;", "", "<init>", "()V", "StringKeyToKeyFactorMap", "", "", "Lcom/amazon/rabbit/activityhub/keyfactors/model/KeyFactorDetailType;", "getStringKeyToKeyFactorMap", "()Ljava/util/Map;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyFactorToStringKeysMap {
    public static final KeyFactorToStringKeysMap INSTANCE = new KeyFactorToStringKeysMap();
    private static final Map<String, KeyFactorDetailType> StringKeyToKeyFactorMap = MapsKt__MapsKt.mapOf(TuplesKt.to("ActivityHub.StandingsV2.KeyFactor.DeliveredAndReceived", KeyFactorDetailType.DELIVERED_NOT_RECEIVED), TuplesKt.to("ActivityHub.StandingsV2.KeyFactor.OnTimeCancel", KeyFactorDetailType.LATE_CANCEL), TuplesKt.to("ActivityHub.StandingsV2.KeyFactor.OnTimeArrival", KeyFactorDetailType.NO_SHOW), TuplesKt.to("ActivityHub.StandingsV2.KeyFactor.DeliveryCompletion", KeyFactorDetailType.DELIVERY_COMPLETION_RATE), TuplesKt.to("ActivityHub.StandingsV2.KeyFactor.OnTimeDelivery", KeyFactorDetailType.ON_TIME_DELIVERIES));
    public static final int $stable = 8;

    private KeyFactorToStringKeysMap() {
    }

    public final Map<String, KeyFactorDetailType> getStringKeyToKeyFactorMap() {
        return StringKeyToKeyFactorMap;
    }
}
