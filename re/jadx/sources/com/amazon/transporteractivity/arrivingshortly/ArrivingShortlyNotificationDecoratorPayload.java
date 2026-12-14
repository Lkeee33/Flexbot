package com.amazon.transporteractivity.arrivingshortly;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrivingShortlyNotificationDecoratorPayload.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/transporteractivity/arrivingshortly/ArrivingShortlyNotificationDecoratorPayload;", "", "eventTarget", "", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID, "sessionId", ExtendedNewsfeedRow.PRIORITY, "Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationPriority;", "eventMetadata", "Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationPriority;Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationMetadata;)V", "getEventTarget", "()Ljava/lang/String;", "getTargetId", "getSessionId", "getPriority", "()Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationPriority;", "getEventMetadata", "()Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationMetadata;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidMapsIntegration_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArrivingShortlyNotificationDecoratorPayload {
    private final NavigationNotificationMetadata eventMetadata;
    private final String eventTarget;
    private final NavigationNotificationPriority priority;
    private final String sessionId;
    private final String targetId;

    public ArrivingShortlyNotificationDecoratorPayload(String eventTarget, String targetId, String sessionId, NavigationNotificationPriority priority, NavigationNotificationMetadata eventMetadata) {
        Intrinsics.checkNotNullParameter(eventTarget, "eventTarget");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        this.eventTarget = eventTarget;
        this.targetId = targetId;
        this.sessionId = sessionId;
        this.priority = priority;
        this.eventMetadata = eventMetadata;
    }

    public static /* synthetic */ ArrivingShortlyNotificationDecoratorPayload copy$default(ArrivingShortlyNotificationDecoratorPayload arrivingShortlyNotificationDecoratorPayload, String str, String str2, String str3, NavigationNotificationPriority navigationNotificationPriority, NavigationNotificationMetadata navigationNotificationMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = arrivingShortlyNotificationDecoratorPayload.eventTarget;
        }
        if ((i2 & 2) != 0) {
            str2 = arrivingShortlyNotificationDecoratorPayload.targetId;
        }
        if ((i2 & 4) != 0) {
            str3 = arrivingShortlyNotificationDecoratorPayload.sessionId;
        }
        if ((i2 & 8) != 0) {
            navigationNotificationPriority = arrivingShortlyNotificationDecoratorPayload.priority;
        }
        if ((i2 & 16) != 0) {
            navigationNotificationMetadata = arrivingShortlyNotificationDecoratorPayload.eventMetadata;
        }
        NavigationNotificationMetadata navigationNotificationMetadata2 = navigationNotificationMetadata;
        String str4 = str3;
        return arrivingShortlyNotificationDecoratorPayload.copy(str, str2, str4, navigationNotificationPriority, navigationNotificationMetadata2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventTarget() {
        return this.eventTarget;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetId() {
        return this.targetId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavigationNotificationPriority getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NavigationNotificationMetadata getEventMetadata() {
        return this.eventMetadata;
    }

    public final ArrivingShortlyNotificationDecoratorPayload copy(String eventTarget, String targetId, String sessionId, NavigationNotificationPriority priority, NavigationNotificationMetadata eventMetadata) {
        Intrinsics.checkNotNullParameter(eventTarget, "eventTarget");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        return new ArrivingShortlyNotificationDecoratorPayload(eventTarget, targetId, sessionId, priority, eventMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivingShortlyNotificationDecoratorPayload)) {
            return false;
        }
        ArrivingShortlyNotificationDecoratorPayload arrivingShortlyNotificationDecoratorPayload = (ArrivingShortlyNotificationDecoratorPayload) other;
        return Intrinsics.areEqual(this.eventTarget, arrivingShortlyNotificationDecoratorPayload.eventTarget) && Intrinsics.areEqual(this.targetId, arrivingShortlyNotificationDecoratorPayload.targetId) && Intrinsics.areEqual(this.sessionId, arrivingShortlyNotificationDecoratorPayload.sessionId) && this.priority == arrivingShortlyNotificationDecoratorPayload.priority && Intrinsics.areEqual(this.eventMetadata, arrivingShortlyNotificationDecoratorPayload.eventMetadata);
    }

    public final NavigationNotificationMetadata getEventMetadata() {
        return this.eventMetadata;
    }

    public final String getEventTarget() {
        return this.eventTarget;
    }

    public final NavigationNotificationPriority getPriority() {
        return this.priority;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public int hashCode() {
        return this.eventMetadata.hashCode() + ((this.priority.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.eventTarget.hashCode() * 31, 31, this.targetId), 31, this.sessionId)) * 31);
    }

    public String toString() {
        String str = this.eventTarget;
        String str2 = this.targetId;
        String str3 = this.sessionId;
        NavigationNotificationPriority navigationNotificationPriority = this.priority;
        NavigationNotificationMetadata navigationNotificationMetadata = this.eventMetadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ArrivingShortlyNotificationDecoratorPayload(eventTarget=", str, ", targetId=", str2, ", sessionId=");
        sbM.append(str3);
        sbM.append(", priority=");
        sbM.append(navigationNotificationPriority);
        sbM.append(", eventMetadata=");
        sbM.append(navigationNotificationMetadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
