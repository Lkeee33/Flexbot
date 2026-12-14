package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetProviderDetailsDocumentResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentResponse;", "", "messageMetadata", "Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "document", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentFailureReason;", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "(Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentFailureReason;Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;)V", "getDocument", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentFailureReason;", "getMessageMetadata", "()Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GetProviderDetailsDocumentResponse {
    private final ProviderDetailsDocument document;
    private final GetProviderDetailsDocumentFailureReason failureReason;
    private final MessageMetadata messageMetadata;
    private final ResponseStatus status;

    public GetProviderDetailsDocumentResponse(MessageMetadata messageMetadata) {
        this(messageMetadata, null, null, null, 14, null);
    }

    public GetProviderDetailsDocumentResponse(MessageMetadata messageMetadata, ProviderDetailsDocument providerDetailsDocument) {
        this(messageMetadata, providerDetailsDocument, null, null, 12, null);
    }

    public GetProviderDetailsDocumentResponse(MessageMetadata messageMetadata, ProviderDetailsDocument providerDetailsDocument, GetProviderDetailsDocumentFailureReason getProviderDetailsDocumentFailureReason) {
        this(messageMetadata, providerDetailsDocument, getProviderDetailsDocumentFailureReason, null, 8, null);
    }

    public GetProviderDetailsDocumentResponse(MessageMetadata messageMetadata, ProviderDetailsDocument providerDetailsDocument, GetProviderDetailsDocumentFailureReason getProviderDetailsDocumentFailureReason, ResponseStatus responseStatus) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        this.messageMetadata = messageMetadata;
        this.document = providerDetailsDocument;
        this.failureReason = getProviderDetailsDocumentFailureReason;
        this.status = responseStatus;
    }

    public /* synthetic */ GetProviderDetailsDocumentResponse(MessageMetadata messageMetadata, ProviderDetailsDocument providerDetailsDocument, GetProviderDetailsDocumentFailureReason getProviderDetailsDocumentFailureReason, ResponseStatus responseStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageMetadata, (i2 & 2) != 0 ? null : providerDetailsDocument, (i2 & 4) != 0 ? null : getProviderDetailsDocumentFailureReason, (i2 & 8) != 0 ? null : responseStatus);
    }

    public static /* synthetic */ GetProviderDetailsDocumentResponse copy$default(GetProviderDetailsDocumentResponse getProviderDetailsDocumentResponse, MessageMetadata messageMetadata, ProviderDetailsDocument providerDetailsDocument, GetProviderDetailsDocumentFailureReason getProviderDetailsDocumentFailureReason, ResponseStatus responseStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageMetadata = getProviderDetailsDocumentResponse.messageMetadata;
        }
        if ((i2 & 2) != 0) {
            providerDetailsDocument = getProviderDetailsDocumentResponse.document;
        }
        if ((i2 & 4) != 0) {
            getProviderDetailsDocumentFailureReason = getProviderDetailsDocumentResponse.failureReason;
        }
        if ((i2 & 8) != 0) {
            responseStatus = getProviderDetailsDocumentResponse.status;
        }
        return getProviderDetailsDocumentResponse.copy(messageMetadata, providerDetailsDocument, getProviderDetailsDocumentFailureReason, responseStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProviderDetailsDocument getDocument() {
        return this.document;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GetProviderDetailsDocumentFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResponseStatus getStatus() {
        return this.status;
    }

    public final GetProviderDetailsDocumentResponse copy(MessageMetadata messageMetadata, ProviderDetailsDocument document, GetProviderDetailsDocumentFailureReason failureReason, ResponseStatus status) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        return new GetProviderDetailsDocumentResponse(messageMetadata, document, failureReason, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderDetailsDocumentResponse)) {
            return false;
        }
        GetProviderDetailsDocumentResponse getProviderDetailsDocumentResponse = (GetProviderDetailsDocumentResponse) other;
        return Intrinsics.areEqual(this.messageMetadata, getProviderDetailsDocumentResponse.messageMetadata) && Intrinsics.areEqual(this.document, getProviderDetailsDocumentResponse.document) && Intrinsics.areEqual(this.failureReason, getProviderDetailsDocumentResponse.failureReason) && Intrinsics.areEqual(this.status, getProviderDetailsDocumentResponse.status);
    }

    public final ProviderDetailsDocument getDocument() {
        return this.document;
    }

    public final GetProviderDetailsDocumentFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public final ResponseStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        MessageMetadata messageMetadata = this.messageMetadata;
        int iHashCode = (messageMetadata != null ? messageMetadata.hashCode() : 0) * 31;
        ProviderDetailsDocument providerDetailsDocument = this.document;
        int iHashCode2 = (iHashCode + (providerDetailsDocument != null ? providerDetailsDocument.hashCode() : 0)) * 31;
        GetProviderDetailsDocumentFailureReason getProviderDetailsDocumentFailureReason = this.failureReason;
        int iHashCode3 = (iHashCode2 + (getProviderDetailsDocumentFailureReason != null ? getProviderDetailsDocumentFailureReason.hashCode() : 0)) * 31;
        ResponseStatus responseStatus = this.status;
        return iHashCode3 + (responseStatus != null ? responseStatus.hashCode() : 0);
    }

    public String toString() {
        return "GetProviderDetailsDocumentResponse(messageMetadata=" + this.messageMetadata + ", document=" + this.document + ", failureReason=" + this.failureReason + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
