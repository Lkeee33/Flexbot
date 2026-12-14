package com.scandit.datacapture.core.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinderLineStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class RectangularViewfinderLineStyleKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RectangularViewfinderLineStyle.values().length];
            try {
                iArr[RectangularViewfinderLineStyle.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RectangularViewfinderLineStyle.BOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NativeRectangularViewfinderLineStyle.values().length];
            try {
                iArr2[NativeRectangularViewfinderLineStyle.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NativeRectangularViewfinderLineStyle.BOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final RectangularViewfinderLineStyle fromNative(NativeRectangularViewfinderLineStyle nativeRectangularViewfinderLineStyle) {
        Intrinsics.checkNotNullParameter(nativeRectangularViewfinderLineStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[nativeRectangularViewfinderLineStyle.ordinal()];
        if (i2 == 1) {
            return RectangularViewfinderLineStyle.LIGHT;
        }
        if (i2 == 2) {
            return RectangularViewfinderLineStyle.BOLD;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final NativeRectangularViewfinderLineStyle toNative(RectangularViewfinderLineStyle rectangularViewfinderLineStyle) {
        Intrinsics.checkNotNullParameter(rectangularViewfinderLineStyle, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[rectangularViewfinderLineStyle.ordinal()];
        if (i2 == 1) {
            return NativeRectangularViewfinderLineStyle.LIGHT;
        }
        if (i2 == 2) {
            return NativeRectangularViewfinderLineStyle.BOLD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
