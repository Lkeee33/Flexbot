package com.amazon.rabbit.android.data.correlationmetadata.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrelationMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/correlationmetadata/model/CorrelationMetadata;", "", "correlationId", "", Constants.REQUESTER_PAYS, "Lcom/amazon/rabbit/android/data/correlationmetadata/model/RequesterType;", "actionType", "Lcom/amazon/rabbit/android/data/correlationmetadata/model/ActionType;", "status", "Lcom/amazon/rabbit/android/data/correlationmetadata/model/CorrelationStatus;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/correlationmetadata/model/RequesterType;Lcom/amazon/rabbit/android/data/correlationmetadata/model/ActionType;Lcom/amazon/rabbit/android/data/correlationmetadata/model/CorrelationStatus;)V", "getCorrelationId", "()Ljava/lang/String;", "getRequester", "()Lcom/amazon/rabbit/android/data/correlationmetadata/model/RequesterType;", "getActionType", "()Lcom/amazon/rabbit/android/data/correlationmetadata/model/ActionType;", "getStatus", "()Lcom/amazon/rabbit/android/data/correlationmetadata/model/CorrelationStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CorrelationMetadata {
    private final ActionType actionType;
    private final String correlationId;
    private final RequesterType requester;
    private final CorrelationStatus status;

    public CorrelationMetadata(String correlationId, RequesterType requester, ActionType actionType, CorrelationStatus status) {
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(requester, "requester");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(status, "status");
        this.correlationId = correlationId;
        this.requester = requester;
        this.actionType = actionType;
        this.status = status;
    }

    public /* synthetic */ CorrelationMetadata(String str, RequesterType requesterType, ActionType actionType, CorrelationStatus correlationStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, requesterType, actionType, (i2 & 8) != 0 ? CorrelationStatus.UNKNOWN : correlationStatus);
    }

    public static /* synthetic */ CorrelationMetadata copy$default(CorrelationMetadata correlationMetadata, String str, RequesterType requesterType, ActionType actionType, CorrelationStatus correlationStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = correlationMetadata.correlationId;
        }
        if ((i2 & 2) != 0) {
            requesterType = correlationMetadata.requester;
        }
        if ((i2 & 4) != 0) {
            actionType = correlationMetadata.actionType;
        }
        if ((i2 & 8) != 0) {
            correlationStatus = correlationMetadata.status;
        }
        return correlationMetadata.copy(str, requesterType, actionType, correlationStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RequesterType getRequester() {
        return this.requester;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ActionType getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CorrelationStatus getStatus() {
        return this.status;
    }

    public final CorrelationMetadata copy(String correlationId, RequesterType requester, ActionType actionType, CorrelationStatus status) {
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(requester, "requester");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CorrelationMetadata(correlationId, requester, actionType, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrelationMetadata)) {
            return false;
        }
        CorrelationMetadata correlationMetadata = (CorrelationMetadata) other;
        return Intrinsics.areEqual(this.correlationId, correlationMetadata.correlationId) && this.requester == correlationMetadata.requester && this.actionType == correlationMetadata.actionType && this.status == correlationMetadata.status;
    }

    public final ActionType getActionType() {
        return this.actionType;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final RequesterType getRequester() {
        return this.requester;
    }

    public final CorrelationStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + ((this.actionType.hashCode() + ((this.requester.hashCode() + (this.correlationId.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "CorrelationMetadata(correlationId=" + this.correlationId + ", requester=" + this.requester + ", actionType=" + this.actionType + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
