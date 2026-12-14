package com.amazon.rabbit.android.tedp;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.mobile.network.Address;
import com.amazon.lastmile.mobile.network.EndpointConfigurationProvider;
import com.amazon.lastmile.mobile.network.MultiAddress;
import com.amazon.lastmile.mobile.security.KeyManager;
import com.amazon.lastmile.mobile.security.TrustManager;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RabbitEndpointConfigurationProvider.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/tedp/RabbitEndpointConfigurationProvider;", "Lcom/amazon/lastmile/mobile/network/EndpointConfigurationProvider;", "<init>", "()V", "endpointName", "", "Lcom/amazon/lastmile/mobile/network/EndpointName;", "getEndpointName", "()Ljava/lang/String;", "listeneningAddresses", "", "Lcom/amazon/lastmile/mobile/network/MultiAddress;", "getListeneningAddresses", "()Ljava/util/Set;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitEndpointConfigurationProvider implements EndpointConfigurationProvider {
    public static final int $stable = 8;
    private final String endpointName = "Rabbit";
    private final Set<MultiAddress> listeneningAddresses = SetsKt__SetsJVMKt.setOf(new MultiAddress(Address.INSTANCE.getBLE_ADDRESS_ANY()));

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public /* bridge */ UUID getEndpointIdentifier() {
        return super.getEndpointIdentifier();
    }

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public String getEndpointName() {
        return this.endpointName;
    }

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public /* bridge */ KeyManager getKeyManager() {
        return super.getKeyManager();
    }

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public Set<MultiAddress> getListeneningAddresses() {
        return this.listeneningAddresses;
    }

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public /* bridge */ StateFlow<String> getSecondaryIdentifier() {
        return super.getSecondaryIdentifier();
    }

    @Override // com.amazon.lastmile.mobile.network.EndpointConfigurationProvider
    public /* bridge */ TrustManager getTrustManager() {
        return super.getTrustManager();
    }
}
