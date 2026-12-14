package com.amazon.rabbit.unifiedautoassign.assignworkflowconfig;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAWFConfigForReservationTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/assignworkflowconfig/FetchAWFConfigForReservationTaskHandlerContract;", "", "sessionId", "", "providerReservationId", "expectedWorkflowType", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;)V", "getSessionId", "()Ljava/lang/String;", "getProviderReservationId", "getExpectedWorkflowType", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAWFConfigForReservationTaskHandlerContract {
    public static final int $stable = 0;
    private final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType expectedWorkflowType;
    private final String providerReservationId;
    private final String sessionId;

    public FetchAWFConfigForReservationTaskHandlerContract(String sessionId, String providerReservationId, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(providerReservationId, "providerReservationId");
        this.sessionId = sessionId;
        this.providerReservationId = providerReservationId;
        this.expectedWorkflowType = assignWorkflowServiceWorkflowType;
    }

    public /* synthetic */ FetchAWFConfigForReservationTaskHandlerContract(String str, String str2, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : assignWorkflowServiceWorkflowType);
    }

    public static /* synthetic */ FetchAWFConfigForReservationTaskHandlerContract copy$default(FetchAWFConfigForReservationTaskHandlerContract fetchAWFConfigForReservationTaskHandlerContract, String str, String str2, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchAWFConfigForReservationTaskHandlerContract.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = fetchAWFConfigForReservationTaskHandlerContract.providerReservationId;
        }
        if ((i2 & 4) != 0) {
            assignWorkflowServiceWorkflowType = fetchAWFConfigForReservationTaskHandlerContract.expectedWorkflowType;
        }
        return fetchAWFConfigForReservationTaskHandlerContract.copy(str, str2, assignWorkflowServiceWorkflowType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderReservationId() {
        return this.providerReservationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType getExpectedWorkflowType() {
        return this.expectedWorkflowType;
    }

    public final FetchAWFConfigForReservationTaskHandlerContract copy(String sessionId, String providerReservationId, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType expectedWorkflowType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(providerReservationId, "providerReservationId");
        return new FetchAWFConfigForReservationTaskHandlerContract(sessionId, providerReservationId, expectedWorkflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchAWFConfigForReservationTaskHandlerContract)) {
            return false;
        }
        FetchAWFConfigForReservationTaskHandlerContract fetchAWFConfigForReservationTaskHandlerContract = (FetchAWFConfigForReservationTaskHandlerContract) other;
        return Intrinsics.areEqual(this.sessionId, fetchAWFConfigForReservationTaskHandlerContract.sessionId) && Intrinsics.areEqual(this.providerReservationId, fetchAWFConfigForReservationTaskHandlerContract.providerReservationId) && this.expectedWorkflowType == fetchAWFConfigForReservationTaskHandlerContract.expectedWorkflowType;
    }

    public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType getExpectedWorkflowType() {
        return this.expectedWorkflowType;
    }

    public final String getProviderReservationId() {
        return this.providerReservationId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.providerReservationId);
        AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.expectedWorkflowType;
        return iM + (assignWorkflowServiceWorkflowType == null ? 0 : assignWorkflowServiceWorkflowType.hashCode());
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.providerReservationId;
        AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.expectedWorkflowType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FetchAWFConfigForReservationTaskHandlerContract(sessionId=", str, ", providerReservationId=", str2, ", expectedWorkflowType=");
        sbM.append(assignWorkflowServiceWorkflowType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
