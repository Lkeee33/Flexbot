package com.amazon.lastmile.rabbit.routeassignment.models;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterSession.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "sessionId", "", "reservationId", "routeAssignmentStatus", "Lcom/amazon/lastmile/rabbit/routeassignment/models/SessionRouteAssignmentStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/rabbit/routeassignment/models/SessionRouteAssignmentStatus;)V", "getSessionId", "()Ljava/lang/String;", "getReservationId", "getRouteAssignmentStatus", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/SessionRouteAssignmentStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TransporterSessionDetails implements BaseProviderModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String reservationId;
    private final SessionRouteAssignmentStatus routeAssignmentStatus;
    private final String sessionId;

    /* JADX INFO: compiled from: TransporterSession.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails$Companion;", "", "<init>", "()V", "unknown", "Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails;", "offDuty", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransporterSessionDetails offDuty() {
            return new TransporterSessionDetails("", "", SessionRouteAssignmentStatus.OffDuty);
        }

        public final TransporterSessionDetails unknown() {
            return new TransporterSessionDetails("", "", SessionRouteAssignmentStatus.Unknown);
        }
    }

    public TransporterSessionDetails(String sessionId, String reservationId, SessionRouteAssignmentStatus routeAssignmentStatus) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(routeAssignmentStatus, "routeAssignmentStatus");
        this.sessionId = sessionId;
        this.reservationId = reservationId;
        this.routeAssignmentStatus = routeAssignmentStatus;
    }

    public static /* synthetic */ TransporterSessionDetails copy$default(TransporterSessionDetails transporterSessionDetails, String str, String str2, SessionRouteAssignmentStatus sessionRouteAssignmentStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transporterSessionDetails.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = transporterSessionDetails.reservationId;
        }
        if ((i2 & 4) != 0) {
            sessionRouteAssignmentStatus = transporterSessionDetails.routeAssignmentStatus;
        }
        return transporterSessionDetails.copy(str, str2, sessionRouteAssignmentStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SessionRouteAssignmentStatus getRouteAssignmentStatus() {
        return this.routeAssignmentStatus;
    }

    public final TransporterSessionDetails copy(String sessionId, String reservationId, SessionRouteAssignmentStatus routeAssignmentStatus) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(routeAssignmentStatus, "routeAssignmentStatus");
        return new TransporterSessionDetails(sessionId, reservationId, routeAssignmentStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransporterSessionDetails)) {
            return false;
        }
        TransporterSessionDetails transporterSessionDetails = (TransporterSessionDetails) other;
        return Intrinsics.areEqual(this.sessionId, transporterSessionDetails.sessionId) && Intrinsics.areEqual(this.reservationId, transporterSessionDetails.reservationId) && this.routeAssignmentStatus == transporterSessionDetails.routeAssignmentStatus;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final SessionRouteAssignmentStatus getRouteAssignmentStatus() {
        return this.routeAssignmentStatus;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.routeAssignmentStatus.hashCode() + c$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.reservationId);
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.reservationId;
        SessionRouteAssignmentStatus sessionRouteAssignmentStatus = this.routeAssignmentStatus;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TransporterSessionDetails(sessionId=", str, ", reservationId=", str2, ", routeAssignmentStatus=");
        sbM.append(sessionRouteAssignmentStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
