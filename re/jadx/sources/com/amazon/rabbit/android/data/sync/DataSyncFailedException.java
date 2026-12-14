package com.amazon.rabbit.android.data.sync;

/* JADX INFO: loaded from: classes28.dex */
public class DataSyncFailedException extends Exception {
    private static final long serialVersionUID = 1;
    private final int mErrorCode;

    public DataSyncFailedException(String str, int i2) {
        super(str);
        this.mErrorCode = i2;
    }

    public DataSyncFailedException(String str, Throwable th, int i2) {
        super(str, th);
        this.mErrorCode = i2;
    }

    public DataSyncFailedException(Throwable th, int i2) {
        super(th);
        this.mErrorCode = i2;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
