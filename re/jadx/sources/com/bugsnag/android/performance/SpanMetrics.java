package com.bugsnag.android.performance;

import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/performance/SpanMetrics;", "", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpanMetrics {
    public final Boolean cpu;
    public final Boolean memory;
    public final Boolean rendering;

    public SpanMetrics() {
        this(7, null);
    }

    public /* synthetic */ SpanMetrics(int i2, Boolean bool) {
        this((i2 & 1) != 0 ? null : bool, null, null);
    }

    public SpanMetrics(Boolean bool, Boolean bool2, Boolean bool3) {
        this.rendering = bool;
        this.cpu = bool2;
        this.memory = bool3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SpanMetrics)) {
            return false;
        }
        SpanMetrics spanMetrics = (SpanMetrics) obj;
        return Intrinsics.areEqual(this.rendering, spanMetrics.rendering) && Intrinsics.areEqual(this.cpu, spanMetrics.cpu) && Intrinsics.areEqual(this.memory, spanMetrics.memory);
    }

    public final int hashCode() {
        Boolean bool = this.rendering;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Boolean bool2 = this.cpu;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.memory;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanMetrics(rendering=");
        sb.append(this.rendering);
        sb.append(", cpu=");
        sb.append(this.cpu);
        sb.append(", memory=");
        return SuggestionsAdapter$$ExternalSyntheticOutline0.m(sb, this.memory, ')');
    }
}
