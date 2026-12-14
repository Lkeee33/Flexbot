package com.amazon.switchyard.sdk.core.exception;

/* JADX INFO: loaded from: classes18.dex */
public class SwitchYardHttpException extends Exception {
    private int httpResponseCode;

    public SwitchYardHttpException(String str, int i2) {
        super(str);
        this.httpResponseCode = i2;
    }

    public SwitchYardHttpException(String str, Throwable th) {
        super(str, th);
        this.httpResponseCode = 0;
    }

    public SwitchYardHttpException(Throwable th) {
        super(th);
        this.httpResponseCode = 0;
    }

    public SwitchYardHttpException(Throwable th, int i2) {
        super(th);
        this.httpResponseCode = i2;
    }

    public int getHttpResponseCode() {
        return this.httpResponseCode;
    }
}
