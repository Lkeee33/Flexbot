package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeoStudioIncidentIngressRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/GeoStudioIncidentIngressRemoteConfigComponent;", "", "provideGeoStudioIncidentIngressPilot", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeoStudioIncidentIngressRemoteConfigComponent {

    /* JADX INFO: compiled from: GeoStudioIncidentIngressRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideGeoStudioIncidentIngressPilot(GeoStudioIncidentIngressRemoteConfigComponent geoStudioIncidentIngressRemoteConfigComponent) {
            return GeoStudioIncidentIngressRemoteConfigComponent.super.provideGeoStudioIncidentIngressPilot();
        }
    }

    default RemoteConfigId provideGeoStudioIncidentIngressPilot() {
        return GeoStudioIncidentIngressRemoteConfig.INSTANCE.getGeoStudioIncidentIngressPilot();
    }
}
