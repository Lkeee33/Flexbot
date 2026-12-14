package com.amazon.rabbit.android.data.device;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface DeviceInformationProvider {
    BluetoothSupport getBluetoothSupport();

    int getCurrentBatteryPercentage();

    String getDeviceFirmwareVersion();

    String getDeviceFontScale();

    String getDeviceManufacturer();

    String getDeviceModel();

    String getDeviceOS();

    default String getDeviceRam() {
        return "";
    }

    double getDeviceRamSize();

    String getLastLoggedInTransporterId();

    String getPhoneNumberCountryCode();

    @Nullable
    String getPreferredAbi();

    @Nullable
    String getWifi5GHzBandSupport();

    boolean hasCellularConnectivity();

    boolean isCharging();

    boolean isPowerSaveMode();

    void setLastLoggedInTransporterId(String str);
}
