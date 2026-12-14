package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: AvdBornBeforeDateRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/AvdBornBeforeDateRemoteConfig;", "", "<init>", "()V", "avdBornBeforeDatePilot", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getAvdBornBeforeDatePilot", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AvdBornBeforeDateRemoteConfig {
    public static final AvdBornBeforeDateRemoteConfig INSTANCE = new AvdBornBeforeDateRemoteConfig();
    private static final RemoteConfigId avdBornBeforeDatePilot = new RemoteConfigKey("AVD_BORN_BEFORE_DATE_PILOT", RemoteConfigValueType.BOOLEAN, false, 4, null);
    public static final int $stable = 8;

    private AvdBornBeforeDateRemoteConfig() {
    }

    public final RemoteConfigId getAvdBornBeforeDatePilot() {
        return avdBornBeforeDatePilot;
    }
}
