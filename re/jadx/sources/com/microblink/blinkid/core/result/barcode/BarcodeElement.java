package com.microblink.blinkid.core.result.barcode;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class BarcodeElement {
    public final BarcodeElementKey key;
    public final String value;

    public BarcodeElement(BarcodeElementKey key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
    }

    public static BarcodeElement copy$default(BarcodeElement barcodeElement, BarcodeElementKey key, String value, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = barcodeElement.key;
        }
        if ((i2 & 2) != 0) {
            value = barcodeElement.value;
        }
        barcodeElement.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new BarcodeElement(key, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeElement)) {
            return false;
        }
        BarcodeElement barcodeElement = (BarcodeElement) obj;
        return this.key == barcodeElement.key && Intrinsics.areEqual(this.value, barcodeElement.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BarcodeElement(key=");
        sb.append(this.key);
        sb.append(", value=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, sb);
    }
}
