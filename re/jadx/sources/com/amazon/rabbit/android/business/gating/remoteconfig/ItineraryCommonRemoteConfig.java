package com.amazon.rabbit.android.business.gating.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ItineraryCommonRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/remoteconfig/ItineraryCommonRemoteConfig;", "", "<init>", "()V", "excludeStationPickupStop", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getExcludeStationPickupStop", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "revampMapFilter", "getRevampMapFilter", "revampM3DeliverEaseExpansion", "getRevampM3DeliverEaseExpansion", "revampM4BuildingNotesAccessCode", "getRevampM4BuildingNotesAccessCode", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryCommonRemoteConfig {
    public static final ItineraryCommonRemoteConfig INSTANCE = new ItineraryCommonRemoteConfig();
    private static final RemoteConfigId excludeStationPickupStop;
    private static final RemoteConfigId revampM3DeliverEaseExpansion;
    private static final RemoteConfigId revampM4BuildingNotesAccessCode;
    private static final RemoteConfigId revampMapFilter;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        excludeStationPickupStop = new RemoteConfigKey("EXCLUDE_STATION_PICKUP_STOP", remoteConfigValueType, false, 4, null);
        int i2 = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        revampMapFilter = new RemoteConfigKey("REVAMP_MAP_FILTER", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        revampM3DeliverEaseExpansion = new RemoteConfigKey("REVAMP_M3_DELIVEREASE_EXPANSION", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        revampM4BuildingNotesAccessCode = new RemoteConfigKey("REVAMP_M4_BUILDING_NOTES_ACCESS_CODE", remoteConfigValueType, z2, i2, defaultConstructorMarker);
    }

    private ItineraryCommonRemoteConfig() {
    }

    public final RemoteConfigId getExcludeStationPickupStop() {
        return excludeStationPickupStop;
    }

    public final RemoteConfigId getRevampM3DeliverEaseExpansion() {
        return revampM3DeliverEaseExpansion;
    }

    public final RemoteConfigId getRevampM4BuildingNotesAccessCode() {
        return revampM4BuildingNotesAccessCode;
    }

    public final RemoteConfigId getRevampMapFilter() {
        return revampMapFilter;
    }
}
