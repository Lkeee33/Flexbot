package com.amazon.accesspoint.security.exception;

/* JADX INFO: loaded from: classes22.dex */
public class IOTDeviceException extends Exception {
    private String reason;

    public IOTDeviceException(String str) {
        super(str);
    }

    public IOTDeviceException(String str, String str2) {
        super(str);
        this.reason = str2;
    }

    public IOTDeviceException(String str, Throwable th) {
        super(str, th);
    }

    public String getReason() {
        return this.reason;
    }
}
