package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface VideoSink {
    @CalledByNative
    void onFrame(VideoFrame videoFrame);
}
