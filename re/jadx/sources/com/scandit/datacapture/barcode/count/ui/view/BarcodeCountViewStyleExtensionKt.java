package com.scandit.datacapture.barcode.count.ui.view;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountBasicOverlayStyle;
import com.scandit.datacapture.barcode.internal.module.serialization.NativeBarcodeEnumSerializer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountViewStyleExtensionKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BarcodeCountViewStyle.values().length];
            try {
                iArr[BarcodeCountViewStyle.DOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BarcodeCountViewStyle.ICON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeBarcodeCountBasicOverlayStyle.values().length];
            try {
                iArr2[NativeBarcodeCountBasicOverlayStyle.DOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NativeBarcodeCountBasicOverlayStyle.ICON.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final String toJson(BarcodeCountViewStyle barcodeCountViewStyle) {
        Intrinsics.checkNotNullParameter(barcodeCountViewStyle, "<this>");
        String strBarcodeCountBasicOverlayStyleToString = NativeBarcodeEnumSerializer.barcodeCountBasicOverlayStyleToString(toOverlayStyle(barcodeCountViewStyle));
        Intrinsics.checkNotNullExpressionValue(strBarcodeCountBasicOverlayStyleToString, "barcodeCountBasicOverlayStyleToString(...)");
        return strBarcodeCountBasicOverlayStyleToString;
    }

    public static final NativeBarcodeCountBasicOverlayStyle toOverlayStyle(BarcodeCountViewStyle barcodeCountViewStyle) {
        Intrinsics.checkNotNullParameter(barcodeCountViewStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[barcodeCountViewStyle.ordinal()];
        if (i2 == 1) {
            return NativeBarcodeCountBasicOverlayStyle.DOT;
        }
        if (i2 == 2) {
            return NativeBarcodeCountBasicOverlayStyle.ICON;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final BarcodeCountViewStyle toViewStyle(NativeBarcodeCountBasicOverlayStyle nativeBarcodeCountBasicOverlayStyle) {
        Intrinsics.checkNotNullParameter(nativeBarcodeCountBasicOverlayStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[nativeBarcodeCountBasicOverlayStyle.ordinal()];
        if (i2 == 1) {
            return BarcodeCountViewStyle.DOT;
        }
        if (i2 == 2) {
            return BarcodeCountViewStyle.ICON;
        }
        throw new NoWhenBranchMatchedException();
    }
}
