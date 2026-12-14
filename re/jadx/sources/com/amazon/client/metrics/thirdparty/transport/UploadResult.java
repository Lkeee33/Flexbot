package com.amazon.client.metrics.thirdparty.transport;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes23.dex */
public class UploadResult {
    public static final int CLIENT_ERROR = 3;
    public static final int CREDENTIALS_ERROR = 5;
    public static final int EMPTY_DATA_ERROR = 8;
    public static final int FAILURE = -1;
    public static final int ILLEGAL_STATE_ERROR = 9;
    public static final int IO_ERROR = 10;
    public static final int NETWORK_ERROR = 2;
    public static final int NO_USABLE_CONNECTION = 7;
    public static final int SERVER_ERROR = 4;
    public static final int SUCCESS = 1;
    public static final int UNEXPECTED_ERROR = 6;
    private Exception mExceptionThrown;
    private int mResponseCode;
    private int mUploadStatus;

    public UploadResult(int i2) {
        this(i2, -1, null);
    }

    public UploadResult(int i2, int i3) {
        this(i2, i3, null);
    }

    public UploadResult(int i2, int i3, Exception exc) {
        this.mUploadStatus = i2;
        this.mResponseCode = i3;
        this.mExceptionThrown = exc;
    }

    public UploadResult(int i2, Exception exc) {
        this(i2, -1, exc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UploadResult uploadResult = (UploadResult) obj;
            if (this.mUploadStatus != uploadResult.mUploadStatus || this.mResponseCode != uploadResult.mResponseCode) {
                return false;
            }
            Exception exc = this.mExceptionThrown;
            if (exc != null) {
                return exc.equals(uploadResult.mExceptionThrown);
            }
            if (uploadResult.mExceptionThrown == null) {
                return true;
            }
        }
        return false;
    }

    public Exception getExceptionThrown() {
        return this.mExceptionThrown;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public int getUploadStatus() {
        return this.mUploadStatus;
    }

    public int hashCode() {
        int i2 = ((this.mUploadStatus * 31) + this.mResponseCode) * 31;
        Exception exc = this.mExceptionThrown;
        return i2 + (exc != null ? exc.hashCode() : 0);
    }

    public String toString() {
        return "UploadResult{mUploadStatus=" + this.mUploadStatus + ", mResponseCode=" + this.mResponseCode + ", mExceptionThrown=" + this.mExceptionThrown + AbstractJsonLexerKt.END_OBJ;
    }
}
