package com.scandit.datacapture.core.internal.sdk.ocr;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeTextRecognizerSettings {
    final boolean combineCapturedTextsIntoSingleResult;
    final float maximumLineHeight;
    final float minimumLineHeight;

    public NativeTextRecognizerSettings(float f2, float f3, boolean z2) {
        this.minimumLineHeight = f2;
        this.maximumLineHeight = f3;
        this.combineCapturedTextsIntoSingleResult = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeTextRecognizerSettings)) {
            return false;
        }
        NativeTextRecognizerSettings nativeTextRecognizerSettings = (NativeTextRecognizerSettings) obj;
        return this.minimumLineHeight == nativeTextRecognizerSettings.minimumLineHeight && this.maximumLineHeight == nativeTextRecognizerSettings.maximumLineHeight && this.combineCapturedTextsIntoSingleResult == nativeTextRecognizerSettings.combineCapturedTextsIntoSingleResult;
    }

    public boolean getCombineCapturedTextsIntoSingleResult() {
        return this.combineCapturedTextsIntoSingleResult;
    }

    public float getMaximumLineHeight() {
        return this.maximumLineHeight;
    }

    public float getMinimumLineHeight() {
        return this.minimumLineHeight;
    }

    public int hashCode() {
        return Format$$ExternalSyntheticOutline0.m(this.maximumLineHeight, Format$$ExternalSyntheticOutline0.m(this.minimumLineHeight, ErrorCode.SYNC_EES, 31), 31) + (this.combineCapturedTextsIntoSingleResult ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeTextRecognizerSettings{minimumLineHeight=");
        sb.append(this.minimumLineHeight);
        sb.append(",maximumLineHeight=");
        sb.append(this.maximumLineHeight);
        sb.append(",combineCapturedTextsIntoSingleResult=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.combineCapturedTextsIntoSingleResult, VectorFormat.DEFAULT_SUFFIX);
    }
}
