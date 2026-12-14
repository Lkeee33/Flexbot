package com.scandit.datacapture.id.internal.module.data;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBlinkIdSettings {
    final NativeRecognitionModeFilter filter;
    final boolean scanUnsupportedBack;
    final boolean skipImagesOccludedByHand;

    public NativeBlinkIdSettings(NativeRecognitionModeFilter nativeRecognitionModeFilter, boolean z2, boolean z3) {
        this.filter = nativeRecognitionModeFilter;
        this.skipImagesOccludedByHand = z2;
        this.scanUnsupportedBack = z3;
    }

    public NativeRecognitionModeFilter getFilter() {
        return this.filter;
    }

    public boolean getScanUnsupportedBack() {
        return this.scanUnsupportedBack;
    }

    public boolean getSkipImagesOccludedByHand() {
        return this.skipImagesOccludedByHand;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeBlinkIdSettings{filter=");
        sb.append(this.filter);
        sb.append(",skipImagesOccludedByHand=");
        sb.append(this.skipImagesOccludedByHand);
        sb.append(",scanUnsupportedBack=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.scanUnsupportedBack, VectorFormat.DEFAULT_SUFFIX);
    }
}
