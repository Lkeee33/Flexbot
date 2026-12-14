package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface CapturerObserver {
    void onCapturerStarted(boolean z2);

    void onCapturerStopped();

    void onFrameCaptured(VideoFrame videoFrame);
}
