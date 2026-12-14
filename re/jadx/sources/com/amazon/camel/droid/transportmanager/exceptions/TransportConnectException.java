package com.amazon.camel.droid.transportmanager.exceptions;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.camel.droid.common.exceptions.CamelErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class TransportConnectException extends Exception {
    private CamelErrorCode camelErrorCode;

    public TransportConnectException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TransportConnectException(String str, CamelErrorCode camelErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(camelErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString());
        this.camelErrorCode = camelErrorCode;
    }

    public TransportConnectException(String str, Throwable th) {
        super(str, th);
    }
}
