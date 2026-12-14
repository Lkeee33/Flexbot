package com.amazon.rabbit.android.data.config;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.gateway.Service;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatewayConfigManagerWithEndpointOverrides.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J3\u0010\u000e\u001a(\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00060\u0006 \n*\u0014\u0012\u000e\b\u0001\u0012\n \n*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u000f0\u000fH\u0016¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/data/config/GatewayConfigManagerWithEndpointOverrides;", "Lcom/amazon/rabbit/android/data/config/GatewayConfigManager;", "baseConfigManager", "overrides", "", "Lcom/amazon/rabbit/android/data/gateway/Service;", "", "<init>", "(Lcom/amazon/rabbit/android/data/config/GatewayConfigManager;Ljava/util/Map;)V", "getEndpoint", "kotlin.jvm.PlatformType", "service", "reloadEndpoints", "", "getCountries", "", "()[Ljava/lang/String;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GatewayConfigManagerWithEndpointOverrides implements GatewayConfigManager {
    public static final int $stable = 8;
    private final GatewayConfigManager baseConfigManager;
    private final Map<Service, String> overrides;

    public GatewayConfigManagerWithEndpointOverrides(GatewayConfigManager baseConfigManager, Map<Service, String> overrides) {
        Intrinsics.checkNotNullParameter(baseConfigManager, "baseConfigManager");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        this.baseConfigManager = baseConfigManager;
        this.overrides = overrides;
    }

    @Override // com.amazon.rabbit.android.data.config.GatewayConfigManager
    public String[] getCountries() {
        return this.baseConfigManager.getCountries();
    }

    @Override // com.amazon.rabbit.android.data.config.BaseGatewayConfigManager
    public String getEndpoint(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        String str = this.overrides.get(service);
        return str == null ? this.baseConfigManager.getEndpoint(service) : str;
    }

    @Override // com.amazon.rabbit.android.data.config.GatewayConfigManager
    public void reloadEndpoints() {
        this.baseConfigManager.reloadEndpoints();
    }
}
