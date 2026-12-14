package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
class DynamicBitrateAdjuster extends BaseBitrateAdjuster {
    private static final double BITRATE_ADJUSTMENT_MAX_SCALE = 4.0d;
    private static final double BITRATE_ADJUSTMENT_SEC = 3.0d;
    private static final int BITRATE_ADJUSTMENT_STEPS = 20;
    private static final double BITS_PER_BYTE = 8.0d;
    private int bitrateAdjustmentScaleExp;
    private double deviationBytes;
    private double timeSinceLastAdjustmentMs;

    private double getBitrateAdjustmentScale() {
        return Math.pow(4.0d, ((double) this.bitrateAdjustmentScaleExp) / 20.0d);
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return (int) (((double) this.targetBitrateBps) * getBitrateAdjustmentScale());
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void reportEncodedFrame(int i2) {
        double d2 = this.targetFramerateFps;
        if (d2 == 0.0d) {
            return;
        }
        int i3 = this.targetBitrateBps;
        double d3 = (((double) i2) - ((((double) i3) / 8.0d) / d2)) + this.deviationBytes;
        this.deviationBytes = d3;
        this.timeSinceLastAdjustmentMs = (1000.0d / d2) + this.timeSinceLastAdjustmentMs;
        double d4 = ((double) i3) / 8.0d;
        double d5 = 3.0d * d4;
        double dMin = Math.min(d3, d5);
        this.deviationBytes = dMin;
        double dMax = Math.max(dMin, -d5);
        this.deviationBytes = dMax;
        if (this.timeSinceLastAdjustmentMs <= 3000.0d) {
            return;
        }
        if (dMax > d4) {
            int i4 = this.bitrateAdjustmentScaleExp - ((int) ((dMax / d4) + 0.5d));
            this.bitrateAdjustmentScaleExp = i4;
            this.bitrateAdjustmentScaleExp = Math.max(i4, -20);
            this.deviationBytes = d4;
        } else {
            double d6 = -d4;
            if (dMax < d6) {
                int i5 = this.bitrateAdjustmentScaleExp + ((int) (((-dMax) / d4) + 0.5d));
                this.bitrateAdjustmentScaleExp = i5;
                this.bitrateAdjustmentScaleExp = Math.min(i5, 20);
                this.deviationBytes = d6;
            }
        }
        this.timeSinceLastAdjustmentMs = 0.0d;
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i2, double d2) {
        int i3 = this.targetBitrateBps;
        if (i3 > 0 && i2 < i3) {
            this.deviationBytes = (this.deviationBytes * ((double) i2)) / ((double) i3);
        }
        super.setTargets(i2, d2);
    }
}
