package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
interface BitrateAdjuster {
    int getAdjustedBitrateBps();

    double getAdjustedFramerateFps();

    void reportEncodedFrame(int i2);

    void setTargets(int i2, double d2);
}
