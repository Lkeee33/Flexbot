package com.google.android.gms.location;

import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class zzh implements Comparator<DetectedActivity> {
    @Override // java.util.Comparator
    public final int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
        DetectedActivity detectedActivity3 = detectedActivity;
        DetectedActivity detectedActivity4 = detectedActivity2;
        int iCompareTo = Integer.valueOf(detectedActivity4.zzs).compareTo(Integer.valueOf(detectedActivity3.zzs));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = detectedActivity3.zzi;
        int i3 = 4;
        if (i2 > 19 || i2 < 0) {
            i2 = 4;
        }
        Integer numValueOf = Integer.valueOf(i2);
        int i4 = detectedActivity4.zzi;
        if (i4 <= 19 && i4 >= 0) {
            i3 = i4;
        }
        return numValueOf.compareTo(Integer.valueOf(i3));
    }
}
