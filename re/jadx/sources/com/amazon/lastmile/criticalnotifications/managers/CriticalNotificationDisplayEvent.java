package com.amazon.lastmile.criticalnotifications.managers;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CriticalNotificationDisplayEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Event
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/amazon/lastmile/criticalnotifications/managers/CriticalNotificationDisplayEvent;", "", "notificationId", "", "displayEventType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNotificationId$annotations", "()V", "getNotificationId", "()Ljava/lang/String;", "getDisplayEventType$annotations", "getDisplayEventType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$critical_notifications_shared_public_release", "$serializer", "Companion", "critical-notifications-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CriticalNotificationDisplayEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayEventType;
    private final String notificationId;

    /* JADX INFO: compiled from: CriticalNotificationDisplayEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/criticalnotifications/managers/CriticalNotificationDisplayEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/criticalnotifications/managers/CriticalNotificationDisplayEvent;", "critical-notifications-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CriticalNotificationDisplayEvent> serializer() {
            return CriticalNotificationDisplayEvent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CriticalNotificationDisplayEvent(int i2, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, CriticalNotificationDisplayEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.notificationId = str;
        this.displayEventType = str2;
    }

    public CriticalNotificationDisplayEvent(String notificationId, String displayEventType) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(displayEventType, "displayEventType");
        this.notificationId = notificationId;
        this.displayEventType = displayEventType;
    }

    public static /* synthetic */ CriticalNotificationDisplayEvent copy$default(CriticalNotificationDisplayEvent criticalNotificationDisplayEvent, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = criticalNotificationDisplayEvent.notificationId;
        }
        if ((i2 & 2) != 0) {
            str2 = criticalNotificationDisplayEvent.displayEventType;
        }
        return criticalNotificationDisplayEvent.copy(str, str2);
    }

    public static /* synthetic */ void getDisplayEventType$annotations() {
    }

    public static /* synthetic */ void getNotificationId$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$critical_notifications_shared_public_release(CriticalNotificationDisplayEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.notificationId);
        output.encodeStringElement(serialDesc, 1, self.displayEventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNotificationId() {
        return this.notificationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayEventType() {
        return this.displayEventType;
    }

    public final CriticalNotificationDisplayEvent copy(String notificationId, String displayEventType) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(displayEventType, "displayEventType");
        return new CriticalNotificationDisplayEvent(notificationId, displayEventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriticalNotificationDisplayEvent)) {
            return false;
        }
        CriticalNotificationDisplayEvent criticalNotificationDisplayEvent = (CriticalNotificationDisplayEvent) other;
        return Intrinsics.areEqual(this.notificationId, criticalNotificationDisplayEvent.notificationId) && Intrinsics.areEqual(this.displayEventType, criticalNotificationDisplayEvent.displayEventType);
    }

    public final String getDisplayEventType() {
        return this.displayEventType;
    }

    public final String getNotificationId() {
        return this.notificationId;
    }

    public int hashCode() {
        return this.displayEventType.hashCode() + (this.notificationId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("CriticalNotificationDisplayEvent(notificationId=", this.notificationId, ", displayEventType=", this.displayEventType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
