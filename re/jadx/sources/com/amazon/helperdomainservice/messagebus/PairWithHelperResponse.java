package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponse;", "", "messageMetadata", "Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "records", "", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponseRecord;", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;", "(Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;Ljava/util/List;Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;", "getMessageMetadata", "()Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "getRecords", "()Ljava/util/List;", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperResponse {
    private final PairWithHelperAggregatedFailureReason failureReason;
    private final MessageMetadata messageMetadata;
    private final List<PairWithHelperResponseRecord> records;
    private final ResponseStatus status;

    public PairWithHelperResponse(MessageMetadata messageMetadata, List<PairWithHelperResponseRecord> list, ResponseStatus responseStatus) {
        this(messageMetadata, list, responseStatus, null, 8, null);
    }

    public PairWithHelperResponse(MessageMetadata messageMetadata, List<PairWithHelperResponseRecord> records, ResponseStatus status, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(records, "records");
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.messageMetadata = messageMetadata;
        this.records = records;
        this.status = status;
        this.failureReason = pairWithHelperAggregatedFailureReason;
    }

    public /* synthetic */ PairWithHelperResponse(MessageMetadata messageMetadata, List list, ResponseStatus responseStatus, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageMetadata, list, responseStatus, (i2 & 8) != 0 ? null : pairWithHelperAggregatedFailureReason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PairWithHelperResponse copy$default(PairWithHelperResponse pairWithHelperResponse, MessageMetadata messageMetadata, List list, ResponseStatus responseStatus, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageMetadata = pairWithHelperResponse.messageMetadata;
        }
        if ((i2 & 2) != 0) {
            list = pairWithHelperResponse.records;
        }
        if ((i2 & 4) != 0) {
            responseStatus = pairWithHelperResponse.status;
        }
        if ((i2 & 8) != 0) {
            pairWithHelperAggregatedFailureReason = pairWithHelperResponse.failureReason;
        }
        return pairWithHelperResponse.copy(messageMetadata, list, responseStatus, pairWithHelperAggregatedFailureReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public final List<PairWithHelperResponseRecord> component2() {
        return this.records;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResponseStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final PairWithHelperResponse copy(MessageMetadata messageMetadata, List<PairWithHelperResponseRecord> records, ResponseStatus status, PairWithHelperAggregatedFailureReason failureReason) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(records, "records");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return new PairWithHelperResponse(messageMetadata, records, status, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperResponse)) {
            return false;
        }
        PairWithHelperResponse pairWithHelperResponse = (PairWithHelperResponse) other;
        return Intrinsics.areEqual(this.messageMetadata, pairWithHelperResponse.messageMetadata) && Intrinsics.areEqual(this.records, pairWithHelperResponse.records) && Intrinsics.areEqual(this.status, pairWithHelperResponse.status) && Intrinsics.areEqual(this.failureReason, pairWithHelperResponse.failureReason);
    }

    public final PairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public final List<PairWithHelperResponseRecord> getRecords() {
        return this.records;
    }

    public final ResponseStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        MessageMetadata messageMetadata = this.messageMetadata;
        int iHashCode = (messageMetadata != null ? messageMetadata.hashCode() : 0) * 31;
        List<PairWithHelperResponseRecord> list = this.records;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        ResponseStatus responseStatus = this.status;
        int iHashCode3 = (iHashCode2 + (responseStatus != null ? responseStatus.hashCode() : 0)) * 31;
        PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason = this.failureReason;
        return iHashCode3 + (pairWithHelperAggregatedFailureReason != null ? pairWithHelperAggregatedFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "PairWithHelperResponse(messageMetadata=" + this.messageMetadata + ", records=" + this.records + ", status=" + this.status + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
