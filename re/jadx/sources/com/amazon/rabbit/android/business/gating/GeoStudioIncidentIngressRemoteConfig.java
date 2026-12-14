package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeoStudioIncidentIngressRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/GeoStudioIncidentIngressRemoteConfig;", "", "<init>", "()V", "geoStudioIncidentIngressPilot", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getGeoStudioIncidentIngressPilot", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioIncidentIngressRemoteConfig {
    public static final GeoStudioIncidentIngressRemoteConfig INSTANCE = new GeoStudioIncidentIngressRemoteConfig();
    private static final RemoteConfigId geoStudioIncidentIngressPilot = new RemoteConfigKey("GEOSTUDIO_INCIDENT_INGRESS_PILOT", RemoteConfigValueType.BOOLEAN, false, 4, null);
    public static final int $stable = 8;

    private GeoStudioIncidentIngressRemoteConfig() {
    }

    public final RemoteConfigId getGeoStudioIncidentIngressPilot() {
        return geoStudioIncidentIngressPilot;
    }
}
