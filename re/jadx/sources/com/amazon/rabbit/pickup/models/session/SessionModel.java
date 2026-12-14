package com.amazon.rabbit.pickup.models.session;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/pickup/models/session/SessionModel;", "", "sessionId", "", "earlyTerminationMinutes", "", "sessionState", "Lcom/amazon/rabbit/pickup/models/session/SessionStateModel;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/rabbit/pickup/models/session/SessionStateModel;)V", "getSessionId", "()Ljava/lang/String;", "getEarlyTerminationMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSessionState", "()Lcom/amazon/rabbit/pickup/models/session/SessionStateModel;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/rabbit/pickup/models/session/SessionStateModel;)Lcom/amazon/rabbit/pickup/models/session/SessionModel;", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionModel {
    private final Integer earlyTerminationMinutes;
    private final String sessionId;
    private final SessionStateModel sessionState;

    public SessionModel(String sessionId, Integer num, SessionStateModel sessionState) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        this.sessionId = sessionId;
        this.earlyTerminationMinutes = num;
        this.sessionState = sessionState;
    }

    public static /* synthetic */ SessionModel copy$default(SessionModel sessionModel, String str, Integer num, SessionStateModel sessionStateModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sessionModel.sessionId;
        }
        if ((i2 & 2) != 0) {
            num = sessionModel.earlyTerminationMinutes;
        }
        if ((i2 & 4) != 0) {
            sessionStateModel = sessionModel.sessionState;
        }
        return sessionModel.copy(str, num, sessionStateModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEarlyTerminationMinutes() {
        return this.earlyTerminationMinutes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SessionStateModel getSessionState() {
        return this.sessionState;
    }

    public final SessionModel copy(String sessionId, Integer earlyTerminationMinutes, SessionStateModel sessionState) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        return new SessionModel(sessionId, earlyTerminationMinutes, sessionState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionModel)) {
            return false;
        }
        SessionModel sessionModel = (SessionModel) other;
        return Intrinsics.areEqual(this.sessionId, sessionModel.sessionId) && Intrinsics.areEqual(this.earlyTerminationMinutes, sessionModel.earlyTerminationMinutes) && this.sessionState == sessionModel.sessionState;
    }

    public final Integer getEarlyTerminationMinutes() {
        return this.earlyTerminationMinutes;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final SessionStateModel getSessionState() {
        return this.sessionState;
    }

    public int hashCode() {
        int iHashCode = this.sessionId.hashCode() * 31;
        Integer num = this.earlyTerminationMinutes;
        return this.sessionState.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public String toString() {
        return "SessionModel(sessionId=" + this.sessionId + ", earlyTerminationMinutes=" + this.earlyTerminationMinutes + ", sessionState=" + this.sessionState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
