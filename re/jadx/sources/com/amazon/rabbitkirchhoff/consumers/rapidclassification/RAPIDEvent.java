package com.amazon.rabbitkirchhoff.consumers.rapidclassification;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RAPIDPrediction.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/RAPIDEvent;", "", "type", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/EventFeature;", "timestampMs", "", "<init>", "(Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/EventFeature;J)V", "getType", "()Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/EventFeature;", "getTimestampMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RAPIDEvent {
    private final long timestampMs;
    private final EventFeature type;

    public RAPIDEvent(EventFeature type, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.timestampMs = j2;
    }

    public static /* synthetic */ RAPIDEvent copy$default(RAPIDEvent rAPIDEvent, EventFeature eventFeature, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventFeature = rAPIDEvent.type;
        }
        if ((i2 & 2) != 0) {
            j2 = rAPIDEvent.timestampMs;
        }
        return rAPIDEvent.copy(eventFeature, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventFeature getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final RAPIDEvent copy(EventFeature type, long timestampMs) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new RAPIDEvent(type, timestampMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RAPIDEvent)) {
            return false;
        }
        RAPIDEvent rAPIDEvent = (RAPIDEvent) other;
        return this.type == rAPIDEvent.type && this.timestampMs == rAPIDEvent.timestampMs;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final EventFeature getType() {
        return this.type;
    }

    public int hashCode() {
        return Long.hashCode(this.timestampMs) + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "RAPIDEvent(type=" + this.type + ", timestampMs=" + this.timestampMs + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
