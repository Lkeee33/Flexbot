package com.amazon.lastmile.routepause.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutePauseItineraryActionUploadRequest.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionUploadRequest;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "enforcementType", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;", "actionType", "Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;", "<init>", "(JLcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;)V", "getTimestamp", "()J", "getEnforcementType", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;", "getActionType", "()Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutePauseItineraryActionUploadRequest {
    public static final int $stable = 0;
    private final RoutePauseItineraryActionEventType actionType;
    private final RoutePauseEnforcementType enforcementType;
    private final long timestamp;

    public RoutePauseItineraryActionUploadRequest(long j2, RoutePauseEnforcementType enforcementType, RoutePauseItineraryActionEventType actionType) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.timestamp = j2;
        this.enforcementType = enforcementType;
        this.actionType = actionType;
    }

    public static /* synthetic */ RoutePauseItineraryActionUploadRequest copy$default(RoutePauseItineraryActionUploadRequest routePauseItineraryActionUploadRequest, long j2, RoutePauseEnforcementType routePauseEnforcementType, RoutePauseItineraryActionEventType routePauseItineraryActionEventType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = routePauseItineraryActionUploadRequest.timestamp;
        }
        if ((i2 & 2) != 0) {
            routePauseEnforcementType = routePauseItineraryActionUploadRequest.enforcementType;
        }
        if ((i2 & 4) != 0) {
            routePauseItineraryActionEventType = routePauseItineraryActionUploadRequest.actionType;
        }
        return routePauseItineraryActionUploadRequest.copy(j2, routePauseEnforcementType, routePauseItineraryActionEventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutePauseEnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RoutePauseItineraryActionEventType getActionType() {
        return this.actionType;
    }

    public final RoutePauseItineraryActionUploadRequest copy(long timestamp, RoutePauseEnforcementType enforcementType, RoutePauseItineraryActionEventType actionType) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new RoutePauseItineraryActionUploadRequest(timestamp, enforcementType, actionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutePauseItineraryActionUploadRequest)) {
            return false;
        }
        RoutePauseItineraryActionUploadRequest routePauseItineraryActionUploadRequest = (RoutePauseItineraryActionUploadRequest) other;
        return this.timestamp == routePauseItineraryActionUploadRequest.timestamp && this.enforcementType == routePauseItineraryActionUploadRequest.enforcementType && this.actionType == routePauseItineraryActionUploadRequest.actionType;
    }

    public final RoutePauseItineraryActionEventType getActionType() {
        return this.actionType;
    }

    public final RoutePauseEnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.actionType.hashCode() + ((this.enforcementType.hashCode() + (Long.hashCode(this.timestamp) * 31)) * 31);
    }

    public String toString() {
        return "RoutePauseItineraryActionUploadRequest(timestamp=" + this.timestamp + ", enforcementType=" + this.enforcementType + ", actionType=" + this.actionType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
