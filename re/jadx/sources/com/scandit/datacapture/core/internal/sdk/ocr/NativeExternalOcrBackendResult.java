package com.scandit.datacapture.core.internal.sdk.ocr;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeExternalOcrBackendResult {
    final Quadrilateral location;
    final String value;

    public NativeExternalOcrBackendResult(String str, Quadrilateral quadrilateral) {
        this.value = str;
        this.location = quadrilateral;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeExternalOcrBackendResult)) {
            return false;
        }
        NativeExternalOcrBackendResult nativeExternalOcrBackendResult = (NativeExternalOcrBackendResult) obj;
        return this.value.equals(nativeExternalOcrBackendResult.value) && this.location.equals(nativeExternalOcrBackendResult.location);
    }

    public Quadrilateral getLocation() {
        return this.location;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.location.hashCode() + c$$ExternalSyntheticOutline0.m(ErrorCode.SYNC_EES, 31, this.value);
    }

    public String toString() {
        return "NativeExternalOcrBackendResult{value=" + this.value + ",location=" + this.location + VectorFormat.DEFAULT_SUFFIX;
    }
}
