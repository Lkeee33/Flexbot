package com.scandit.datacapture.id.internal.module.data;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeRecognitionModeFilter {
    final boolean enableBarcodeId;
    final boolean enableFullDocumentRecognition;
    final boolean enableMrzId;
    final boolean enableMrzPassport;
    final boolean enableMrzVisa;
    final boolean enablePhotoId;

    public NativeRecognitionModeFilter(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.enableMrzId = z2;
        this.enableMrzVisa = z3;
        this.enableMrzPassport = z4;
        this.enablePhotoId = z5;
        this.enableBarcodeId = z6;
        this.enableFullDocumentRecognition = z7;
    }

    public boolean getEnableBarcodeId() {
        return this.enableBarcodeId;
    }

    public boolean getEnableFullDocumentRecognition() {
        return this.enableFullDocumentRecognition;
    }

    public boolean getEnableMrzId() {
        return this.enableMrzId;
    }

    public boolean getEnableMrzPassport() {
        return this.enableMrzPassport;
    }

    public boolean getEnableMrzVisa() {
        return this.enableMrzVisa;
    }

    public boolean getEnablePhotoId() {
        return this.enablePhotoId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeRecognitionModeFilter{enableMrzId=");
        sb.append(this.enableMrzId);
        sb.append(",enableMrzVisa=");
        sb.append(this.enableMrzVisa);
        sb.append(",enableMrzPassport=");
        sb.append(this.enableMrzPassport);
        sb.append(",enablePhotoId=");
        sb.append(this.enablePhotoId);
        sb.append(",enableBarcodeId=");
        sb.append(this.enableBarcodeId);
        sb.append(",enableFullDocumentRecognition=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.enableFullDocumentRecognition, VectorFormat.DEFAULT_SUFFIX);
    }
}
