package androidx.media3.common;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.media3.common.util.UnstableApi;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class VideoFrameProcessingException extends Exception {
    public final long presentationTimeUs;

    public VideoFrameProcessingException(String str) {
        this(str, C.TIME_UNSET);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, long j2) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(getPresentationTimeUsString(j2));
        super(sbM.toString());
        this.presentationTimeUs = j2;
    }

    public VideoFrameProcessingException(String str, Throwable th) {
        this(str, th, C.TIME_UNSET);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, Throwable th, long j2) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(getPresentationTimeUsString(j2));
        super(sbM.toString(), th);
        this.presentationTimeUs = j2;
    }

    public VideoFrameProcessingException(Throwable th) {
        this(th, C.TIME_UNSET);
    }

    public VideoFrameProcessingException(Throwable th, long j2) {
        super(getPresentationTimeUsString(j2), th);
        this.presentationTimeUs = j2;
    }

    public static VideoFrameProcessingException from(Exception exc) {
        return from(exc, C.TIME_UNSET);
    }

    public static VideoFrameProcessingException from(Exception exc, long j2) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j2);
    }

    private static String getPresentationTimeUsString(long j2) {
        return j2 == C.TIME_UNSET ? " @UNSET" : AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, " @");
    }
}
