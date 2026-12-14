package com.scandit.datacapture.barcode.ui.overlay;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCaptureOverlayStyleKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BarcodeCaptureOverlayStyle.values().length];
            try {
                iArr[BarcodeCaptureOverlayStyle.FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeBarcodeCaptureOverlayStyle.values().length];
            try {
                iArr2[NativeBarcodeCaptureOverlayStyle.FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final BarcodeCaptureOverlayStyle fromNative(NativeBarcodeCaptureOverlayStyle nativeBarcodeCaptureOverlayStyle) {
        Intrinsics.checkNotNullParameter(nativeBarcodeCaptureOverlayStyle, "<this>");
        if (WhenMappings.$EnumSwitchMapping$1[nativeBarcodeCaptureOverlayStyle.ordinal()] == 1) {
            return BarcodeCaptureOverlayStyle.FRAME;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final NativeBarcodeCaptureOverlayStyle toNative(BarcodeCaptureOverlayStyle barcodeCaptureOverlayStyle) {
        Intrinsics.checkNotNullParameter(barcodeCaptureOverlayStyle, "<this>");
        if (WhenMappings.$EnumSwitchMapping$0[barcodeCaptureOverlayStyle.ordinal()] == 1) {
            return NativeBarcodeCaptureOverlayStyle.FRAME;
        }
        throw new NoWhenBranchMatchedException();
    }
}
