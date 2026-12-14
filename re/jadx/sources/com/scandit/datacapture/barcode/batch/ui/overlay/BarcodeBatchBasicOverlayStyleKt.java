package com.scandit.datacapture.barcode.batch.ui.overlay;

import com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlayStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeBatchBasicOverlayStyleKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BarcodeBatchBasicOverlayStyle.values().length];
            try {
                iArr[BarcodeBatchBasicOverlayStyle.FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BarcodeBatchBasicOverlayStyle.DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeBarcodeTrackingBasicOverlayStyle.values().length];
            try {
                iArr2[NativeBarcodeTrackingBasicOverlayStyle.FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NativeBarcodeTrackingBasicOverlayStyle.DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final BarcodeBatchBasicOverlayStyle fromNative(NativeBarcodeTrackingBasicOverlayStyle nativeBarcodeTrackingBasicOverlayStyle) {
        Intrinsics.checkNotNullParameter(nativeBarcodeTrackingBasicOverlayStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[nativeBarcodeTrackingBasicOverlayStyle.ordinal()];
        if (i2 == 1) {
            return BarcodeBatchBasicOverlayStyle.FRAME;
        }
        if (i2 == 2) {
            return BarcodeBatchBasicOverlayStyle.DOT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final NativeBarcodeTrackingBasicOverlayStyle toNative(BarcodeBatchBasicOverlayStyle barcodeBatchBasicOverlayStyle) {
        Intrinsics.checkNotNullParameter(barcodeBatchBasicOverlayStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[barcodeBatchBasicOverlayStyle.ordinal()];
        if (i2 == 1) {
            return NativeBarcodeTrackingBasicOverlayStyle.FRAME;
        }
        if (i2 == 2) {
            return NativeBarcodeTrackingBasicOverlayStyle.DOT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
