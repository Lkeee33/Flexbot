package com.amplifyframework.ui.liveness.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.ui.liveness.media.VideoCodec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessDetector.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/ui/liveness/ui/VideoOptions;", "", "codec", "Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "<init>", "(Lcom/amplifyframework/ui/liveness/media/VideoCodec;)V", "getCodec", "()Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoOptions {
    public static final int $stable = 8;
    private final VideoCodec codec;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoOptions() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public VideoOptions(VideoCodec codec) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.codec = codec;
    }

    public /* synthetic */ VideoOptions(VideoCodec videoCodec, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? VideoCodec.VP8.INSTANCE : videoCodec);
    }

    public static /* synthetic */ VideoOptions copy$default(VideoOptions videoOptions, VideoCodec videoCodec, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            videoCodec = videoOptions.codec;
        }
        return videoOptions.copy(videoCodec);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VideoCodec getCodec() {
        return this.codec;
    }

    public final VideoOptions copy(VideoCodec codec) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        return new VideoOptions(codec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VideoOptions) && Intrinsics.areEqual(this.codec, ((VideoOptions) other).codec);
    }

    public final VideoCodec getCodec() {
        return this.codec;
    }

    public int hashCode() {
        return this.codec.hashCode();
    }

    public String toString() {
        return "VideoOptions(codec=" + this.codec + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
