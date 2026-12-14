package com.amazon.flex.scheduling.offers.remoteconfig;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: FskRemoteConfigKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/remoteconfig/FskRemoteConfigKeys;", "", "<init>", "()V", "INSTANT_OFFER_REACH_RING", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getINSTANT_OFFER_REACH_RING", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FskRemoteConfigKeys {
    public static final FskRemoteConfigKeys INSTANCE = new FskRemoteConfigKeys();
    private static final RemoteConfigId INSTANT_OFFER_REACH_RING = new RemoteConfigKey("INSTANT_OFFER_REACH_RING", RemoteConfigValueType.BOOLEAN, false, 4, null);
    public static final int $stable = 8;

    private FskRemoteConfigKeys() {
    }

    public final RemoteConfigId getINSTANT_OFFER_REACH_RING() {
        return INSTANT_OFFER_REACH_RING;
    }
}
