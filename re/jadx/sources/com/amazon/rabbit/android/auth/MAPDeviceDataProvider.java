package com.amazon.rabbit.android.auth;

import android.content.Context;
import com.amazon.identity.auth.device.api.DeviceDataKeys;
import com.amazon.identity.auth.device.api.DeviceDataStore;
import com.amazon.identity.auth.device.api.DeviceDataStoreException;
import com.amazon.rabbit.android.business.authentication.DeviceDataProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPDeviceDataProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/auth/MAPDeviceDataProvider;", "Lcom/amazon/rabbit/android/business/authentication/DeviceDataProvider;", "deviceDataStore", "Lcom/amazon/identity/auth/device/api/DeviceDataStore;", "<init>", "(Lcom/amazon/identity/auth/device/api/DeviceDataStore;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getDeviceType", "", "getDeviceSerialNumber", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MAPDeviceDataProvider implements DeviceDataProvider {
    private final DeviceDataStore deviceDataStore;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public MAPDeviceDataProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceDataStore deviceDataStore = DeviceDataStore.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(deviceDataStore, "getInstance(...)");
        this(deviceDataStore);
    }

    public MAPDeviceDataProvider(DeviceDataStore deviceDataStore) {
        Intrinsics.checkNotNullParameter(deviceDataStore, "deviceDataStore");
        this.deviceDataStore = deviceDataStore;
    }

    @Override // com.amazon.rabbit.android.business.authentication.DeviceDataProvider
    public String getDeviceSerialNumber() throws DeviceDataStoreException {
        String value = this.deviceDataStore.getValue(DeviceDataKeys.KEY_DEVICE_SERIAL_NUMBER);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @Override // com.amazon.rabbit.android.business.authentication.DeviceDataProvider
    public String getDeviceType() throws DeviceDataStoreException {
        String value = this.deviceDataStore.getValue(DeviceDataKeys.KEY_DEVICE_TYPE);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
}
