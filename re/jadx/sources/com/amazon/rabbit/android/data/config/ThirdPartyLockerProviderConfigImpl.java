package com.amazon.rabbit.android.data.config;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.onroad.core.config.ThirdPartyLockerProviderConfig;
import com.amazon.rabbit.android.shared.data.config.DefaultConfigManager;
import com.amazon.rabbit.android.shared.data.config.RabbitConfiguration;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThirdPartyLockerProviderConfigImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/data/config/ThirdPartyLockerProviderConfigImpl;", "Lcom/amazon/rabbit/android/onroad/core/config/ThirdPartyLockerProviderConfig;", "defaultConfigManager", "Lcom/amazon/rabbit/android/shared/data/config/DefaultConfigManager;", "<init>", "(Lcom/amazon/rabbit/android/shared/data/config/DefaultConfigManager;)V", "providerMap", "", "", "getProviderMap", "()Ljava/util/Map;", "hasProvider", "", "partnerId", "getProvider", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ThirdPartyLockerProviderConfigImpl implements ThirdPartyLockerProviderConfig {
    public static final int $stable = 8;
    private final DefaultConfigManager defaultConfigManager;

    @Inject
    public ThirdPartyLockerProviderConfigImpl(DefaultConfigManager defaultConfigManager) {
        Intrinsics.checkNotNullParameter(defaultConfigManager, "defaultConfigManager");
        this.defaultConfigManager = defaultConfigManager;
    }

    private final Map<String, String> getProviderMap() {
        Map<String, String> thirdPartyLockerProviders;
        RabbitConfiguration configuration = this.defaultConfigManager.getConfiguration();
        RabbitConfigurationImpl rabbitConfigurationImpl = configuration instanceof RabbitConfigurationImpl ? (RabbitConfigurationImpl) configuration : null;
        return (rabbitConfigurationImpl == null || (thirdPartyLockerProviders = rabbitConfigurationImpl.getThirdPartyLockerProviders()) == null) ? MapsKt__MapsKt.emptyMap() : thirdPartyLockerProviders;
    }

    @Override // com.amazon.rabbit.android.onroad.core.config.ThirdPartyLockerProviderConfig
    public String getProvider(String partnerId) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        return getProviderMap().get(partnerId);
    }

    @Override // com.amazon.rabbit.android.onroad.core.config.ThirdPartyLockerProviderConfig
    public boolean hasProvider(String partnerId) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        return getProviderMap().containsKey(partnerId);
    }
}
