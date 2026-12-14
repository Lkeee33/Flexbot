package com.amazon.rabbit.android.dvic.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.util.NetworkUtils;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStateProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/util/NetworkUtilsStateProvider;", "Lcom/amazon/rabbit/android/dvic/util/NetworkStateProvider;", "networkUtils", "Lcom/amazon/rabbit/android/util/NetworkUtils;", "<init>", "(Lcom/amazon/rabbit/android/util/NetworkUtils;)V", "cellularDataState", "Lcom/amazon/rabbit/android/util/NetworkUtils$CellularState;", "getCellularDataState", "()Lcom/amazon/rabbit/android/util/NetworkUtils$CellularState;", "wifiState", "Lcom/amazon/rabbit/android/util/NetworkUtils$WifiState;", "getWifiState", "()Lcom/amazon/rabbit/android/util/NetworkUtils$WifiState;", "isAirplaneModeOn", "", "()Z", "hasDataConnectivity", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkUtilsStateProvider implements NetworkStateProvider {
    public static final int $stable = 8;
    private final NetworkUtils networkUtils;

    @Inject
    public NetworkUtilsStateProvider(NetworkUtils networkUtils) {
        Intrinsics.checkNotNullParameter(networkUtils, "networkUtils");
        this.networkUtils = networkUtils;
    }

    @Override // com.amazon.rabbit.android.dvic.util.NetworkStateProvider
    public NetworkUtils.CellularState getCellularDataState() {
        NetworkUtils.CellularState cellularDataState = this.networkUtils.getCellularDataState();
        Intrinsics.checkNotNullExpressionValue(cellularDataState, "getCellularDataState(...)");
        return cellularDataState;
    }

    @Override // com.amazon.rabbit.android.dvic.util.NetworkStateProvider
    public NetworkUtils.WifiState getWifiState() {
        NetworkUtils.WifiState wifiState = this.networkUtils.getWifiState();
        Intrinsics.checkNotNullExpressionValue(wifiState, "getWifiState(...)");
        return wifiState;
    }

    @Override // com.amazon.rabbit.android.dvic.util.NetworkStateProvider
    public boolean hasDataConnectivity() {
        return this.networkUtils.hasDataConnectivity();
    }

    @Override // com.amazon.rabbit.android.dvic.util.NetworkStateProvider
    public boolean isAirplaneModeOn() {
        return this.networkUtils.isAirplaneModeOn();
    }
}
