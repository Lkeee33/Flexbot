package com.amazon.rabbit.android.business.gating.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItineraryCommonRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/remoteconfig/ItineraryCommonRemoteConfigComponent;", "", "provideExcludeStationPickupStop", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideRevampMapFilter", "provideRevampM3DeliverEaseExpansion", "provideRevampM4BuildingNotesAccessCode", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryCommonRemoteConfigComponent {

    /* JADX INFO: compiled from: ItineraryCommonRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideExcludeStationPickupStop(ItineraryCommonRemoteConfigComponent itineraryCommonRemoteConfigComponent) {
            return ItineraryCommonRemoteConfigComponent.super.provideExcludeStationPickupStop();
        }

        @Deprecated
        public static RemoteConfigId provideRevampM3DeliverEaseExpansion(ItineraryCommonRemoteConfigComponent itineraryCommonRemoteConfigComponent) {
            return ItineraryCommonRemoteConfigComponent.super.provideRevampM3DeliverEaseExpansion();
        }

        @Deprecated
        public static RemoteConfigId provideRevampM4BuildingNotesAccessCode(ItineraryCommonRemoteConfigComponent itineraryCommonRemoteConfigComponent) {
            return ItineraryCommonRemoteConfigComponent.super.provideRevampM4BuildingNotesAccessCode();
        }

        @Deprecated
        public static RemoteConfigId provideRevampMapFilter(ItineraryCommonRemoteConfigComponent itineraryCommonRemoteConfigComponent) {
            return ItineraryCommonRemoteConfigComponent.super.provideRevampMapFilter();
        }
    }

    default RemoteConfigId provideExcludeStationPickupStop() {
        return ItineraryCommonRemoteConfig.INSTANCE.getExcludeStationPickupStop();
    }

    default RemoteConfigId provideRevampM3DeliverEaseExpansion() {
        return ItineraryCommonRemoteConfig.INSTANCE.getRevampM3DeliverEaseExpansion();
    }

    default RemoteConfigId provideRevampM4BuildingNotesAccessCode() {
        return ItineraryCommonRemoteConfig.INSTANCE.getRevampM4BuildingNotesAccessCode();
    }

    default RemoteConfigId provideRevampMapFilter() {
        return ItineraryCommonRemoteConfig.INSTANCE.getRevampMapFilter();
    }
}
