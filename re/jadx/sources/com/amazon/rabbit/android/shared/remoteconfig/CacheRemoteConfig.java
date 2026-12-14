package com.amazon.rabbit.android.shared.remoteconfig;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CacheRemoteConfig.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/remoteconfig/CacheRemoteConfig;", "", "<init>", "()V", "podCacheExpirationPeriodMinutes", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getPodCacheExpirationPeriodMinutes", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CacheRemoteConfig {
    public static final CacheRemoteConfig INSTANCE = new CacheRemoteConfig();
    private static final RemoteConfigId podCacheExpirationPeriodMinutes = new RemoteConfigKey("POD_CACHE_EXPIRATION_PERIOD_MINUTES", RemoteConfigValueType.DOUBLE, false, 4, null);
    public static final int $stable = 8;

    private CacheRemoteConfig() {
    }

    public final RemoteConfigId getPodCacheExpirationPeriodMinutes() {
        return podCacheExpirationPeriodMinutes;
    }
}
