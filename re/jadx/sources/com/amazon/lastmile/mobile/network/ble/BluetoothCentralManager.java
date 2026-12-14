package com.amazon.lastmile.mobile.network.ble;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BluetoothCentralManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralManager;", "", "scan", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/ble/Advertisement;", "filters", "", "Lcom/amazon/lastmile/mobile/network/ble/ScanFilter;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/lastmile/mobile/network/ble/ScanMode;", "getPeripheral", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothPeripheral;", "identifier", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothCentralManager {

    /* JADX INFO: compiled from: BluetoothCentralManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Flow scan$default(BluetoothCentralManager bluetoothCentralManager, List list, ScanMode scanMode, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scan");
        }
        if ((i2 & 1) != 0) {
            list = null;
        }
        if ((i2 & 2) != 0) {
            scanMode = ScanMode.BALANCED;
        }
        return bluetoothCentralManager.scan(list, scanMode);
    }

    BluetoothPeripheral getPeripheral(String identifier);

    Flow<Advertisement> scan(List<? extends ScanFilter> filters, ScanMode mode);
}
