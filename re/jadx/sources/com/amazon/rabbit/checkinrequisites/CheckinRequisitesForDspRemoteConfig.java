package com.amazon.rabbit.checkinrequisites;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CheckinRequisitesForDspRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/checkinrequisites/CheckinRequisitesForDspRemoteConfig;", "", "<init>", "()V", "enableCheckinRequisitesForDsp", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getEnableCheckinRequisitesForDsp", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckinRequisitesForDspRemoteConfig {
    public static final CheckinRequisitesForDspRemoteConfig INSTANCE = new CheckinRequisitesForDspRemoteConfig();
    private static final RemoteConfigId enableCheckinRequisitesForDsp = new RemoteConfigKey("ENABLE_CHECKIN_REQUISITES_FOR_DSP", RemoteConfigValueType.BOOLEAN, false, 4, null);

    private CheckinRequisitesForDspRemoteConfig() {
    }

    public final RemoteConfigId getEnableCheckinRequisitesForDsp() {
        return enableCheckinRequisitesForDsp;
    }
}
