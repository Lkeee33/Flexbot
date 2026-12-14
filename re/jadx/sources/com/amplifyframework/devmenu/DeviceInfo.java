package com.amplifyframework.devmenu;

import a.F$$ExternalSyntheticOutline3;
import android.os.Build;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Locale;

/* JADX INFO: loaded from: classes18.dex */
public final class DeviceInfo {
    public boolean isEmulator() {
        return Build.DEVICE.toLowerCase(Locale.getDefault()).contains("generic") && Build.MODEL.toLowerCase(Locale.getDefault()).contains(MetricsConstants.ATTR_SDK);
    }

    public String toString() {
        Locale locale = Locale.US;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        int i2 = Build.VERSION.SDK_INT;
        String str4 = isEmulator() ? "Yes" : "No";
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Device Manufacturer: ", str, "\nDevice Model: ", str2, "\nAndroid System Version: ");
        F$$ExternalSyntheticOutline3.m(i2, str3, "\nSDK Version: ", "\nDevice is an Emulator: ", sbM);
        sbM.append(str4);
        return sbM.toString();
    }
}
