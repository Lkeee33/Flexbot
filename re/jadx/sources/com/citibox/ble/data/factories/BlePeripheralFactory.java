package com.citibox.ble.data.factories;

import com.citibox.ble.data.datasources.device.DeviceResource;
import com.citibox.ble.log.LogLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlePeripheralFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/citibox/ble/data/factories/BlePeripheralFactory;", "", "buildPeripheral", "Lcom/citibox/ble/data/datasources/device/DeviceResource;", "mac", "", "logLevel", "Lcom/citibox/ble/log/LogLevel;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface BlePeripheralFactory {

    /* JADX INFO: compiled from: BlePeripheralFactory.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ DeviceResource buildPeripheral$default(BlePeripheralFactory blePeripheralFactory, String str, LogLevel logLevel, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildPeripheral");
            }
            if ((i2 & 2) != 0) {
                logLevel = LogLevel.Warnings;
            }
            return blePeripheralFactory.buildPeripheral(str, logLevel);
        }
    }

    DeviceResource buildPeripheral(String mac, LogLevel logLevel);
}
