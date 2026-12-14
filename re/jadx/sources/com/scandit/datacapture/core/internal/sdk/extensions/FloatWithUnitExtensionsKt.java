package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.common.geometry.MeasureUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class FloatWithUnitExtensionsKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MeasureUnit.values().length];
            try {
                iArr[MeasureUnit.PIXEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MeasureUnit.DIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MeasureUnit.FRACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final float toPixels(FloatWithUnit floatWithUnit, float f2, float f3) {
        Intrinsics.checkNotNullParameter(floatWithUnit, "<this>");
        MeasureUnit unit = floatWithUnit.getUnit();
        int i2 = unit == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        if (i2 == -1) {
            throw new IllegalStateException("Unit of a FloatWithUnit has to be non-null");
        }
        if (i2 == 1) {
            return floatWithUnit.getValue();
        }
        if (i2 == 2) {
            return floatWithUnit.getValue() * f3;
        }
        if (i2 == 3) {
            return floatWithUnit.getValue() * f2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
