package org.webrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes21.dex */
class NativeAndroidVideoTrackSource {
    private final long nativeAndroidVideoTrackSource;

    public NativeAndroidVideoTrackSource(long j2) {
        this.nativeAndroidVideoTrackSource = j2;
    }

    @CalledByNative
    public static VideoProcessor.FrameAdaptationParameters createFrameAdaptationParameters(int i2, int i3, int i4, int i5, int i6, int i7, long j2, boolean z2) {
        return new VideoProcessor.FrameAdaptationParameters(i2, i3, i4, i5, i6, i7, j2, z2);
    }

    @Nullable
    private static native VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long j2, int i2, int i3, int i4, long j3);

    private static native void nativeAdaptOutputFormat(long j2, int i2, int i3, @Nullable Integer num, int i4, int i5, @Nullable Integer num2, @Nullable Integer num3);

    private static native void nativeOnFrameCaptured(long j2, int i2, long j3, VideoFrame.Buffer buffer);

    private static native void nativeSetIsScreencast(long j2, boolean z2);

    private static native void nativeSetState(long j2, boolean z2);

    @Nullable
    public VideoProcessor.FrameAdaptationParameters adaptFrame(VideoFrame videoFrame) {
        return nativeAdaptFrame(this.nativeAndroidVideoTrackSource, videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation(), videoFrame.getTimestampNs());
    }

    public void adaptOutputFormat(VideoSource.AspectRatio aspectRatio, @Nullable Integer num, VideoSource.AspectRatio aspectRatio2, @Nullable Integer num2, @Nullable Integer num3) {
        nativeAdaptOutputFormat(this.nativeAndroidVideoTrackSource, aspectRatio.width, aspectRatio.height, num, aspectRatio2.width, aspectRatio2.height, num2, num3);
    }

    public void onFrameCaptured(VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.nativeAndroidVideoTrackSource, videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer());
    }

    public void setIsScreencast(boolean z2) {
        nativeSetIsScreencast(this.nativeAndroidVideoTrackSource, z2);
    }

    public void setState(boolean z2) {
        nativeSetState(this.nativeAndroidVideoTrackSource, z2);
    }
}
