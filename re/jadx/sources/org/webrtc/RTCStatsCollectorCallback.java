package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface RTCStatsCollectorCallback {
    @CalledByNative
    void onStatsDelivered(RTCStatsReport rTCStatsReport);
}
