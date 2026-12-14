package com.amazon.camel.droid.common.exceptions;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class CamelCoreException extends Exception {
    private CamelErrorCode camelErrorCode;

    public CamelCoreException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CamelCoreException(String str, CamelErrorCode camelErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(camelErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString());
        this.camelErrorCode = camelErrorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CamelCoreException(String str, Throwable th, CamelErrorCode camelErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(camelErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString(), th);
        this.camelErrorCode = camelErrorCode;
    }

    public CamelErrorCode getCamelErrorCode() {
        return this.camelErrorCode;
    }
}
