package com.scandit.datacapture.core.internal.sdk.common;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeError {
    final int code;
    final String message;

    public NativeError(String str, int i2) {
        this.message = str;
        this.code = i2;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeError{message=");
        sb.append(this.message);
        sb.append(",code=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.code, sb);
    }
}
