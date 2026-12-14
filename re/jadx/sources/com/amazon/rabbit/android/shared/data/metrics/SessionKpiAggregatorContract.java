package com.amazon.rabbit.android.shared.data.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionKpiAggregatorContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/shared/data/metrics/SessionKpiAggregatorContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/shared/data/metrics/SessionKpiAggregatorEventType;", "sessionName", "", "<init>", "(Lcom/amazon/rabbit/android/shared/data/metrics/SessionKpiAggregatorEventType;Ljava/lang/String;)V", "getEventType", "()Lcom/amazon/rabbit/android/shared/data/metrics/SessionKpiAggregatorEventType;", "getSessionName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionKpiAggregatorContract {
    public static final int $stable = 0;
    private final SessionKpiAggregatorEventType eventType;
    private final String sessionName;

    public SessionKpiAggregatorContract(SessionKpiAggregatorEventType eventType, String sessionName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionName, "sessionName");
        this.eventType = eventType;
        this.sessionName = sessionName;
    }

    public static /* synthetic */ SessionKpiAggregatorContract copy$default(SessionKpiAggregatorContract sessionKpiAggregatorContract, SessionKpiAggregatorEventType sessionKpiAggregatorEventType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sessionKpiAggregatorEventType = sessionKpiAggregatorContract.eventType;
        }
        if ((i2 & 2) != 0) {
            str = sessionKpiAggregatorContract.sessionName;
        }
        return sessionKpiAggregatorContract.copy(sessionKpiAggregatorEventType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SessionKpiAggregatorEventType getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionName() {
        return this.sessionName;
    }

    public final SessionKpiAggregatorContract copy(SessionKpiAggregatorEventType eventType, String sessionName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionName, "sessionName");
        return new SessionKpiAggregatorContract(eventType, sessionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionKpiAggregatorContract)) {
            return false;
        }
        SessionKpiAggregatorContract sessionKpiAggregatorContract = (SessionKpiAggregatorContract) other;
        return this.eventType == sessionKpiAggregatorContract.eventType && Intrinsics.areEqual(this.sessionName, sessionKpiAggregatorContract.sessionName);
    }

    public final SessionKpiAggregatorEventType getEventType() {
        return this.eventType;
    }

    public final String getSessionName() {
        return this.sessionName;
    }

    public int hashCode() {
        return this.sessionName.hashCode() + (this.eventType.hashCode() * 31);
    }

    public String toString() {
        return "SessionKpiAggregatorContract(eventType=" + this.eventType + ", sessionName=" + this.sessionName + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
