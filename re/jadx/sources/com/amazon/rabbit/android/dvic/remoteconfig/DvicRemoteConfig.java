package com.amazon.rabbit.android.dvic.remoteconfig;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DvicRemoteConfig.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/remoteconfig/DvicRemoteConfig;", "", "<init>", "()V", "motorcyclePilotLaunch", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getMotorcyclePilotLaunch", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "bikingPilotLaunch", "getBikingPilotLaunch", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DvicRemoteConfig {
    public static final int $stable;
    public static final DvicRemoteConfig INSTANCE = new DvicRemoteConfig();
    private static final RemoteConfigId bikingPilotLaunch;
    private static final RemoteConfigId motorcyclePilotLaunch;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        motorcyclePilotLaunch = new RemoteConfigKey("DVIC_MOTORCYCLE_PILOT_LAUNCH", remoteConfigValueType, false, 4, null);
        bikingPilotLaunch = new RemoteConfigKey("DVIC_BIKING_PILOT_LAUNCH", remoteConfigValueType, false, 4, null);
        $stable = 8;
    }

    private DvicRemoteConfig() {
    }

    public final RemoteConfigId getBikingPilotLaunch() {
        return bikingPilotLaunch;
    }

    public final RemoteConfigId getMotorcyclePilotLaunch() {
        return motorcyclePilotLaunch;
    }
}
