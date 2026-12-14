package com.amazon.rabbit.android.util;

import android.net.wifi.WifiInfo;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import io.reactivex.rxjava3.core.Observable;

/* JADX INFO: loaded from: classes12.dex */
public interface NetworkUtils {

    public enum CellularState {
        ENABLED("true"),
        DISABLED("false"),
        UNKNOWN("unknown");

        String isCellularEnabled;

        CellularState(String str) {
            this.isCellularEnabled = str;
        }

        public String getIsCellularEnabled() {
            return this.isCellularEnabled;
        }
    }

    public enum WifiState {
        ENABLED("true"),
        DISABLED("false"),
        UNKNOWN("unknown");

        String isWifiEnabled;

        WifiState(String str) {
            this.isWifiEnabled = str;
        }

        public String getIsWifiEnabled() {
            return this.isWifiEnabled;
        }
    }

    default void addNetworkMetricsAndStartTimer(RabbitMetric rabbitMetric, String str, String str2, String str3) {
    }

    default void addNetworkTypeMetrics(RabbitMetric rabbitMetric) {
    }

    void cacheValidatedCountryCountry(String str);

    void checkNetworkConnection() throws NetworkFailureException;

    void checkNetworkStatusAndNotify();

    void checkReachability();

    void clearValidatedCountryCode();

    String getCellularConnectionType();

    CellularState getCellularDataState();

    String getNetworkConnectionType();

    Observable<Boolean> getNetworkConnectivityObservable();

    Observable<Boolean> getNetworkReachabilityObservable();

    @Deprecated
    String getValidatedCountryCode();

    WifiInfo getWifiInfo();

    WifiState getWifiState();

    boolean hasDataConnectivity();

    boolean hasDataConnectivity(boolean z2);

    boolean isAirplaneModeOn();

    boolean isConnectedCellular();

    boolean isConnectedWifi();

    void registerNetworkUpdates();
}
