package com.amazon.driversafety.enforcement.logging;

import com.amazon.driversafety.enforcement.models.EnforcementSeverity;
import com.amazon.driversafety.telematics.event.EventContext;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/driversafety/enforcement/logging/OSSSpeedingEvent;", "", "event", "Lcom/amazon/driversafety/telematics/event/EventContext;", "severity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", "<init>", "(Lcom/amazon/driversafety/telematics/event/EventContext;Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;)V", "getEvent", "()Lcom/amazon/driversafety/telematics/event/EventContext;", "setEvent", "(Lcom/amazon/driversafety/telematics/event/EventContext;)V", "getSeverity", "()Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OSSSpeedingEvent {
    private EventContext event;
    private final EnforcementSeverity severity;

    public OSSSpeedingEvent(EventContext event, EnforcementSeverity severity) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.event = event;
        this.severity = severity;
    }

    public static /* synthetic */ OSSSpeedingEvent copy$default(OSSSpeedingEvent oSSSpeedingEvent, EventContext eventContext, EnforcementSeverity enforcementSeverity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventContext = oSSSpeedingEvent.event;
        }
        if ((i2 & 2) != 0) {
            enforcementSeverity = oSSSpeedingEvent.severity;
        }
        return oSSSpeedingEvent.copy(eventContext, enforcementSeverity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventContext getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnforcementSeverity getSeverity() {
        return this.severity;
    }

    public final OSSSpeedingEvent copy(EventContext event, EnforcementSeverity severity) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new OSSSpeedingEvent(event, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OSSSpeedingEvent)) {
            return false;
        }
        OSSSpeedingEvent oSSSpeedingEvent = (OSSSpeedingEvent) other;
        return Intrinsics.areEqual(this.event, oSSSpeedingEvent.event) && Intrinsics.areEqual(this.severity, oSSSpeedingEvent.severity);
    }

    public final EventContext getEvent() {
        return this.event;
    }

    public final EnforcementSeverity getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        return this.severity.hashCode() + (this.event.hashCode() * 31);
    }

    public final void setEvent(EventContext eventContext) {
        Intrinsics.checkNotNullParameter(eventContext, "<set-?>");
        this.event = eventContext;
    }

    public String toString() {
        return "OSSSpeedingEvent(event=" + this.event + ", severity=" + this.severity + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
