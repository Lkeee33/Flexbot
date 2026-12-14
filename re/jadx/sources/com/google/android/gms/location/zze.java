package com.google.android.gms.location;

import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class zze implements Comparator<ActivityTransition> {
    @Override // java.util.Comparator
    public final int compare(ActivityTransition activityTransition, ActivityTransition activityTransition2) {
        ActivityTransition activityTransition3 = activityTransition;
        ActivityTransition activityTransition4 = activityTransition2;
        int i2 = activityTransition3.zzi;
        int i3 = activityTransition4.zzi;
        if (i2 != i3) {
            return i2 < i3 ? -1 : 1;
        }
        int i4 = activityTransition3.zzj;
        int i5 = activityTransition4.zzj;
        if (i4 == i5) {
            return 0;
        }
        return i4 < i5 ? -1 : 1;
    }
}
