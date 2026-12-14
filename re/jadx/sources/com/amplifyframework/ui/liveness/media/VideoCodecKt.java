package com.amplifyframework.ui.liveness.media;

import androidx.media3.common.MimeTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoCodec.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"mimeType", "", "Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "getMimeType", "(Lcom/amplifyframework/ui/liveness/media/VideoCodec;)Ljava/lang/String;", "liveness_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VideoCodecKt {
    public static final String getMimeType(VideoCodec videoCodec) {
        Intrinsics.checkNotNullParameter(videoCodec, "<this>");
        if (Intrinsics.areEqual(videoCodec, VideoCodec.H264.INSTANCE)) {
            return MimeTypes.VIDEO_H264;
        }
        if (Intrinsics.areEqual(videoCodec, VideoCodec.VP8.INSTANCE)) {
            return MimeTypes.VIDEO_VP8;
        }
        if (Intrinsics.areEqual(videoCodec, VideoCodec.VP9.INSTANCE)) {
            return MimeTypes.VIDEO_VP9;
        }
        throw new NoWhenBranchMatchedException();
    }
}
