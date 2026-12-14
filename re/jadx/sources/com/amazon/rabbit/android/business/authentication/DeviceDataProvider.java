package com.amazon.rabbit.android.business.authentication;

import com.amazon.identity.auth.device.api.DeviceDataStoreException;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDataProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/authentication/DeviceDataProvider;", "", "getDeviceType", "", "getDeviceSerialNumber", "RabbitAndroidAuth-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceDataProvider {
    String getDeviceSerialNumber() throws DeviceDataStoreException;

    String getDeviceType() throws DeviceDataStoreException;
}
