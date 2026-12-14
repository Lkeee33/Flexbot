package com.scandit.datacapture.core.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinderStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class RectangularViewfinderStyleKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RectangularViewfinderStyle.values().length];
            try {
                iArr[RectangularViewfinderStyle.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RectangularViewfinderStyle.ROUNDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeRectangularViewfinderStyle.values().length];
            try {
                iArr2[NativeRectangularViewfinderStyle.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NativeRectangularViewfinderStyle.ROUNDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final RectangularViewfinderStyle fromNative(NativeRectangularViewfinderStyle nativeRectangularViewfinderStyle) {
        Intrinsics.checkNotNullParameter(nativeRectangularViewfinderStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[nativeRectangularViewfinderStyle.ordinal()];
        if (i2 == 1) {
            return RectangularViewfinderStyle.SQUARE;
        }
        if (i2 == 2) {
            return RectangularViewfinderStyle.ROUNDED;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final NativeRectangularViewfinderStyle toNative(RectangularViewfinderStyle rectangularViewfinderStyle) {
        Intrinsics.checkNotNullParameter(rectangularViewfinderStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[rectangularViewfinderStyle.ordinal()];
        if (i2 == 1) {
            return NativeRectangularViewfinderStyle.SQUARE;
        }
        if (i2 == 2) {
            return NativeRectangularViewfinderStyle.ROUNDED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
