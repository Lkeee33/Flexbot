package com.amazon.rabbit.android.compliance.network;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.util.NetworkUtils;
import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkDetailsBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/compliance/network/NetworkDetailsInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "contract", "Lcom/amazon/rabbit/android/compliance/network/NetworkDetailsContract;", "networkUtils", "Lcom/amazon/rabbit/android/util/NetworkUtils;", "<init>", "(Lcom/amazon/rabbit/android/compliance/network/NetworkDetailsContract;Lcom/amazon/rabbit/android/util/NetworkUtils;)V", "getNetworkDetailsResult", "Lcom/amazon/rabbit/android/compliance/network/NetworkDetailsResult;", "getNetworkDetailsResult$RabbitDriverDocumentVerification_Android_release", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkDetailsInteractor extends Interactor {
    private final NetworkDetailsContract contract;
    private final NetworkUtils networkUtils;

    public NetworkDetailsInteractor(NetworkDetailsContract contract, NetworkUtils networkUtils) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(networkUtils, "networkUtils");
        this.contract = contract;
        this.networkUtils = networkUtils;
    }

    @VisibleForTesting
    public final NetworkDetailsResult getNetworkDetailsResult$RabbitDriverDocumentVerification_Android_release() {
        boolean zHasDataConnectivity = this.networkUtils.hasDataConnectivity();
        NetworkUtils.WifiState wifiState = this.networkUtils.getWifiState();
        Intrinsics.checkNotNullExpressionValue(wifiState, "getWifiState(...)");
        return new NetworkDetailsResult(zHasDataConnectivity, wifiState);
    }
}
