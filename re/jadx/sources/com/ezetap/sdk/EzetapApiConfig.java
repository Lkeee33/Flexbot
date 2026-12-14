package com.ezetap.sdk;

/* JADX INFO: loaded from: classes27.dex */
public final class EzetapApiConfig {
    public String appKey;
    public final EzeConstants$LoginAuthMode authMode;
    public final String currencyCode;
    public final String merchantName;
    public final String mode;
    public boolean captureSignature = false;
    public EzeConstants$CommunicationChannel preferredChannel = EzeConstants$CommunicationChannel.NONE;

    public EzetapApiConfig(EzeConstants$LoginAuthMode ezeConstants$LoginAuthMode, String str, String str2, String str3, String str4) {
        this.authMode = ezeConstants$LoginAuthMode;
        this.appKey = str;
        this.merchantName = str2;
        this.currencyCode = str3;
        this.mode = str4;
    }
}
