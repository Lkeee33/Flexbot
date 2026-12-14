package com.amazon.minerva.client.thirdparty.configuration;

import android.util.Log;

/* JADX INFO: loaded from: classes26.dex */
public class ThrottleConfiguration {
    private static final String TAG = "ThrottleConfiguration";
    private int mDefaultThrottleCreditHour;
    private int mMaxThrottleCredit;
    private int mThrottleSwitch;

    public ThrottleConfiguration(int i2, int i3, int i4) {
        if (isValidInput(i2, i3, i4)) {
            this.mThrottleSwitch = i2;
            this.mMaxThrottleCredit = i3;
            this.mDefaultThrottleCreditHour = i4;
        }
    }

    public ThrottleConfiguration(int i2, int i3, int i4, ThrottleConfiguration throttleConfiguration) {
        if (isValidInput(i2, i3, i4)) {
            this.mThrottleSwitch = Math.max(i2, throttleConfiguration.getThrottleSwitch());
            this.mMaxThrottleCredit = Math.min(i3, throttleConfiguration.getMaxThrottleCredit());
            this.mDefaultThrottleCreditHour = Math.min(i4, throttleConfiguration.getDefaultThrottleCreditHour());
        }
    }

    private boolean isValidInput(int i2, int i3, int i4) {
        if (i2 != 0 && i2 != 1) {
            Log.e(TAG, String.format("Invalid throttleSwitch: %d.", Integer.valueOf(i2)));
            return false;
        }
        if (i3 <= 0 || i4 <= 0) {
            Log.e(TAG, String.format("Credit should be positive numbers. Found maxThrottleCredit: %d, defaultThrottleCreditHour: %d.", Integer.valueOf(i3), Integer.valueOf(i4)));
            return false;
        }
        if (i4 <= i3) {
            return true;
        }
        Log.e(TAG, String.format("The maxThrottleCredit (%d) should not smaller than defaultThrottleCreditHour (%d).", Integer.valueOf(i3), Integer.valueOf(i4)));
        return false;
    }

    public int getDefaultThrottleCreditHour() {
        return this.mDefaultThrottleCreditHour;
    }

    public int getMaxThrottleCredit() {
        return this.mMaxThrottleCredit;
    }

    public int getThrottleSwitch() {
        return this.mThrottleSwitch;
    }
}
