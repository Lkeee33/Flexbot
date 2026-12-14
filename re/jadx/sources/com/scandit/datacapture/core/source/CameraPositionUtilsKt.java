package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.internal.module.serialization.NativeEnumSerializer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class CameraPositionUtilsKt {
    public static final /* synthetic */ String toJson(CameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "<this>");
        String strCameraPositionToString = NativeEnumSerializer.cameraPositionToString(cameraPosition);
        Intrinsics.checkNotNullExpressionValue(strCameraPositionToString, "cameraPositionToString(...)");
        return strCameraPositionToString;
    }
}
