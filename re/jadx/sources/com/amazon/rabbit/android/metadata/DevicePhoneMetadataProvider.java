package com.amazon.rabbit.android.metadata;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.integ.DevicePhoneMetadata;
import com.amazon.rabbit.android.data.device.DeviceInformationProvider;
import com.amazon.rabbit.android.util.CellularStateUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicePhoneMetadataProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/metadata/DevicePhoneMetadataProvider;", "Lcom/amazon/rabbit/android/bunny/integ/DevicePhoneMetadata;", "cellularStateUtils", "Lcom/amazon/rabbit/android/util/CellularStateUtils;", "deviceInformationProvider", "Lcom/amazon/rabbit/android/data/device/DeviceInformationProvider;", "<init>", "(Lcom/amazon/rabbit/android/util/CellularStateUtils;Lcom/amazon/rabbit/android/data/device/DeviceInformationProvider;)V", "getPhoneCarrier", "", "isDevicePowerSaveModeEnabled", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DevicePhoneMetadataProvider implements DevicePhoneMetadata {
    public static final int $stable = 8;
    private final CellularStateUtils cellularStateUtils;
    private final DeviceInformationProvider deviceInformationProvider;

    public DevicePhoneMetadataProvider(CellularStateUtils cellularStateUtils, DeviceInformationProvider deviceInformationProvider) {
        Intrinsics.checkNotNullParameter(cellularStateUtils, "cellularStateUtils");
        Intrinsics.checkNotNullParameter(deviceInformationProvider, "deviceInformationProvider");
        this.cellularStateUtils = cellularStateUtils;
        this.deviceInformationProvider = deviceInformationProvider;
    }

    @Override // com.amazon.rabbit.android.bunny.integ.DevicePhoneMetadata
    public String getPhoneCarrier() {
        String carrierName = this.cellularStateUtils.getCarrierName();
        Intrinsics.checkNotNullExpressionValue(carrierName, "getCarrierName(...)");
        return carrierName;
    }

    @Override // com.amazon.rabbit.android.bunny.integ.DevicePhoneMetadata
    public boolean isDevicePowerSaveModeEnabled() {
        return this.deviceInformationProvider.isPowerSaveMode();
    }
}
