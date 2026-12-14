package com.amazon.rabbit.lux.publishers.minerva.datasource;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxMetricStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/datasource/MetricInput;", "EVENT", "", "event", "throttled", "", "<init>", "(Ljava/lang/Object;Z)V", "getEvent", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getThrottled", "()Z", "component1", "component2", "copy", "(Ljava/lang/Object;Z)Lcom/amazon/rabbit/lux/publishers/minerva/datasource/MetricInput;", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricInput<EVENT> {
    public static final int $stable = 0;
    private final EVENT event;
    private final boolean throttled;

    public MetricInput(EVENT event, boolean z2) {
        this.event = event;
        this.throttled = z2;
    }

    public /* synthetic */ MetricInput(Object obj, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricInput copy$default(MetricInput metricInput, Object obj, boolean z2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = metricInput.event;
        }
        if ((i2 & 2) != 0) {
            z2 = metricInput.throttled;
        }
        return metricInput.copy(obj, z2);
    }

    public final EVENT component1() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getThrottled() {
        return this.throttled;
    }

    public final MetricInput<EVENT> copy(EVENT event, boolean throttled) {
        return new MetricInput<>(event, throttled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricInput)) {
            return false;
        }
        MetricInput metricInput = (MetricInput) other;
        return Intrinsics.areEqual(this.event, metricInput.event) && this.throttled == metricInput.throttled;
    }

    public final EVENT getEvent() {
        return this.event;
    }

    public final boolean getThrottled() {
        return this.throttled;
    }

    public int hashCode() {
        EVENT event = this.event;
        return Boolean.hashCode(this.throttled) + ((event == null ? 0 : event.hashCode()) * 31);
    }

    public String toString() {
        return "MetricInput(event=" + this.event + ", throttled=" + this.throttled + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
