package com.microblink.core.image;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class NativeImageScreenOrientationKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageRotation.values().length];
            try {
                iArr[ImageRotation.Rotation0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageRotation.Rotation90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageRotation.Rotation180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageRotation.Rotation270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final NativeImageScreenOrientation toNativeImageOrientation(ImageRotation imageRotation) {
        Intrinsics.checkNotNullParameter(imageRotation, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[imageRotation.ordinal()];
        if (i2 == 1) {
            return NativeImageScreenOrientation.OrientationLandscapeRight;
        }
        if (i2 == 2) {
            return NativeImageScreenOrientation.OrientationPortrait;
        }
        if (i2 == 3) {
            return NativeImageScreenOrientation.OrientationLandscapeLeft;
        }
        if (i2 == 4) {
            return NativeImageScreenOrientation.OrientationPortraitUpside;
        }
        throw new NoWhenBranchMatchedException();
    }
}
