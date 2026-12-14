package com.bugsnag.android.performance;

import a.J$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnabledMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/performance/EnabledMetrics;", "", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EnabledMetrics {
    public boolean cpu;
    public boolean memory;
    public boolean rendering;

    public EnabledMetrics() {
        this(false, false, false);
    }

    public EnabledMetrics(boolean z2, boolean z3, boolean z4) {
        this.rendering = z2;
        this.cpu = z3;
        this.memory = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof EnabledMetrics)) {
            return false;
        }
        EnabledMetrics enabledMetrics = (EnabledMetrics) obj;
        return this.rendering == enabledMetrics.rendering && this.cpu == enabledMetrics.cpu && this.memory == enabledMetrics.memory;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.memory) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.rendering) * 31, 31, this.cpu);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnabledMetrics(rendering=");
        sb.append(this.rendering);
        sb.append(", cpu=");
        sb.append(this.cpu);
        sb.append(", memory=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.memory);
    }
}
