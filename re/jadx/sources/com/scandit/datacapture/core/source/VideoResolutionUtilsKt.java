package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.internal.module.serialization.NativeEnumSerializer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class VideoResolutionUtilsKt {
    public static final /* synthetic */ String toJson(VideoResolution videoResolution) {
        Intrinsics.checkNotNullParameter(videoResolution, "<this>");
        String strVideoResolutionToString = NativeEnumSerializer.videoResolutionToString(videoResolution);
        Intrinsics.checkNotNullExpressionValue(strVideoResolutionToString, "videoResolutionToString(...)");
        return strVideoResolutionToString;
    }
}
