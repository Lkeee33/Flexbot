package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetProviderDetailsDocumentResponseV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentResponseV2;", "", "document", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "statusReason", "Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentStatusReason;", "(Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentStatusReason;)V", "getDocument", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "getStatusReason", "()Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentStatusReason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GetProviderDetailsDocumentResponseV2 {
    private final ProviderDetailsDocumentV2 document;
    private final GetProviderDetailsDocumentStatusReason statusReason;

    /* JADX WARN: Multi-variable type inference failed */
    public GetProviderDetailsDocumentResponseV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetProviderDetailsDocumentResponseV2(ProviderDetailsDocumentV2 providerDetailsDocumentV2) {
        this(providerDetailsDocumentV2, null, 2, 0 == true ? 1 : 0);
    }

    public GetProviderDetailsDocumentResponseV2(ProviderDetailsDocumentV2 providerDetailsDocumentV2, GetProviderDetailsDocumentStatusReason getProviderDetailsDocumentStatusReason) {
        this.document = providerDetailsDocumentV2;
        this.statusReason = getProviderDetailsDocumentStatusReason;
    }

    public /* synthetic */ GetProviderDetailsDocumentResponseV2(ProviderDetailsDocumentV2 providerDetailsDocumentV2, GetProviderDetailsDocumentStatusReason getProviderDetailsDocumentStatusReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : providerDetailsDocumentV2, (i2 & 2) != 0 ? null : getProviderDetailsDocumentStatusReason);
    }

    public static /* synthetic */ GetProviderDetailsDocumentResponseV2 copy$default(GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2, ProviderDetailsDocumentV2 providerDetailsDocumentV2, GetProviderDetailsDocumentStatusReason getProviderDetailsDocumentStatusReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerDetailsDocumentV2 = getProviderDetailsDocumentResponseV2.document;
        }
        if ((i2 & 2) != 0) {
            getProviderDetailsDocumentStatusReason = getProviderDetailsDocumentResponseV2.statusReason;
        }
        return getProviderDetailsDocumentResponseV2.copy(providerDetailsDocumentV2, getProviderDetailsDocumentStatusReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderDetailsDocumentV2 getDocument() {
        return this.document;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetProviderDetailsDocumentStatusReason getStatusReason() {
        return this.statusReason;
    }

    public final GetProviderDetailsDocumentResponseV2 copy(ProviderDetailsDocumentV2 document, GetProviderDetailsDocumentStatusReason statusReason) {
        return new GetProviderDetailsDocumentResponseV2(document, statusReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderDetailsDocumentResponseV2)) {
            return false;
        }
        GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2 = (GetProviderDetailsDocumentResponseV2) other;
        return Intrinsics.areEqual(this.document, getProviderDetailsDocumentResponseV2.document) && Intrinsics.areEqual(this.statusReason, getProviderDetailsDocumentResponseV2.statusReason);
    }

    public final ProviderDetailsDocumentV2 getDocument() {
        return this.document;
    }

    public final GetProviderDetailsDocumentStatusReason getStatusReason() {
        return this.statusReason;
    }

    public int hashCode() {
        ProviderDetailsDocumentV2 providerDetailsDocumentV2 = this.document;
        int iHashCode = (providerDetailsDocumentV2 != null ? providerDetailsDocumentV2.hashCode() : 0) * 31;
        GetProviderDetailsDocumentStatusReason getProviderDetailsDocumentStatusReason = this.statusReason;
        return iHashCode + (getProviderDetailsDocumentStatusReason != null ? getProviderDetailsDocumentStatusReason.hashCode() : 0);
    }

    public String toString() {
        return "GetProviderDetailsDocumentResponseV2(document=" + this.document + ", statusReason=" + this.statusReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
