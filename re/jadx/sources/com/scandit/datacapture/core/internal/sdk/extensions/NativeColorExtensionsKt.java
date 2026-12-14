package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class NativeColorExtensionsKt {
    public static final int toInt(NativeColor nativeColor) {
        Intrinsics.checkNotNullParameter(nativeColor, "<this>");
        c cVar = c.f7044a;
        int iIntValue = ((Number) cVar.invoke(Float.valueOf(nativeColor.getA()))).intValue() << 24;
        int iIntValue2 = ((Number) cVar.invoke(Float.valueOf(nativeColor.getR()))).intValue() << 16;
        return ((Number) cVar.invoke(Float.valueOf(nativeColor.getB()))).intValue() | iIntValue | iIntValue2 | (((Number) cVar.invoke(Float.valueOf(nativeColor.getG()))).intValue() << 8);
    }

    public static final NativeColor toNativeColor(int i2) {
        d dVar = d.f7045a;
        return new NativeColor(((Number) dVar.invoke(Integer.valueOf((16711680 & i2) >>> 16))).floatValue(), ((Number) dVar.invoke(Integer.valueOf((65280 & i2) >>> 8))).floatValue(), ((Number) dVar.invoke(Integer.valueOf(i2 & 255))).floatValue(), ((Number) dVar.invoke(Integer.valueOf(((-16777216) & i2) >>> 24))).floatValue());
    }
}
