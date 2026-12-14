package com.amazon.camel.droid.serializers;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.camel.droid.common.exceptions.CamelErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class IdManagerException extends Exception {
    private CamelErrorCode camelErrorCode;

    public IdManagerException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IdManagerException(String str, CamelErrorCode camelErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(camelErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString());
        this.camelErrorCode = camelErrorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IdManagerException(String str, Throwable th, CamelErrorCode camelErrorCode) {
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
