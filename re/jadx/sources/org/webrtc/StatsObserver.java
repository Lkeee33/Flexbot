package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface StatsObserver {
    @CalledByNative
    void onComplete(StatsReport[] statsReportArr);
}
