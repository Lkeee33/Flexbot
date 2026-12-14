package com.amazon.rabbit.android.data.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.util.NetworkUtils;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectivityImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/ConnectivityImpl;", "Lcom/amazon/rabbit/android/data/gateway/Connectivity;", "networkUtils", "Lcom/amazon/rabbit/android/util/NetworkUtils;", "<init>", "(Lcom/amazon/rabbit/android/util/NetworkUtils;)V", "hasConnectivity", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectivityImpl implements Connectivity {
    public static final int $stable = 8;
    private final NetworkUtils networkUtils;

    @Inject
    public ConnectivityImpl(NetworkUtils networkUtils) {
        Intrinsics.checkNotNullParameter(networkUtils, "networkUtils");
        this.networkUtils = networkUtils;
    }

    @Override // com.amazon.rabbit.android.data.gateway.Connectivity
    @Deprecated
    public boolean hasConnectivity() {
        return this.networkUtils.hasDataConnectivity();
    }
}
