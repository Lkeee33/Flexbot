package com.amazon.rabbit.android.business.tasks.login;

/* JADX INFO: loaded from: classes28.dex */
public class RegionNotUpdatedException extends Exception {
    private Integer mErrorCode;

    public RegionNotUpdatedException() {
    }

    public RegionNotUpdatedException(String str) {
        super(str);
    }

    public RegionNotUpdatedException(String str, Integer num) {
        super(str);
        this.mErrorCode = num;
    }

    public RegionNotUpdatedException(Throwable th) {
        super(th);
    }
}
