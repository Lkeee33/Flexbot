package com.amazon.identity.auth.device.api;

import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum AuthenticationType {
    None(StandardDeliveryMetrics.NONE, false),
    DeviceAuthenticator("DeviceAuthenticator", false),
    ADPAuthenticator("ADPAuthenticator", false),
    OAuth("OAuth", true);

    private final boolean mRequireHttps;
    private final String mValue;

    AuthenticationType(String str, boolean z2) {
        this.mValue = str;
        this.mRequireHttps = z2;
    }

    @FireOsSdk
    public static AuthenticationType parse(String str) {
        if (str == null) {
            return null;
        }
        for (AuthenticationType authenticationType : values()) {
            if (str.equals(authenticationType.getValue())) {
                return authenticationType;
            }
        }
        return null;
    }

    @FireOsSdk
    public String getValue() {
        return this.mValue;
    }

    @Deprecated
    public boolean requireHttps() {
        return this.mRequireHttps;
    }
}
