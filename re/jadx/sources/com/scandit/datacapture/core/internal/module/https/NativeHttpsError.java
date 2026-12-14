package com.scandit.datacapture.core.internal.module.https;

import a.G$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeHttpsError {
    final int code;
    final String domain;
    final String message;

    public NativeHttpsError(String str, int i2, String str2) {
        this.message = str;
        this.code = i2;
        this.domain = str2;
    }

    public int getCode() {
        return this.code;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getMessage() {
        return this.message;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeHttpsError{message=");
        sb.append(this.message);
        sb.append(",code=");
        sb.append(this.code);
        sb.append(",domain=");
        return G$$ExternalSyntheticOutline0.m(sb, this.domain, VectorFormat.DEFAULT_SUFFIX);
    }
}
