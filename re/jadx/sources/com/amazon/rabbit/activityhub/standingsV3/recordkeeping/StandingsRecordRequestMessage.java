package com.amazon.rabbit.activityhub.standingsV3.recordkeeping;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingsRecordRequestMessage.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/recordkeeping/StandingsRecordRequestMessage;", "", "action", "Lcom/amazon/rabbit/activityhub/standingsV3/recordkeeping/RequestAction;", "requestId", "", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/recordkeeping/RequestAction;Ljava/lang/String;)V", "getAction", "()Lcom/amazon/rabbit/activityhub/standingsV3/recordkeeping/RequestAction;", "getRequestId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingsRecordRequestMessage {
    public static final int $stable = 0;
    private final RequestAction action;
    private final String requestId;

    public StandingsRecordRequestMessage(RequestAction action, String requestId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.action = action;
        this.requestId = requestId;
    }

    public static /* synthetic */ StandingsRecordRequestMessage copy$default(StandingsRecordRequestMessage standingsRecordRequestMessage, RequestAction requestAction, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            requestAction = standingsRecordRequestMessage.action;
        }
        if ((i2 & 2) != 0) {
            str = standingsRecordRequestMessage.requestId;
        }
        return standingsRecordRequestMessage.copy(requestAction, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RequestAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final StandingsRecordRequestMessage copy(RequestAction action, String requestId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new StandingsRecordRequestMessage(action, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingsRecordRequestMessage)) {
            return false;
        }
        StandingsRecordRequestMessage standingsRecordRequestMessage = (StandingsRecordRequestMessage) other;
        return this.action == standingsRecordRequestMessage.action && Intrinsics.areEqual(this.requestId, standingsRecordRequestMessage.requestId);
    }

    public final RequestAction getAction() {
        return this.action;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        return this.requestId.hashCode() + (this.action.hashCode() * 31);
    }

    public String toString() {
        return "StandingsRecordRequestMessage(action=" + this.action + ", requestId=" + this.requestId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
