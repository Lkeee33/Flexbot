package com.amazon.driversafety.safetyenforcement.event;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverityLevel;
import com.amazon.driversafety.telematics.event.EventContext;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyStoredEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/event/DriverSafetyStoredEvent;", "", "eventContext", "Lcom/amazon/driversafety/telematics/event/EventContext;", "severity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;", "isDeviceMounted", "", "<init>", "(Lcom/amazon/driversafety/telematics/event/EventContext;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;Z)V", "getEventContext", "()Lcom/amazon/driversafety/telematics/event/EventContext;", "getSeverity", "()Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverSafetyStoredEvent {
    private final EventContext eventContext;
    private final boolean isDeviceMounted;
    private final DriverSafetyEventSeverityLevel severity;

    public DriverSafetyStoredEvent(EventContext eventContext, DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel, boolean z2) {
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        this.eventContext = eventContext;
        this.severity = driverSafetyEventSeverityLevel;
        this.isDeviceMounted = z2;
    }

    public static /* synthetic */ DriverSafetyStoredEvent copy$default(DriverSafetyStoredEvent driverSafetyStoredEvent, EventContext eventContext, DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventContext = driverSafetyStoredEvent.eventContext;
        }
        if ((i2 & 2) != 0) {
            driverSafetyEventSeverityLevel = driverSafetyStoredEvent.severity;
        }
        if ((i2 & 4) != 0) {
            z2 = driverSafetyStoredEvent.isDeviceMounted;
        }
        return driverSafetyStoredEvent.copy(eventContext, driverSafetyEventSeverityLevel, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventContext getEventContext() {
        return this.eventContext;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverSafetyEventSeverityLevel getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDeviceMounted() {
        return this.isDeviceMounted;
    }

    public final DriverSafetyStoredEvent copy(EventContext eventContext, DriverSafetyEventSeverityLevel severity, boolean isDeviceMounted) {
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        return new DriverSafetyStoredEvent(eventContext, severity, isDeviceMounted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverSafetyStoredEvent)) {
            return false;
        }
        DriverSafetyStoredEvent driverSafetyStoredEvent = (DriverSafetyStoredEvent) other;
        return Intrinsics.areEqual(this.eventContext, driverSafetyStoredEvent.eventContext) && this.severity == driverSafetyStoredEvent.severity && this.isDeviceMounted == driverSafetyStoredEvent.isDeviceMounted;
    }

    public final EventContext getEventContext() {
        return this.eventContext;
    }

    public final DriverSafetyEventSeverityLevel getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        int iHashCode = this.eventContext.hashCode() * 31;
        DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel = this.severity;
        return Boolean.hashCode(this.isDeviceMounted) + ((iHashCode + (driverSafetyEventSeverityLevel == null ? 0 : driverSafetyEventSeverityLevel.hashCode())) * 31);
    }

    public final boolean isDeviceMounted() {
        return this.isDeviceMounted;
    }

    public String toString() {
        EventContext eventContext = this.eventContext;
        DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel = this.severity;
        boolean z2 = this.isDeviceMounted;
        StringBuilder sb = new StringBuilder("DriverSafetyStoredEvent(eventContext=");
        sb.append(eventContext);
        sb.append(", severity=");
        sb.append(driverSafetyEventSeverityLevel);
        sb.append(", isDeviceMounted=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
