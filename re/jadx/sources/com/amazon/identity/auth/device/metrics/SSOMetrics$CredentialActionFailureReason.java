package com.amazon.identity.auth.device.metrics;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum SSOMetrics$CredentialActionFailureReason {
    RequestTimeOut("RequestTimeOut"),
    DidnotReturnAuthToken("DidnotReturnAuthToken"),
    UnrecognizedFailure("UnrecognizedFailure");

    private final String mName;

    SSOMetrics$CredentialActionFailureReason(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }
}
