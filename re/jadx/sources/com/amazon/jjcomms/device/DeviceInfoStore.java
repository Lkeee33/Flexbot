package com.amazon.jjcomms.device;

import com.amazon.jjcomms.datamodels.DeviceInfo;
import com.amazon.jjcomms.datamodels.DeviceType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceInfoStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/amazon/jjcomms/device/DeviceInfoStore;", "", "saveDeviceInfo", "", "info", "Lcom/amazon/jjcomms/datamodels/DeviceInfo;", "getDeviceInfo", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "clearDeviceInfo", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceInfoStore {
    DeviceInfo clearDeviceInfo(DeviceType type);

    DeviceInfo getDeviceInfo(DeviceType type);

    void saveDeviceInfo(DeviceInfo info);
}
