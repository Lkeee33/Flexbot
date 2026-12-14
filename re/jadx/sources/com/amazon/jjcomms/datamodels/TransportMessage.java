package com.amazon.jjcomms.datamodels;

import com.amazon.jackjack.datamodels.events;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.time.Clock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/jjcomms/datamodels/TransportMessage;", "", "baseEvent", "Lcom/amazon/jackjack/datamodels/events$BaseEvent;", "targetDevice", "Lcom/amazon/jjcomms/datamodels/DeviceType;", ExtendedNewsfeedRow.PRIORITY, "Lcom/amazon/jjcomms/datamodels/Priority;", "expirationTime", "", "<init>", "(Lcom/amazon/jackjack/datamodels/events$BaseEvent;Lcom/amazon/jjcomms/datamodels/DeviceType;Lcom/amazon/jjcomms/datamodels/Priority;J)V", "getBaseEvent", "()Lcom/amazon/jackjack/datamodels/events$BaseEvent;", "getTargetDevice", "()Lcom/amazon/jjcomms/datamodels/DeviceType;", "getPriority", "()Lcom/amazon/jjcomms/datamodels/Priority;", "getExpirationTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransportMessage {
    private final events.BaseEvent baseEvent;
    private final long expirationTime;
    private final Priority priority;
    private final DeviceType targetDevice;

    public TransportMessage(events.BaseEvent baseEvent, DeviceType targetDevice, Priority priority, long j2) {
        Intrinsics.checkNotNullParameter(baseEvent, "baseEvent");
        Intrinsics.checkNotNullParameter(targetDevice, "targetDevice");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.baseEvent = baseEvent;
        this.targetDevice = targetDevice;
        this.priority = priority;
        this.expirationTime = j2;
    }

    public /* synthetic */ TransportMessage(events.BaseEvent baseEvent, DeviceType deviceType, Priority priority, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseEvent, deviceType, (i2 & 4) != 0 ? Priority.NORMAL : priority, (i2 & 8) != 0 ? Clock.systemDefaultZone().millis() + ((long) 60000) : j2);
    }

    public static /* synthetic */ TransportMessage copy$default(TransportMessage transportMessage, events.BaseEvent baseEvent, DeviceType deviceType, Priority priority, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            baseEvent = transportMessage.baseEvent;
        }
        if ((i2 & 2) != 0) {
            deviceType = transportMessage.targetDevice;
        }
        if ((i2 & 4) != 0) {
            priority = transportMessage.priority;
        }
        if ((i2 & 8) != 0) {
            j2 = transportMessage.expirationTime;
        }
        Priority priority2 = priority;
        return transportMessage.copy(baseEvent, deviceType, priority2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final events.BaseEvent getBaseEvent() {
        return this.baseEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceType getTargetDevice() {
        return this.targetDevice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Priority getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpirationTime() {
        return this.expirationTime;
    }

    public final TransportMessage copy(events.BaseEvent baseEvent, DeviceType targetDevice, Priority priority, long expirationTime) {
        Intrinsics.checkNotNullParameter(baseEvent, "baseEvent");
        Intrinsics.checkNotNullParameter(targetDevice, "targetDevice");
        Intrinsics.checkNotNullParameter(priority, "priority");
        return new TransportMessage(baseEvent, targetDevice, priority, expirationTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransportMessage)) {
            return false;
        }
        TransportMessage transportMessage = (TransportMessage) other;
        return Intrinsics.areEqual(this.baseEvent, transportMessage.baseEvent) && Intrinsics.areEqual(this.targetDevice, transportMessage.targetDevice) && this.priority == transportMessage.priority && this.expirationTime == transportMessage.expirationTime;
    }

    public final events.BaseEvent getBaseEvent() {
        return this.baseEvent;
    }

    public final long getExpirationTime() {
        return this.expirationTime;
    }

    public final Priority getPriority() {
        return this.priority;
    }

    public final DeviceType getTargetDevice() {
        return this.targetDevice;
    }

    public int hashCode() {
        return Long.hashCode(this.expirationTime) + ((this.priority.hashCode() + ((this.targetDevice.hashCode() + (this.baseEvent.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "TransportMessage(baseEvent=" + this.baseEvent + ", targetDevice=" + this.targetDevice + ", priority=" + this.priority + ", expirationTime=" + this.expirationTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
