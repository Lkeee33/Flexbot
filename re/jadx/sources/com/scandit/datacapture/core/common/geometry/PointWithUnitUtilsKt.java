package com.scandit.datacapture.core.common.geometry;

import com.scandit.datacapture.core.internal.module.serialization.NativeStructSerializer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PointWithUnitUtilsKt {
    public static final PointWithUnit PointWithUnit(float f2, float f3, MeasureUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new PointWithUnit(new FloatWithUnit(f2, unit), new FloatWithUnit(f3, unit));
    }

    public static final /* synthetic */ String toJson(PointWithUnit pointWithUnit) {
        Intrinsics.checkNotNullParameter(pointWithUnit, "<this>");
        String strPointWithUnitToJson = NativeStructSerializer.pointWithUnitToJson(pointWithUnit);
        Intrinsics.checkNotNullExpressionValue(strPointWithUnitToJson, "pointWithUnitToJson(...)");
        return strPointWithUnitToJson;
    }
}
