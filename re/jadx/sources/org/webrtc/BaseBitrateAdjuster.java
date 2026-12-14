package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
class BaseBitrateAdjuster implements BitrateAdjuster {
    protected int targetBitrateBps;
    protected double targetFramerateFps;

    @Override // org.webrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return this.targetBitrateBps;
    }

    @Override // org.webrtc.BitrateAdjuster
    public double getAdjustedFramerateFps() {
        return this.targetFramerateFps;
    }

    @Override // org.webrtc.BitrateAdjuster
    public void reportEncodedFrame(int i2) {
    }

    @Override // org.webrtc.BitrateAdjuster
    public void setTargets(int i2, double d2) {
        this.targetBitrateBps = i2;
        this.targetFramerateFps = d2;
    }
}
