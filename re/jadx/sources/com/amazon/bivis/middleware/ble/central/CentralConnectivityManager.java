package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.le.ScanResult;
import com.amazon.bivis.middleware.messaging.ConnectivityManager;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: CentralConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u000b\u001a\u00020\fH&J\u001e\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/CentralConnectivityManager;", "Lcom/amazon/bivis/middleware/messaging/ConnectivityManager;", "states", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/bivis/middleware/ble/central/State;", "getStates", "()Lkotlinx/coroutines/flow/Flow;", "vehicleId", "", "getVehicleId", "()Ljava/lang/String;", "scan", "", "autoconnect", "distanceThreshold", "", "disconnect", "connect", "scanResult", "Landroid/bluetooth/le/ScanResult;", "terminate", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CentralConnectivityManager extends ConnectivityManager {

    /* JADX INFO: compiled from: CentralConnectivityManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void autoconnect$default(CentralConnectivityManager centralConnectivityManager, double d2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoconnect");
        }
        if ((i2 & 1) != 0) {
            d2 = 2.0d;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        centralConnectivityManager.autoconnect(d2, str);
    }

    void autoconnect(double distanceThreshold, String vehicleId);

    void connect(ScanResult scanResult);

    void disconnect();

    Flow<State> getStates();

    String getVehicleId();

    void scan();

    void terminate();
}
