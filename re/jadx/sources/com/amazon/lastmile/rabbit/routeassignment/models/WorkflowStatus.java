package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: WorkflowStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowStatus;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "routeOfferAcknowledged", "", "shouldProceedToPickup", "<init>", "(ZZ)V", "getRouteOfferAcknowledged", "()Z", "getShouldProceedToPickup", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Companion", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkflowStatus implements BaseProviderModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean routeOfferAcknowledged;
    private final boolean shouldProceedToPickup;

    /* JADX INFO: compiled from: WorkflowStatus.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowStatus$Companion;", "", "<init>", "()V", "initial", "Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowStatus;", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WorkflowStatus initial() {
            boolean z2 = false;
            return new WorkflowStatus(z2, z2, 3, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WorkflowStatus() {
        boolean z2 = false;
        this(z2, z2, 3, null);
    }

    public WorkflowStatus(boolean z2, boolean z3) {
        this.routeOfferAcknowledged = z2;
        this.shouldProceedToPickup = z3;
    }

    public /* synthetic */ WorkflowStatus(boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3);
    }

    public static /* synthetic */ WorkflowStatus copy$default(WorkflowStatus workflowStatus, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = workflowStatus.routeOfferAcknowledged;
        }
        if ((i2 & 2) != 0) {
            z3 = workflowStatus.shouldProceedToPickup;
        }
        return workflowStatus.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRouteOfferAcknowledged() {
        return this.routeOfferAcknowledged;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldProceedToPickup() {
        return this.shouldProceedToPickup;
    }

    public final WorkflowStatus copy(boolean routeOfferAcknowledged, boolean shouldProceedToPickup) {
        return new WorkflowStatus(routeOfferAcknowledged, shouldProceedToPickup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowStatus)) {
            return false;
        }
        WorkflowStatus workflowStatus = (WorkflowStatus) other;
        return this.routeOfferAcknowledged == workflowStatus.routeOfferAcknowledged && this.shouldProceedToPickup == workflowStatus.shouldProceedToPickup;
    }

    public final boolean getRouteOfferAcknowledged() {
        return this.routeOfferAcknowledged;
    }

    public final boolean getShouldProceedToPickup() {
        return this.shouldProceedToPickup;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldProceedToPickup) + (Boolean.hashCode(this.routeOfferAcknowledged) * 31);
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("WorkflowStatus(routeOfferAcknowledged=", ", shouldProceedToPickup=", CrashDetailKeys.CLOSED_PARENTHESIS, this.routeOfferAcknowledged, this.shouldProceedToPickup);
    }
}
