package com.amazon.rabbit.android.business.navigation;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEventManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/business/navigation/NavigationEvent;", "", "source", "Lcom/amazon/rabbit/android/business/navigation/Source;", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/business/navigation/EventType;", "stopId", "", "reason", "Lcom/amazon/rabbit/android/business/navigation/Reason;", "<init>", "(Lcom/amazon/rabbit/android/business/navigation/Source;Lcom/amazon/rabbit/android/business/navigation/EventType;Ljava/lang/String;Lcom/amazon/rabbit/android/business/navigation/Reason;)V", "(Lcom/amazon/rabbit/android/business/navigation/Source;Lcom/amazon/rabbit/android/business/navigation/EventType;Ljava/lang/String;)V", "getSource", "()Lcom/amazon/rabbit/android/business/navigation/Source;", "getEventType", "()Lcom/amazon/rabbit/android/business/navigation/EventType;", "getStopId", "()Ljava/lang/String;", "getReason", "()Lcom/amazon/rabbit/android/business/navigation/Reason;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationEvent {
    public static final int $stable = 0;
    private final EventType eventType;
    private final Reason reason;
    private final Source source;
    private final String stopId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEvent(Source source, EventType eventType, String stopId) {
        this(source, eventType, stopId, Reason.DEFAULT);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
    }

    public NavigationEvent(Source source, EventType eventType, String stopId, Reason reason) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.source = source;
        this.eventType = eventType;
        this.stopId = stopId;
        this.reason = reason;
    }

    public static /* synthetic */ NavigationEvent copy$default(NavigationEvent navigationEvent, Source source, EventType eventType, String str, Reason reason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            source = navigationEvent.source;
        }
        if ((i2 & 2) != 0) {
            eventType = navigationEvent.eventType;
        }
        if ((i2 & 4) != 0) {
            str = navigationEvent.stopId;
        }
        if ((i2 & 8) != 0) {
            reason = navigationEvent.reason;
        }
        return navigationEvent.copy(source, eventType, str, reason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    public final NavigationEvent copy(Source source, EventType eventType, String stopId, Reason reason) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new NavigationEvent(source, eventType, stopId, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationEvent)) {
            return false;
        }
        NavigationEvent navigationEvent = (NavigationEvent) other;
        return this.source == navigationEvent.source && this.eventType == navigationEvent.eventType && Intrinsics.areEqual(this.stopId, navigationEvent.stopId) && this.reason == navigationEvent.reason;
    }

    public final EventType getEventType() {
        return this.eventType;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final Source getSource() {
        return this.source;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.reason.hashCode() + c$$ExternalSyntheticOutline0.m((this.eventType.hashCode() + (this.source.hashCode() * 31)) * 31, 31, this.stopId);
    }

    public String toString() {
        return "NavigationEvent(source=" + this.source + ", eventType=" + this.eventType + ", stopId=" + this.stopId + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
