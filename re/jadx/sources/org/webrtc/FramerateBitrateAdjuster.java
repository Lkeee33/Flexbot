package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
class FramerateBitrateAdjuster extends BaseBitrateAdjuster {
    private static final int DEFAULT_FRAMERATE_FPS = 30;

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i2, double d2) {
        this.targetFramerateFps = 30.0d;
        this.targetBitrateBps = (int) (((double) (i2 * 30)) / d2);
    }
}
