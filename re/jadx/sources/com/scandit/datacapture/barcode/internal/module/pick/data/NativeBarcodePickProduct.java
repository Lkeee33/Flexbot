package com.scandit.datacapture.barcode.internal.module.pick.data;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBarcodePickProduct {
    final String identifier;
    final int quantity;

    public NativeBarcodePickProduct(String str, int i2) {
        this.identifier = str;
        this.quantity = i2;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeBarcodePickProduct{identifier=");
        sb.append(this.identifier);
        sb.append(",quantity=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.quantity, sb);
    }
}
