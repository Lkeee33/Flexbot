package com.amazon.identity.auth.device.metrics;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum SSOMetrics$AccountManagerFailure {
    BAD_ARGUMENTS(7, "BadArguments"),
    BAD_REQUEST(8, "BadRequest"),
    CANCELED(4, "Cancelled"),
    INVALID_RESPONSE(5, "InvalidResponse"),
    NETWORK_ERROR(3, "NetworkError"),
    REMOTE_EXCEPTION(1, "RemoteException"),
    UNSUPPORTED_OPERATION(6, "UnsupportedOperation"),
    UNRECOGNIZED(9, "UnrecognizedExternalError");

    private final int mErrorCode;
    private final String mName;

    SSOMetrics$AccountManagerFailure(int i2, String str) {
        this.mErrorCode = i2;
        this.mName = str;
    }

    public static SSOMetrics$AccountManagerFailure getFromAccountManagerErrorCode(int i2) {
        for (SSOMetrics$AccountManagerFailure sSOMetrics$AccountManagerFailure : values()) {
            if (sSOMetrics$AccountManagerFailure.getAccountManagerErrorCode() == i2) {
                return sSOMetrics$AccountManagerFailure;
            }
        }
        return UNRECOGNIZED;
    }

    public int getAccountManagerErrorCode() {
        return this.mErrorCode;
    }

    public String getName() {
        return this.mName;
    }
}
