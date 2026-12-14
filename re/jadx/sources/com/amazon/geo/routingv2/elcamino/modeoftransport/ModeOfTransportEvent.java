package com.amazon.geo.routingv2.elcamino.modeoftransport;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeOfTransportEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportEvent;", "", "state", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "confidence", "", "<init>", "(Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;F)V", "getState", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "getConfidence", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModeOfTransportEvent {
    private final float confidence;
    private final ModeOfTransportState state;

    public ModeOfTransportEvent(ModeOfTransportState state, float f2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.confidence = f2;
    }

    public static /* synthetic */ ModeOfTransportEvent copy$default(ModeOfTransportEvent modeOfTransportEvent, ModeOfTransportState modeOfTransportState, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            modeOfTransportState = modeOfTransportEvent.state;
        }
        if ((i2 & 2) != 0) {
            f2 = modeOfTransportEvent.confidence;
        }
        return modeOfTransportEvent.copy(modeOfTransportState, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModeOfTransportState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getConfidence() {
        return this.confidence;
    }

    public final ModeOfTransportEvent copy(ModeOfTransportState state, float confidence) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new ModeOfTransportEvent(state, confidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModeOfTransportEvent)) {
            return false;
        }
        ModeOfTransportEvent modeOfTransportEvent = (ModeOfTransportEvent) other;
        return Intrinsics.areEqual(this.state, modeOfTransportEvent.state) && Float.compare(this.confidence, modeOfTransportEvent.confidence) == 0;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final ModeOfTransportState getState() {
        return this.state;
    }

    public int hashCode() {
        return Float.hashCode(this.confidence) + (this.state.hashCode() * 31);
    }

    public String toString() {
        return "ModeOfTransportEvent(state=" + this.state + ", confidence=" + this.confidence + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
