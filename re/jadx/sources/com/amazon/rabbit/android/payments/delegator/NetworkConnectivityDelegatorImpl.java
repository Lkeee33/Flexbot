package com.amazon.rabbit.android.payments.delegator;

import android.net.wifi.WifiInfo;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.util.NetworkUtils;
import io.reactivex.rxjava3.core.Observable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkConnectivityDelegatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0096\u0001J\t\u0010\u000b\u001a\u00020\u0007H\u0096\u0001J\t\u0010\f\u001a\u00020\u0007H\u0096\u0001J\t\u0010\r\u001a\u00020\u0007H\u0096\u0001J\t\u0010\u000e\u001a\u00020\u0007H\u0096\u0001J\u0011\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0096\u0001J\u0011\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\u0011\u0010\u0012\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0096\u0001J\u0011\u0010\u0013\u001a\n \n*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J\u0011\u0010\u0015\u001a\n \n*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J\u0011\u0010\u0016\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0097\u0001J\u0011\u0010\u0017\u001a\n \n*\u0004\u0018\u00010\u00180\u0018H\u0096\u0001J\u0011\u0010\u0019\u001a\n \n*\u0004\u0018\u00010\u001a0\u001aH\u0096\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u0096\u0001J\u0011\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001cH\u0096\u0001J\t\u0010\u001d\u001a\u00020\u001cH\u0096\u0001J\t\u0010\u001e\u001a\u00020\u001cH\u0096\u0001J\t\u0010\u001f\u001a\u00020\u001cH\u0096\u0001J\t\u0010 \u001a\u00020\u0007H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/payments/delegator/NetworkConnectivityDelegatorImpl;", "Lcom/amazon/rabbit/android/payments/delegator/NetworkConnectivityDelegator;", "Lcom/amazon/rabbit/android/util/NetworkUtils;", "delegate", "<init>", "(Lcom/amazon/rabbit/android/util/NetworkUtils;)V", "cacheValidatedCountryCountry", "", "p0", "", "kotlin.jvm.PlatformType", "checkNetworkConnection", "checkNetworkStatusAndNotify", "checkReachability", "clearValidatedCountryCode", "getCellularConnectionType", "getCellularDataState", "Lcom/amazon/rabbit/android/util/NetworkUtils$CellularState;", "getNetworkConnectionType", "getNetworkConnectivityObservable", "Lio/reactivex/rxjava3/core/Observable;", "getNetworkReachabilityObservable", "getValidatedCountryCode", "getWifiInfo", "Landroid/net/wifi/WifiInfo;", "getWifiState", "Lcom/amazon/rabbit/android/util/NetworkUtils$WifiState;", "hasDataConnectivity", "", "isAirplaneModeOn", "isConnectedCellular", "isConnectedWifi", "registerNetworkUpdates", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkConnectivityDelegatorImpl implements NetworkConnectivityDelegator, NetworkUtils {
    private final NetworkUtils delegate;

    @Inject
    public NetworkConnectivityDelegatorImpl(NetworkUtils delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void cacheValidatedCountryCountry(String p0) {
        this.delegate.cacheValidatedCountryCountry(p0);
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void checkNetworkConnection() throws NetworkFailureException {
        this.delegate.checkNetworkConnection();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void checkNetworkStatusAndNotify() {
        this.delegate.checkNetworkStatusAndNotify();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void checkReachability() {
        this.delegate.checkReachability();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void clearValidatedCountryCode() {
        this.delegate.clearValidatedCountryCode();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public String getCellularConnectionType() {
        return this.delegate.getCellularConnectionType();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public NetworkUtils.CellularState getCellularDataState() {
        return this.delegate.getCellularDataState();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public String getNetworkConnectionType() {
        return this.delegate.getNetworkConnectionType();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public Observable getNetworkConnectivityObservable() {
        return this.delegate.getNetworkConnectivityObservable();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public Observable getNetworkReachabilityObservable() {
        return this.delegate.getNetworkReachabilityObservable();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    @Deprecated
    public String getValidatedCountryCode() {
        return this.delegate.getValidatedCountryCode();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public WifiInfo getWifiInfo() {
        return this.delegate.getWifiInfo();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public NetworkUtils.WifiState getWifiState() {
        return this.delegate.getWifiState();
    }

    @Override // com.amazon.rabbit.android.payments.delegator.NetworkConnectivityDelegator, com.amazon.rabbit.android.util.NetworkUtils
    public boolean hasDataConnectivity() {
        return this.delegate.hasDataConnectivity();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public boolean hasDataConnectivity(boolean p0) {
        return this.delegate.hasDataConnectivity(p0);
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public boolean isAirplaneModeOn() {
        return this.delegate.isAirplaneModeOn();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public boolean isConnectedCellular() {
        return this.delegate.isConnectedCellular();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public boolean isConnectedWifi() {
        return this.delegate.isConnectedWifi();
    }

    @Override // com.amazon.rabbit.android.util.NetworkUtils
    public void registerNetworkUpdates() {
        this.delegate.registerNetworkUpdates();
    }
}
