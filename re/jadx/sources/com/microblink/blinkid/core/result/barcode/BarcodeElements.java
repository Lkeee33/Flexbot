package com.microblink.blinkid.core.result.barcode;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class BarcodeElements {
    public static final Companion Companion = new Companion(0);
    public final BarcodeElement[] barcodeElements;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/microblink/blinkid/core/result/barcode/BarcodeElements$Companion;", "", "<init>", "()V", "", "nativePointer", "", "index", "", "keyArray", "", "nativeGetBarcodeElement", "(JI[I)Ljava/lang/String;", "nativeGetBarcodeElementSize", "(J)I", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native String nativeGetBarcodeElement(long nativePointer, int index, int[] keyArray);

        private final native int nativeGetBarcodeElementSize(long nativePointer);

        public final BarcodeElements fromBarcodeElementsPointer$blinkid_core_distribute(long j2) {
            int iNativeGetBarcodeElementSize = nativeGetBarcodeElementSize(j2);
            BarcodeElement[] barcodeElementArr = new BarcodeElement[iNativeGetBarcodeElementSize];
            for (int i2 = 0; i2 < iNativeGetBarcodeElementSize; i2++) {
                int[] iArr = new int[1];
                barcodeElementArr[i2] = new BarcodeElement(BarcodeElementKey.getEntries().get(iArr[0]), BarcodeElements.Companion.nativeGetBarcodeElement(j2, i2, iArr));
            }
            return new BarcodeElements(barcodeElementArr);
        }
    }

    public BarcodeElements(BarcodeElement[] barcodeElements) {
        Intrinsics.checkNotNullParameter(barcodeElements, "barcodeElements");
        this.barcodeElements = barcodeElements;
    }

    public static BarcodeElements copy$default(BarcodeElements barcodeElements, BarcodeElement[] barcodeElements2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            barcodeElements2 = barcodeElements.barcodeElements;
        }
        barcodeElements.getClass();
        Intrinsics.checkNotNullParameter(barcodeElements2, "barcodeElements");
        return new BarcodeElements(barcodeElements2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BarcodeElements) && Intrinsics.areEqual(this.barcodeElements, ((BarcodeElements) obj).barcodeElements);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.barcodeElements);
    }

    public final String toString() {
        return "BarcodeElements(barcodeElements=" + Arrays.toString(this.barcodeElements) + ')';
    }
}
