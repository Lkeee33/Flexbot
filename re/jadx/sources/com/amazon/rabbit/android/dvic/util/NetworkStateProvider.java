package com.amazon.rabbit.android.dvic.util;

import com.amazon.rabbit.android.util.NetworkUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkStateProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\r\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/util/NetworkStateProvider;", "", "cellularDataState", "Lcom/amazon/rabbit/android/util/NetworkUtils$CellularState;", "getCellularDataState", "()Lcom/amazon/rabbit/android/util/NetworkUtils$CellularState;", "wifiState", "Lcom/amazon/rabbit/android/util/NetworkUtils$WifiState;", "getWifiState", "()Lcom/amazon/rabbit/android/util/NetworkUtils$WifiState;", "isAirplaneModeOn", "", "()Z", "hasDataConnectivity", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkStateProvider {
    NetworkUtils.CellularState getCellularDataState();

    NetworkUtils.WifiState getWifiState();

    boolean hasDataConnectivity();

    boolean isAirplaneModeOn();
}
