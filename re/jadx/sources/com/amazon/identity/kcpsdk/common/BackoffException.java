package com.amazon.identity.kcpsdk.common;

import com.amazon.identity.auth.device.n2;
import java.io.IOException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class BackoffException extends IOException {
    private final n2 mBackoffInfo;
    private final int mErrorCode;
    private final String mErrorMsg;

    public BackoffException(String str, n2 n2Var) {
        super(str);
        this.mErrorCode = -1;
        this.mErrorMsg = str;
        this.mBackoffInfo = n2Var;
    }
}
