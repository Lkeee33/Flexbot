package com.amazon.flex.scheduling.offers.common.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.omwbuseyservice.ScheduledAssignment;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcceptReplacementOfferResult.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/AcceptReplacementOfferResult;", "", "assignment", "Lcom/amazon/omwbuseyservice/ScheduledAssignment;", "reservationId", "", "sessionId", "<init>", "(Lcom/amazon/omwbuseyservice/ScheduledAssignment;Ljava/lang/String;Ljava/lang/String;)V", "getAssignment", "()Lcom/amazon/omwbuseyservice/ScheduledAssignment;", "getReservationId", "()Ljava/lang/String;", "getSessionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AcceptReplacementOfferResult {
    public static final int $stable = 8;
    private final ScheduledAssignment assignment;
    private final String reservationId;
    private final String sessionId;

    public AcceptReplacementOfferResult(ScheduledAssignment assignment, String reservationId, String str) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        this.assignment = assignment;
        this.reservationId = reservationId;
        this.sessionId = str;
    }

    public static /* synthetic */ AcceptReplacementOfferResult copy$default(AcceptReplacementOfferResult acceptReplacementOfferResult, ScheduledAssignment scheduledAssignment, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scheduledAssignment = acceptReplacementOfferResult.assignment;
        }
        if ((i2 & 2) != 0) {
            str = acceptReplacementOfferResult.reservationId;
        }
        if ((i2 & 4) != 0) {
            str2 = acceptReplacementOfferResult.sessionId;
        }
        return acceptReplacementOfferResult.copy(scheduledAssignment, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScheduledAssignment getAssignment() {
        return this.assignment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final AcceptReplacementOfferResult copy(ScheduledAssignment assignment, String reservationId, String sessionId) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        return new AcceptReplacementOfferResult(assignment, reservationId, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptReplacementOfferResult)) {
            return false;
        }
        AcceptReplacementOfferResult acceptReplacementOfferResult = (AcceptReplacementOfferResult) other;
        return Intrinsics.areEqual(this.assignment, acceptReplacementOfferResult.assignment) && Intrinsics.areEqual(this.reservationId, acceptReplacementOfferResult.reservationId) && Intrinsics.areEqual(this.sessionId, acceptReplacementOfferResult.sessionId);
    }

    public final ScheduledAssignment getAssignment() {
        return this.assignment;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.assignment.hashCode() * 31, 31, this.reservationId);
        String str = this.sessionId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        ScheduledAssignment scheduledAssignment = this.assignment;
        String str = this.reservationId;
        String str2 = this.sessionId;
        StringBuilder sb = new StringBuilder("AcceptReplacementOfferResult(assignment=");
        sb.append(scheduledAssignment);
        sb.append(", reservationId=");
        sb.append(str);
        sb.append(", sessionId=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
