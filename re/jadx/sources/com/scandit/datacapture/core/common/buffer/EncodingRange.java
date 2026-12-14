package com.scandit.datacapture.core.common.buffer;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class EncodingRange {
    final int endIndex;
    final String ianaName;
    final int startIndex;

    public EncodingRange(String str, int i2, int i3) {
        this.ianaName = str;
        this.startIndex = i2;
        this.endIndex = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EncodingRange)) {
            return false;
        }
        EncodingRange encodingRange = (EncodingRange) obj;
        return this.ianaName.equals(encodingRange.ianaName) && this.startIndex == encodingRange.startIndex && this.endIndex == encodingRange.endIndex;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public String getIanaName() {
        return this.ianaName;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        return ((c$$ExternalSyntheticOutline0.m(ErrorCode.SYNC_EES, 31, this.ianaName) + this.startIndex) * 31) + this.endIndex;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EncodingRange{ianaName=");
        sb.append(this.ianaName);
        sb.append(",startIndex=");
        sb.append(this.startIndex);
        sb.append(",endIndex=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.endIndex, sb);
    }
}
