package com.amazon.rabbit.android.pioneer.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: PioneerRemoteConfig.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/PioneerRemoteConfig;", "", "<init>", "()V", "daHomeLaunch", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getDaHomeLaunch", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "globalLaunch", "getGlobalLaunch", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PioneerRemoteConfig {
    public static final int $stable;
    public static final PioneerRemoteConfig INSTANCE = new PioneerRemoteConfig();
    private static final RemoteConfigId daHomeLaunch;
    private static final RemoteConfigId globalLaunch;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        daHomeLaunch = new RemoteConfigKey("PIONEER_HOME_LAUNCH_DA", remoteConfigValueType, false, 4, null);
        globalLaunch = new RemoteConfigKey("PIONEER_GLOBAL_LAUNCH", remoteConfigValueType, false, 4, null);
        $stable = 8;
    }

    private PioneerRemoteConfig() {
    }

    public final RemoteConfigId getDaHomeLaunch() {
        return daHomeLaunch;
    }

    public final RemoteConfigId getGlobalLaunch() {
        return globalLaunch;
    }
}
