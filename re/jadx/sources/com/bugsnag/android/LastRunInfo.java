package com.bugsnag.android;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: LastRunInfo.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class LastRunInfo {
    public final int consecutiveLaunchCrashes;
    public final boolean crashed;
    public final boolean crashedDuringLaunch;

    public LastRunInfo(int i2, boolean z2, boolean z3) {
        this.consecutiveLaunchCrashes = i2;
        this.crashed = z2;
        this.crashedDuringLaunch = z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LastRunInfo(consecutiveLaunchCrashes=");
        sb.append(this.consecutiveLaunchCrashes);
        sb.append(", crashed=");
        sb.append(this.crashed);
        sb.append(", crashedDuringLaunch=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.crashedDuringLaunch);
    }
}
