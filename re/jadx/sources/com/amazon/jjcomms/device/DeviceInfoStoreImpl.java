package com.amazon.jjcomms.device;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import com.amazon.jjcomms.datamodels.DeviceInfo;
import com.amazon.jjcomms.datamodels.DeviceType;
import e.X0$$ExternalSyntheticLambda0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInfoStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/jjcomms/device/DeviceInfoStoreImpl;", "Lcom/amazon/jjcomms/device/DeviceInfoStore;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "saveDeviceInfo", "", "info", "Lcom/amazon/jjcomms/datamodels/DeviceInfo;", "getDeviceInfo", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "clearDeviceInfo", "getDeviceIdKey", "", "getMacAddressKey", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceInfoStoreImpl implements DeviceInfoStore {
    private final Application application;

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferences;

    public DeviceInfoStoreImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.sharedPreferences = LazyKt.lazy(new X0$$ExternalSyntheticLambda0(this, 2));
    }

    private final String getDeviceIdKey(DeviceType type) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("device_id_", type.getName());
    }

    private final String getMacAddressKey(DeviceType type) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("mac_address_", type.getName());
    }

    private final SharedPreferences getSharedPreferences() {
        Object value = this.sharedPreferences.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPreferences_delegate$lambda$0(DeviceInfoStoreImpl deviceInfoStoreImpl) {
        return deviceInfoStoreImpl.application.getSharedPreferences("remote_device_info", 0);
    }

    @Override // com.amazon.jjcomms.device.DeviceInfoStore
    public DeviceInfo clearDeviceInfo(DeviceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        DeviceInfo deviceInfo = getDeviceInfo(type);
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.remove(getDeviceIdKey(type));
        editorEdit.remove(getMacAddressKey(type));
        editorEdit.apply();
        return deviceInfo;
    }

    @Override // com.amazon.jjcomms.device.DeviceInfoStore
    public DeviceInfo getDeviceInfo(DeviceType type) {
        String string;
        Intrinsics.checkNotNullParameter(type, "type");
        String string2 = getSharedPreferences().getString(getDeviceIdKey(type), null);
        if (string2 == null || (string = getSharedPreferences().getString(getMacAddressKey(type), null)) == null) {
            return null;
        }
        return new DeviceInfo(string2, type, string);
    }

    @Override // com.amazon.jjcomms.device.DeviceInfoStore
    public void saveDeviceInfo(DeviceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putString(getDeviceIdKey(info.getType()), info.getName());
        editorEdit.putString(getMacAddressKey(info.getType()), info.getMacAddress());
        editorEdit.apply();
    }
}
