package com.amazon.rabbit.android.data.device.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class VibratePattern {

    @SerializedName("repeatCount")
    private long repeatCount;

    @SerializedName("vibrateOffMilliseconds")
    private long vibrateOffMilliseconds;

    @SerializedName("vibrateOnMilliseconds")
    private long vibrateOnMilliseconds;

    public boolean canEqual(Object obj) {
        return obj instanceof VibratePattern;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VibratePattern)) {
            return false;
        }
        VibratePattern vibratePattern = (VibratePattern) obj;
        return vibratePattern.canEqual(this) && getVibrateOnMilliseconds() == vibratePattern.getVibrateOnMilliseconds() && getVibrateOffMilliseconds() == vibratePattern.getVibrateOffMilliseconds() && getRepeatCount() == vibratePattern.getRepeatCount();
    }

    public long[] generateVibratePattern() {
        long j2 = this.repeatCount;
        int i2 = j2 > 0 ? ((int) (j2 * 2)) + 1 : 1;
        long[] jArr = new long[i2];
        jArr[0] = 0;
        for (int i3 = 1; i3 < i2 - 1; i3 += 2) {
            jArr[i3] = this.vibrateOnMilliseconds;
            jArr[i3 + 1] = this.vibrateOffMilliseconds;
        }
        return jArr;
    }

    public long getRepeatCount() {
        return this.repeatCount;
    }

    public long getVibrateOffMilliseconds() {
        return this.vibrateOffMilliseconds;
    }

    public long getVibrateOnMilliseconds() {
        return this.vibrateOnMilliseconds;
    }

    public int hashCode() {
        long vibrateOnMilliseconds = getVibrateOnMilliseconds();
        long vibrateOffMilliseconds = getVibrateOffMilliseconds();
        int i2 = ((((int) (vibrateOnMilliseconds ^ (vibrateOnMilliseconds >>> 32))) + 59) * 59) + ((int) (vibrateOffMilliseconds ^ (vibrateOffMilliseconds >>> 32)));
        long repeatCount = getRepeatCount();
        return (i2 * 59) + ((int) ((repeatCount >>> 32) ^ repeatCount));
    }

    public void setRepeatCount(long j2) {
        this.repeatCount = j2;
    }

    public void setVibrateOffMilliseconds(long j2) {
        this.vibrateOffMilliseconds = j2;
    }

    public void setVibrateOnMilliseconds(long j2) {
        this.vibrateOnMilliseconds = j2;
    }
}
