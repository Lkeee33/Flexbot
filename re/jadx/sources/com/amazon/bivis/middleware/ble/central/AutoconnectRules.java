package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CentralConnectivityManagerImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/AutoconnectRules;", "", "distanceThreshold", "", "vehicleId", "", "serviceUuid", "Ljava/util/UUID;", "<init>", "(DLjava/lang/String;Ljava/util/UUID;)V", "matches", "", "scanResult", "Landroid/bluetooth/le/ScanResult;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class AutoconnectRules {
    private final double distanceThreshold;
    private final UUID serviceUuid;
    private final String vehicleId;

    public AutoconnectRules(double d2, String str, UUID serviceUuid) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        this.distanceThreshold = d2;
        this.vehicleId = str;
        this.serviceUuid = serviceUuid;
    }

    public final boolean matches(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (!CentralConnectivityManagerImplKt.isConnectedVehicle(scanResult, this.serviceUuid) || CentralConnectivityManagerImplKt.getDistance(scanResult) >= this.distanceThreshold) {
            return false;
        }
        String str = this.vehicleId;
        if (str == null) {
            return true;
        }
        ScanRecord scanRecord = scanResult.getScanRecord();
        return Intrinsics.areEqual(str, scanRecord != null ? CentralConnectivityManagerImplKt.getVehicleId(scanRecord) : null);
    }
}
