package com.amazon.rabbit.android.eventbus.event;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/GenericEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/eventbus/event/GenericEvent$EventType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/eventbus/event/GenericEvent$EventType;)V", "getEventName", "()Ljava/lang/String;", "getEventType", "()Lcom/amazon/rabbit/android/eventbus/event/GenericEvent$EventType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "EventType", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GenericEvent {
    public static final int $stable = 0;
    private final String eventName;
    private final EventType eventType;

    /* JADX INFO: compiled from: GenericEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/GenericEvent$EventType;", "", "<init>", "(Ljava/lang/String;I)V", "START", "END", "ERROR", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum EventType {
        START,
        END,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }
    }

    public GenericEvent(String eventName, EventType eventType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eventName = eventName;
        this.eventType = eventType;
    }

    public static /* synthetic */ GenericEvent copy$default(GenericEvent genericEvent, String str, EventType eventType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = genericEvent.eventName;
        }
        if ((i2 & 2) != 0) {
            eventType = genericEvent.eventType;
        }
        return genericEvent.copy(str, eventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    public final GenericEvent copy(String eventName, EventType eventType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new GenericEvent(eventName, eventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericEvent)) {
            return false;
        }
        GenericEvent genericEvent = (GenericEvent) other;
        return Intrinsics.areEqual(this.eventName, genericEvent.eventName) && this.eventType == genericEvent.eventType;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final EventType getEventType() {
        return this.eventType;
    }

    public int hashCode() {
        return this.eventType.hashCode() + (this.eventName.hashCode() * 31);
    }

    public String toString() {
        return "GenericEvent(eventName=" + this.eventName + ", eventType=" + this.eventType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
