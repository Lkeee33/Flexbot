package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.internal.module.serialization.NativeEnumDeserializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/core/source/VideoResolutionDeserializer;", "", "", "json", "Lcom/scandit/datacapture/core/source/VideoResolution;", "fromJson", "(Ljava/lang/String;)Lcom/scandit/datacapture/core/source/VideoResolution;", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class VideoResolutionDeserializer {
    public static final VideoResolutionDeserializer INSTANCE = new VideoResolutionDeserializer();

    private VideoResolutionDeserializer() {
    }

    @JvmStatic
    public static final VideoResolution fromJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        VideoResolution videoResolutionVideoResolutionFromJsonString = NativeEnumDeserializer.videoResolutionFromJsonString(json);
        Intrinsics.checkNotNullExpressionValue(videoResolutionVideoResolutionFromJsonString, "videoResolutionFromJsonString(...)");
        return videoResolutionVideoResolutionFromJsonString;
    }
}
