package com.amazon.switchyard.sdk.core.device;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwitchYardDeviceIdProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\nH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/switchyard/sdk/core/device/SwitchYardDeviceIdProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "deviceId", "", "getDeviceId", "Companion", "SwitchYardAndroidCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SwitchYardDeviceIdProvider {
    private static final String DEVICE_ID_KEY = "DEVICE_ID";
    private final Context context;
    private String deviceId;
    private final SharedPreferences sharedPreferences;

    public SwitchYardDeviceIdProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences("SwitchYardDeviceIdProvider", 0);
    }

    @SuppressLint({"HardwareIds"})
    public final String getDeviceId() {
        String str = this.deviceId;
        if (str != null) {
            return str;
        }
        String string = this.sharedPreferences.getString("DEVICE_ID", null);
        if (string == null || string.length() == 0) {
            string = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
            if (string == null || string.length() == 0) {
                throw new IllegalStateException("Received an empty or Null ID from Settings.Secure.ANDROID_ID");
            }
            MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, "DEVICE_ID", string);
        }
        this.deviceId = string;
        return string;
    }
}
